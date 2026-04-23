package exercise01_composite.uicomponents;

public class Button implements UIComponent {
    private String label;

    public Button(String label) {
        this.label = label;
    }

    @Override
    public void display(String prefix) {
        System.out.println(prefix + "[Button: " + label + "]");
    }
}
