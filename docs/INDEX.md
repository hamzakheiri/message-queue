# Documentation Index

Quick reference to all documentation files in this project.

---

## 📖 Main Documentation

| Document | Location | Description |
|----------|----------|-------------|
| Main README | [../README.md](../README.md) | Project overview and quick start |
| Docs README | [README.md](README.md) | Documentation structure and navigation |
| This Index | [INDEX.md](INDEX.md) | Quick reference to all docs |

---

## 🏗️ Architecture Documentation

| Document | Location | Description |
|----------|----------|-------------|
| System Architecture | [architecture/SYSTEM_ARCHITECTURE.md](architecture/SYSTEM_ARCHITECTURE.md) | Complete system design, data flow, routing logic |

**Topics Covered:**
- System overview and components
- Data flow diagrams
- FANOUT vs TOPIC exchanges
- Routing key patterns
- Message flow timeline
- Queue and exchange configurations

---

## 📄 Template Documentation

| Document | Location | Description |
|----------|----------|-------------|
| Document Templates | [templates/DOCUMENT_TEMPLATES.md](templates/DOCUMENT_TEMPLATES.md) | All 7 document templates with examples |

**Templates Included:**
1. Food Application
2. Financial Assistance Application
3. Transportation Costs Application
4. Consent to Personal Data Processing
5. Letter of Guarantee
6. Grant Application
7. Grant Contract (Course 1 only)

---

## 📖 Guide Documentation

| Document | Location | Description |
|----------|----------|-------------|
| Quick Start Guide | [guides/QUICK_START.md](guides/QUICK_START.md) | Getting started, troubleshooting, workflow |
| RabbitMQ Concepts | [guides/RABBITMQ_CONCEPTS.md](guides/RABBITMQ_CONCEPTS.md) | Core concepts: Exchanges, Queues, Bindings |
| Spring Boot Setup | [guides/SPRING_RABBITMQ_SETUP.md](guides/SPRING_RABBITMQ_SETUP.md) | Configuring Spring Boot Producer |
| Consumer Setup | [guides/CONSUMER_SETUP.md](guides/CONSUMER_SETUP.md) | Creating Java Console Consumers |
| Docker Consumers | [guides/DOCKER_CONSUMERS.md](guides/DOCKER_CONSUMERS.md) | Dockerizing Consumers |
| Project Roadmap | [guides/PROJECT_ROADMAP.md](guides/PROJECT_ROADMAP.md) | Remaining steps and progress |

**Topics Covered:**
- RabbitMQ setup and access
- Container management
- Expected system behavior
- Troubleshooting tips
- Development workflow
- Core concepts and configuration

---

## 🎯 Documentation by Purpose

### I want to understand the system
1. Read [architecture/SYSTEM_ARCHITECTURE.md](architecture/SYSTEM_ARCHITECTURE.md)
2. Review [templates/DOCUMENT_TEMPLATES.md](templates/DOCUMENT_TEMPLATES.md)

### I want to get started quickly
1. Follow [guides/QUICK_START.md](guides/QUICK_START.md)
2. Check [../README.md](../README.md) for project structure

### I want to implement a component
1. Review [architecture/SYSTEM_ARCHITECTURE.md](architecture/SYSTEM_ARCHITECTURE.md) for design
2. Check [templates/DOCUMENT_TEMPLATES.md](templates/DOCUMENT_TEMPLATES.md) for document formats
3. Follow [guides/QUICK_START.md](guides/QUICK_START.md) for workflow

### I'm having issues
1. Check [guides/QUICK_START.md](guides/QUICK_START.md) troubleshooting section
2. Review [architecture/SYSTEM_ARCHITECTURE.md](architecture/SYSTEM_ARCHITECTURE.md) for expected behavior

---

## 📂 Directory Structure

```
docs/
├── README.md                           # Documentation overview
├── INDEX.md                            # This file - quick reference
├── architecture/                       # System design docs
│   └── SYSTEM_ARCHITECTURE.md
├── templates/                          # Document templates
│   └── DOCUMENT_TEMPLATES.md
└── guides/                             # How-to guides
    └── QUICK_START.md
```

---

## 🔍 Quick Links

### External Resources
- [RabbitMQ Official Docs](https://www.rabbitmq.com/documentation.html)
- [Spring AMQP](https://spring.io/projects/spring-amqp)
- [Java RabbitMQ Client](https://www.rabbitmq.com/java-client.html)

### Project Files
- [docker-compose.yml](../docker-compose.yml) - RabbitMQ configuration
- [en.subject.pdf](../en.subject.pdf) - Original assignment

---

## 📝 Document Categories

Future documentation will be organized into:

- **architecture/** - System design, APIs, specifications
- **templates/** - Code templates, document formats, examples
- **guides/** - Tutorials, how-tos, best practices

---

Last Updated: 2025-11-14

