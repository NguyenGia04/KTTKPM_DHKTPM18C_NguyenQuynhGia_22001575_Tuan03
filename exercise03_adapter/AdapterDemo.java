package exercise03_adapter;

public class AdapterDemo {
    public static void main(String[] args) {
        XmlSystem oldSystem = new XmlSystem();
        JsonService adapter = new XmlToJsonAdapter(oldSystem);
        
        String myJsonData = "{\"name\":\"Nguyễn Gia\", \"id\":\"22001575\"}";
        
        System.out.println("--- Client gửi yêu cầu với dữ liệu JSON ---");
        adapter.request(myJsonData);
    }
}
