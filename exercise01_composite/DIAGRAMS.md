# Exercise 01: Composite Design Pattern

## Design Diagram - File System

```mermaid
classDiagram
    class FileComponent {
        <<interface>>
        +showInfo()
    }
    class LeafFile {
        -String name
        -String data
        +showInfo()
    }
    class Folder {
        -String name
        -List~FileComponent~ components
        +addComponent(FileComponent)
        +removeComponent(FileComponent)
        +showInfo()
    }
    FileComponent <|.. LeafFile
    FileComponent <|.. Folder
    Folder o-- FileComponent
```

## Design Diagram - UI Components

```mermaid
classDiagram
    class UIComponent {
        <<interface>>
        +display()
    }
    class Button {
        -String label
        +display()
    }
    class Dialog {
        -String title
        -List~UIComponent~ components
        +addComponent(UIComponent)
        +display()
    }
    class NavBar {
        -List~UIComponent~ components
        +addComponent(UIComponent)
        +display()
    }
    UIComponent <|.. Button
    UIComponent <|.. Dialog
    UIComponent <|.. NavBar
    Dialog o-- UIComponent
    NavBar o-- UIComponent
```
