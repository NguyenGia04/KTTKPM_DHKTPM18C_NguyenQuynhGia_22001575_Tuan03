package exercise01_composite.uicomponents;

public class UIDemo {
    public static void main(String[] args) {
        NavBar nav = new NavBar();
        nav.addComponent(new Button("Home"));
        nav.addComponent(new Button("About"));
        
        Dialog loginDialog = new Dialog("Login");
        loginDialog.addComponent(new Button("Submit"));
        loginDialog.addComponent(new Button("Cancel"));
        
        System.out.println("--- UI Component Structure ---");
        nav.display("");
        loginDialog.display("");
    }
}
