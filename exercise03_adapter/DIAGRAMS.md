# Exercise 03: Adapter Design Pattern

## Design Diagram - JSON to XML Adapter

```mermaid
classDiagram
    class JsonService {
        <<interface>>
        +requestJson(String data)
    }
    class XmlSystem {
        +provideXml(String xmlData)
    }
    class XmlToJsonAdapter {
        -XmlSystem xmlSystem
        +requestJson(String data)
        -convertToXml(String json) String
        -convertToJson(String xml) String
    }
    JsonService <|.. XmlToJsonAdapter
    XmlToJsonAdapter --> XmlSystem
```
