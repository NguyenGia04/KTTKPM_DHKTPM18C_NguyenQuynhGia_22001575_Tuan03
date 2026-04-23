package exercise01_composite.uicomponents;

import java.util.ArrayList;
import java.util.List;

public class NavBar implements UIComponent {
    private List<UIComponent> links = new ArrayList<>();

    public void addComponent(UIComponent component) {
        links.add(component);
    }

    @Override
    public void display(String prefix) {
        System.out.println(prefix + "+ NavBar");
        for (UIComponent link : links) {
            link.display(prefix + "  ");
        }
    }
}
