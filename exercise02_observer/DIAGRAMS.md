# Exercise 02: Observer Design Pattern

## Design Diagram - Stock Market

```mermaid
classDiagram
    class Subject {
        <<interface>>
        +attach(Observer)
        +detach(Observer)
        +notify()
    }
    class Observer {
        <<interface>>
        +update(Object)
    }
    class Stock {
        -String symbol
        -double price
        -List~Observer~ observers
        +setPrice(double)
        +getPrice()
    }
    class Investor {
        -String name
        +update(Object)
    }
    Subject <|.. Stock
    Observer <|.. Investor
    Stock o-- Observer
```

## Design Diagram - Task Management

```mermaid
classDiagram
    class TaskSubject {
        <<interface>>
        +addObserver(TeamMemberObserver)
        +removeObserver(TeamMemberObserver)
        +notifyObservers()
    }
    class TeamMemberObserver {
        <<interface>>
        +onTaskStatusChanged(ProjectTask)
    }
    class ProjectTask {
        -String title
        -String status
        -List~TeamMemberObserver~ members
        +setStatus(String)
    }
    class TeamMember {
        -String name
        +onTaskStatusChanged(ProjectTask)
    }
    TaskSubject <|.. ProjectTask
    TeamMemberObserver <|.. TeamMember
    ProjectTask o-- TeamMemberObserver
```
