package exercise01_composite.filesystem;

import java.util.ArrayList;
import java.util.List;

public class Folder implements FileComponent {
    private String name;
    private List<FileComponent> components = new ArrayList<>();

    public Folder(String name) {
        this.name = name;
    }

    public void addComponent(FileComponent component) {
        components.add(component);
    }

    public void removeComponent(FileComponent component) {
        components.remove(component);
    }

    @Override
    public void showInfo(String prefix) {
        System.out.println(prefix + "+ Folder: " + name);
        for (FileComponent component : components) {
            component.showInfo(prefix + "  ");
        }
    }
}
