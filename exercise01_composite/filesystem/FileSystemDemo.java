package exercise01_composite.filesystem;

public class FileSystemDemo {
    public static void main(String[] args) {
        Folder root = new Folder("Root");
        Folder music = new Folder("Music");
        Folder pictures = new Folder("Pictures");
        
        music.addComponent(new LeafFile("song1.mp3"));
        music.addComponent(new LeafFile("song2.mp3"));
        
        pictures.addComponent(new LeafFile("vacation.jpg"));
        Folder subFolder = new Folder("2024");
        subFolder.addComponent(new LeafFile("newyear.png"));
        pictures.addComponent(subFolder);
        
        root.addComponent(music);
        root.addComponent(pictures);
        root.addComponent(new LeafFile("README.txt"));
        
        System.out.println("--- File System Structure ---");
        root.showInfo("");
    }
}
