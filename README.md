# Low-Level Design (LLD)

A collection of **Low-Level Design** concepts implemented in Java, covering **SOLID principles** and common **design patterns** through practical, real-world examples.

## 📚 What's Inside

This repository is organized as a hands-on reference for LLD interview preparation and clean software design practices.

```
Low-Level-Design/
├── DesignPattern/           # Classic design pattern implementations
└── LLD/
    ├── LSD/                 # Single Responsibility Principle examples
    │   └── Main.java
    ├── LSP/                 # Liskov Substitution Principle
    │   ├── Bird.java
    │   ├── Eagle.java
    │   ├── FlyingBird.java
    │   ├── Penguin.java
    │   └── Main.java
    └── OCP/                 # Open/Closed Principle
        ├── AccountType/
        ├── isp/
        └── paymentMethod/
```

## 🧩 Concepts Covered

| Principle | Folder | Example |
|---|---|---|
| **Liskov Substitution Principle (LSP)** | `LLD/LSP` | Bird hierarchy — separating flying vs. non-flying birds (`Eagle`, `Penguin`) so subclasses can replace their parent without breaking behavior |
| **Open/Closed Principle (OCP)** | `LLD/OCP` | Account types and payment methods designed to be extended without modifying existing code |
| **Interface Segregation Principle (ISP)** | `LLD/OCP/isp` | Splitting large interfaces into smaller, client-specific ones |
| **Design Patterns** | `DesignPattern/` | Common Gang-of-Four (GoF) pattern implementations |

## 🛠️ Tech Stack

- **Language:** Java
- **Paradigm:** Object-Oriented Design (OOD)
- **Focus:** SOLID Principles, Design Patterns, Clean Code

## 🚀 Getting Started

### Prerequisites

- JDK 8 or higher installed
  ```bash
  java -version
  javac -version
  ```

### 1. Clone the Repository

```bash
git clone https://github.com/abishekr19/Low-Level-Design.git
cd Low-Level-Design
```

### 2. Compile & Run an Example

Navigate to the folder of the concept you want to explore, then compile and run:

```bash
cd LLD/LSP
javac *.java
java Main
```

Repeat similarly for other folders like `LLD/OCP` or `DesignPattern`.

## 🎯 Purpose

This repository serves as:
- A **learning reference** for SOLID design principles
- **Interview preparation** material for Low-Level Design rounds
- A **practical showcase** of writing extensible, maintainable Java code

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/new-principle`)
3. Commit your changes (`git commit -m "Add new LLD example"`)
4. Push to the branch (`git push origin feature/new-principle`)
5. Open a Pull Request

## 📄 License

This project currently has no license specified. Consider adding one (e.g., MIT) to clarify usage rights.

## 👤 Author

**Abishek R**
GitHub: [@abishekr19](https://github.com/abishekr19)
