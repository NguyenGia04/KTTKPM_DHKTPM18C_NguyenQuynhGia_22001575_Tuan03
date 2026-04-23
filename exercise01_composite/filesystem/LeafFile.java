package exercise01_composite.filesystem;

public class LeafFile implements FileComponent {
    private String name;

    public LeafFile(String name) {
        this.name = name;
    }

    @Override
    public void showInfo(String prefix) {
        System.out.println(prefix + "- File: " + name);
    }
}
