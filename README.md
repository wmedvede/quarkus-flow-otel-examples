# quarkus-flow-otel-examples

To execute the workflows

### 1) Start Jaeger collect and see the generated traces

```bash
cd docker-compose
```

```bash
docker compose up
``` 

### 2) Open the Jaeger UI using the follwonig url 
    
    http://localhost:16686/search

When Jaeger starts, and no workflows where executed, you'll only see the `jaegger-all-in-one` service as available for querying.
After you start creating workflow instances you must refresh the screen to see the service `quarkus-flow-otel-examples` in the list.

![description](docs/jaeger-options.png)

### 3) Start the application

```bash
mvn quarkus:dev
```

## Workflows execution:

### otel-do-task

```bash
curl -X 'POST' \
'http://localhost:8080/otel-workflows/otel-do-task' \
-H 'accept: application/json' \
-H 'Content-Type: application/json' \
-d '{}'
```

### otel-for-task

```bash
curl -X 'POST' \
'http://localhost:8080/otel-workflows/otel-for-task' \
-H 'accept: application/json' \
-H 'Content-Type: application/json' \
-d '{
"forItems" : [
{
"itemName": "item1",
"itemValue": "item1Value"
},
{
"itemName": "item2",
"itemValue": "item2Value"
},
{
"itemName": "item2",
"itemValue": "item2Value"
}
]
}'
```

### otel-raise-task

```bash
curl -X 'POST' \
'http://localhost:8080/otel-workflows/otel-raise-task' \
-H 'accept: application/json' \
-H 'Content-Type: application/json' \
-d '{}'
```

### otel-run-task

```bash
curl -X 'POST' \
'http://localhost:8080/otel-workflows/otel-run-task' \
-H 'accept: application/json' \
-H 'Content-Type: application/json' \
-d '{}'
```

### otel-set-task

```bash
curl -X 'POST' \
  'http://localhost:8080/otel-workflows/otel-set-task' \
  -H 'accept: application/json' \
  -H 'Content-Type: application/json' \
  -d '{}'
```

### otel-switch-task

#### case1
```bash
curl -X 'POST' \
'http://localhost:8080/otel-workflows/otel-switch-task' \
-H 'accept: application/json' \
-H 'Content-Type: application/json' \
-d '{
"selectedCase" : "case1"
}'
```

#### case2
```bash
curl -X 'POST' \
'http://localhost:8080/otel-workflows/otel-switch-task' \
-H 'accept: application/json' \
-H 'Content-Type: application/json' \
-d '{
"selectedCase" : "case2"
}'
```

#### unknown
```bash
curl -X 'POST' \
'http://localhost:8080/otel-workflows/otel-switch-task' \
-H 'accept: application/json' \
-H 'Content-Type: application/json' \
-d '{
"selectedCase" : "random value"
}'
```

### otel-try-task

```bash
curl -X 'POST' \
'http://localhost:8080/otel-workflows/otel-try-task' \
-H 'accept: application/json' \
-H 'Content-Type: application/json' \
-d '{}'
```

This process will return an output like this, that is expected, since the process retires a number of times
on an intentionally failing task.

```json
{"type":"https://example.com/errors/runtime","status":500,"instance":"do/0/tryTask/try/0/failingTask","title":null,"detail":null}
```

### otel-wait-task

```bash
curl -X 'POST' \
  'http://localhost:8080/otel-workflows/otel-wait-task' \
  -H 'accept: application/json' \
  -H 'Content-Type: application/json' \
  -d '{}'
```

### otel-listen-task

```bash
curl -X 'POST' \
  'http://localhost:8080/otel-workflows/otel-listen-task' \
  -H 'accept: application/json' \
  -H 'Content-Type: application/json' \
  -d '{}'
```

```bash
curl -X 'PUT' \
'http://localhost:8080/messaging/send' \
-H 'accept: application/json' \
-H 'Content-Type: application/json' \
-d '{
"type" : "otel.test.listen.event1",
"data" : {
"message" : "Message1!"
}
}
'
```

```bash
curl -X 'PUT' \
  'http://localhost:8080/messaging/send' \
  -H 'accept: application/json' \
  -H 'Content-Type: application/json' \
  -d '{
  "type" : "otel.test.listen.event2",
  "data" : {
    "message" : "Message2!"
  }
}
'
```

### otel-emit-task

```bash
curl -X 'POST' \
'http://localhost:8080/otel-workflows/otel-emit-task' \
-H 'accept: application/json' \
-H 'Content-Type: application/json' \
-d '{}'
```

