package exercise01_composite.uicomponents;

import java.util.ArrayList;
import java.util.List;

public class Dialog implements UIComponent {
    private String title;
    private List<UIComponent> children = new ArrayList<>();

    public Dialog(String title) {
        this.title = title;
    }

    public void addComponent(UIComponent component) {
        children.add(component);
    }

    @Override
    public void display(String prefix) {
        System.out.println(prefix + "+ Dialog: " + title);
        for (UIComponent child : children) {
            child.display(prefix + "  ");
        }
    }
}
