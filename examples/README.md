# Examples

Install the SDK locally, then run an example:

```sh
mvn -q install -DskipTests
cd examples
export WATCHLOG_API_KEY="YOUR_API_KEY"
mvn -q compile exec:java -Dexec.mainClass=dev.watchlog.examples.JsonExample
```

- `JsonExample` — call the featured endpoint and print the JSON result.
- `RequestExample` — call any path with `request()` and handle API errors.
