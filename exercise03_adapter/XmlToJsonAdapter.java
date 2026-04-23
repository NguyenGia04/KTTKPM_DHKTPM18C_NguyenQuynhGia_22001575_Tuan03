package exercise03_adapter;

public class XmlToJsonAdapter implements JsonService {
    private XmlSystem xmlSystem;

    public XmlToJsonAdapter(XmlSystem xmlSystem) {
        this.xmlSystem = xmlSystem;
    }

    @Override
    public void request(String jsonData) {
        System.out.println("Adapter: Chuyển đổi JSON sang XML...");
        String xmlData = convertJsonToXml(jsonData);
        xmlSystem.receiveXml(xmlData);
    }

    private String convertJsonToXml(String json) {
        // Giả lập việc chuyển đổi
        return "<data>" + json.replace("{", "").replace("}", "").replace(":", "=") + "</data>";
    }
}
