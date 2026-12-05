# Watchlog Java SDK

The official Java SDK for the [Watchlog](https://www.watchlog.dev) watch price tracking API.

Track watch prices, by reference number or single listing, with a scheduled watchlist, price history and alerts.

The SDK exposes **9 typed methods**, one per documented endpoint, each with a parameter builder, plus `clearTargetPrice()` and a generic `request()`. It uses `java.net.http.HttpClient` and Jackson.

## Requirements

- Java 17 or newer

## Installation

The SDK is not on Maven Central. Build it from source, which installs it in your local Maven repository:

```sh
git clone https://github.com/watchlogdev/watchlog-java.git
cd watchlog-java
mvn -q install -DskipTests
```

Then add it to your project. Maven:

```xml
<dependency>
  <groupId>dev.watchlog</groupId>
  <artifactId>watchlog</artifactId>
  <version>0.3.0</version>
</dependency>
```

Gradle, with `mavenLocal()` in your repositories:

```kotlin
implementation("dev.watchlog:watchlog:0.3.0")
```

## Get your API key

[Sign up for Watchlog](https://www.watchlog.dev/signup) or sign in, then copy your API key from the [dashboard](https://www.watchlog.dev/app). `WatchlogClient.fromEnv()` reads the `WATCHLOG_API_KEY` environment variable.

## Quick start

```java
import dev.watchlog.ApiResponse;
import dev.watchlog.WatchlogClient;
import dev.watchlog.params.SearchWatchesParams;

WatchlogClient client = WatchlogClient.fromEnv();
ApiResponse response = client.searchWatches(SearchWatchesParams.builder().query("submariner").build());
System.out.println(response.json().toPrettyString());
```

Parameter builders mirror the [API reference](https://www.watchlog.dev/docs); `build()` checks required parameters. Use `response.as(MyType.class)` to map the JSON onto your own types.

## HTTP methods

Each method uses the HTTP verb of its endpoint. `GET` and `DELETE` send parameters in the query string; `POST` and `PATCH` send them as a JSON body, except `wait` on `/products/{id}/check`, which stays in the query string. Null values are never sent; to remove a product's target price, call `client.clearTargetPrice(id)`, which sends `{"target_price": null}`.

## Any endpoint

```java
ApiResponse response = client.request("GET", "/account", Map.of());
```

## Errors

```java
try {
  client.searchWatches(SearchWatchesParams.builder().query("submariner").build());
} catch (WatchlogApiException e) {
  System.err.println(e.status() + ": " + e.getMessage());
}
```

| Exception | When |
| --- | --- |
| `WatchlogConfigurationException` | Missing API key, invalid options or unsupported method. |
| `WatchlogSerializationException` | A required parameter is missing or a value can't be sent. |
| `WatchlogTransportException` | Network failure, timeout or interruption. |
| `WatchlogApiException` | Non-2xx status (`status()`, `errorMessage()`, `errorCode()` such as `insufficient_credits`, `responseBody()`, `rawResponse()`). |
| `WatchlogResponseDecodingException` | A success response could not be decoded. |

All of them extend the unchecked `WatchlogException`.

## Retries

Requests are retried up to 3 times after a network error, a `408`, `500`, `502`, `503` or `504`. Other statuses, such as `400`, `401`, `402`, `404` or `429`, and client-side timeouts are not retried: the API's rate limits last until the hour (or the day) is over, and on the free plan every retry would count as a request. The delay starts at 1 second and grows 1.5× per retry (capped at 30 seconds); a `Retry-After` header wins.

```java
WatchlogClient client = WatchlogClient.builder().maxRetries(5).retryDelay(Duration.ofMillis(500)).build();
client.searchWatches(SearchWatchesParams.builder().query("submariner").build(), RequestOptions.builder().maxRetries(0).build()); // one request without retries
```

## Batch requests

`batch()` runs a function per item on 10 threads (`concurrency`) and returns one `BatchResult` per item, in input order. A failing item never stops the others.

```java
List<String> inputs = List.of("submariner", "speedmaster", "royal oak");
List<BatchResult<ApiResponse>> results = client.batch(inputs, 5, value ->
    client.searchWatches(SearchWatchesParams.builder().query(value).build()));
for (BatchResult<ApiResponse> result : results) {
  if (result.ok()) {
    System.out.println(result.value().json());
  } else {
    System.err.println(inputs.get(result.index()) + ": " + result.error().getMessage());
  }
}
```

| Constant | Default | Description |
| --- | --- | --- |
| `WatchlogClient.DEFAULT_CONCURRENCY` | `10` | Tasks run at the same time by batch |
| `WatchlogClient.DEFAULT_TIMEOUT` | `Duration.ofSeconds(120)` | Request timeout |
| `WatchlogClient.MAX_RETRIES` | `3` | Retry attempts after a network error, a 408/5xx |
| `WatchlogClient.RETRY_BACKOFF_FACTOR` | `1.5` | Exponential backoff multiplier |
| `WatchlogClient.DEFAULT_RETRY_DELAY` | `Duration.ofSeconds(1)` | Delay before the first retry |

## Configuration

```java
WatchlogClient client = WatchlogClient.builder()
    .apiKey(System.getenv("WATCHLOG_API_KEY"))
    .timeout(Duration.ofSeconds(60)) // default 120 s, null disables
    .header("X-Trace", "abc")
    .transport(WatchlogTransport.fromHttpClient(myHttpClient)) // optional
    .build();
```

## Endpoints

9 methods, generated from the [OpenAPI document](https://www.watchlog.dev/openapi.json).

| Method | HTTP | Description |
| --- | --- | --- |
| `checkProduct()` | POST `/products/{id}/check` | Asks for a check right away (1 credit), at most once per 5 minutes; earlier calls return the product unchanged. A paused product has to be… |
| `clearTargetPrice()` | PATCH `/products/{id}` | Removes the target price: sends `{"target_price": null}`. |
| `deleteProduct()` | DELETE `/products/{id}` | Removes the product and its price history. |
| `getAccount()` | GET `/account` | Your plan, the credits left (monthly allowance and packs), how many products you track and the credits they use per month, the credits each… |
| `getProduct()` | GET `/products/{id}` | The product's latest state and every price read of the period, oldest first. The history covers every read of this reference on this market… |
| `getWatchHistory()` | GET `/history` | Every price Watchlog read for a reference or listing id in a currency over the period, whoever tracks it, oldest first, with the lowest, hi… |
| `listProducts()` | GET `/products` | Your watchlist, newest first, with each product's latest state and its recent prices (trend). Filter with watch_id (and marketplace) to kno… |
| `searchWatches()` | GET `/search` | Watch models matching the keywords first (watch_id is their reference number, price the lowest asking price last seen across the whole mark… |
| `trackProduct()` | POST `/products` | Adds a watch to your watchlist: a model by its reference number (126610LN), priced at the lowest asking price among the current listings th… |
| `updateProduct()` | PATCH `/products/{id}` | Target price, drop alerts, check interval, or pause. Send only what changes. On the free plan, alerts (price drop, back on the market, targ… |

## All Watchlog SDKs

| SDK | Package | Install |
| --- | --- | --- |
| Node.js | [`@watchlogdev/sdk`](https://www.npmjs.com/package/@watchlogdev/sdk) | `npm install @watchlogdev/sdk` |
| Python | [`watchlogdev`](https://pypi.org/project/watchlogdev/) | `pip install watchlogdev` |
| Go | [`watchlog-go`](https://pkg.go.dev/github.com/watchlogdev/watchlog-go) | `go get github.com/watchlogdev/watchlog-go` |
| .NET | [`Watchlog`](https://www.nuget.org/packages/Watchlog) | `dotnet add package Watchlog` |
| Ruby | [`watchlogdev`](https://rubygems.org/gems/watchlogdev) | `gem install watchlogdev` |
| PHP | [`watchlogdev/sdk`](https://packagist.org/packages/watchlogdev/sdk) | `composer require watchlogdev/sdk` |
| Java | [`watchlog-java`](https://github.com/watchlogdev/watchlog-java) | build from source, see its README |
| CLI | [`@watchlogdev/cli`](https://www.npmjs.com/package/@watchlogdev/cli) | `npm install -g @watchlogdev/cli` |
| MCP server | [`@watchlogdev/mcp`](https://www.npmjs.com/package/@watchlogdev/mcp) | `npx -y @watchlogdev/mcp` |

## Trademarks

Watch brand and model names are trademarks of their respective owners. Watchlog is an independent service, not affiliated with any watch brand, dealer or marketplace.

## License

MIT — see [LICENSE](LICENSE).
