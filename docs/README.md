# Message Queue System - Complete Documentation

This directory contains all documentation for the RabbitMQ-based document generation system.

---

## 📂 Documentation Structure

### 🏗️ Architecture
**Location:** `architecture/`

Contains system design and data flow documentation.

- **[SYSTEM_ARCHITECTURE.md](architecture/SYSTEM_ARCHITECTURE.md)**
  - Complete system overview
  - Data flow diagrams
  - Component descriptions
  - Routing logic (FANOUT vs TOPIC)
  - Message flow timeline
  - Exchange and queue configurations

### 📄 Templates
**Location:** `templates/`

Contains all document templates and examples.

- **[DOCUMENT_TEMPLATES.md](templates/DOCUMENT_TEMPLATES.md)**
  - All 7 document templates
  - Text format examples
  - Variable placeholders
  - File naming conventions
  - Implementation notes

### 📖 Guides
**Location:** `guides/`

Contains how-to guides and quick references.

- **[QUICK_START.md](guides/QUICK_START.md)**
  - Quick start instructions
  - RabbitMQ access information
  - Troubleshooting tips
  - Development workflow
  - Next steps

- **[RABBITMQ_CONCEPTS.md](guides/RABBITMQ_CONCEPTS.md)**
  - Core concepts: Exchanges, Queues, Bindings
  - Visual diagrams and analogies

- **[SPRING_RABBITMQ_SETUP.md](guides/SPRING_RABBITMQ_SETUP.md)**
  - Configuring Spring Boot Producer
  - Code examples

- **[CONSUMER_SETUP.md](guides/CONSUMER_SETUP.md)**
  - Creating Java Console Consumers
  - Step-by-step guide

- **[DOCKER_CONSUMERS.md](guides/DOCKER_CONSUMERS.md)**
  - Dockerizing Consumers
  - Docker Compose integration

- **[PROJECT_ROADMAP.md](guides/PROJECT_ROADMAP.md)**
  - Remaining steps and progress
  - Task tracking

---

## 🎯 Quick Navigation

### For Understanding the System
1. Start with [SYSTEM_ARCHITECTURE.md](architecture/SYSTEM_ARCHITECTURE.md)
2. Review [DOCUMENT_TEMPLATES.md](templates/DOCUMENT_TEMPLATES.md)
3. Check [QUICK_START.md](guides/QUICK_START.md) for getting started

### For Development
1. [QUICK_START.md](guides/QUICK_START.md) - Setup and workflow
2. [SYSTEM_ARCHITECTURE.md](architecture/SYSTEM_ARCHITECTURE.md) - Implementation details
3. [DOCUMENT_TEMPLATES.md](templates/DOCUMENT_TEMPLATES.md) - Document generation

### For Troubleshooting
1. [QUICK_START.md](guides/QUICK_START.md) - Common issues
2. [SYSTEM_ARCHITECTURE.md](architecture/SYSTEM_ARCHITECTURE.md) - Expected behavior

---

## 📋 Document Categories

All future markdown documentation will be organized into these categories:

### `architecture/`
- System design documents
- Data flow diagrams
- Component specifications
- API documentation

### `templates/`
- Document templates
- Code templates
- Configuration templates
- Example files

### `guides/`
- How-to guides
- Tutorials
- Quick references
- Best practices

---

## 🔍 Key Concepts

### Message Flow
Student submits form → Producer sends to exchanges → RabbitMQ routes to queues → Consumers generate documents

### Exchange Types
- **FANOUT**: Broadcasts to all queues (social assistance)
- **TOPIC**: Pattern-based routing (grant documents)

### Document Generation
- Course 1 students: 7 documents (including contract)
- Course 2+ students: 6 documents (no contract)

---

## 📚 Additional Resources

- **Original Assignment**: `../en.subject.pdf`
- **Docker Setup**: `../docker-compose.yml`
- **Main README**: `../README.md`

---

## 🤝 Contributing

When adding new documentation:
1. Place it in the appropriate category folder
2. Update this README with a link
3. Follow the existing markdown format
4. Include clear examples where applicable

---

## 📝 Documentation Standards

All documentation should:
- Use clear, concise language
- Include code examples where relevant
- Provide visual diagrams when helpful
- Reference related documents
- Be kept up-to-date with code changes

---

## Prerequisites

- Docker and Docker Compose installed
- Java 21 (LTS) with GraalVM
- Maven or Gradle (for building Java projects)

---

## Quick Start

### 1. Start RabbitMQ

```bash
docker-compose up -d
```

### 2. Access RabbitMQ Management UI

```
http://localhost:15672
```

**Login credentials:**
- Username: `admin`
- Password: `admin`

### 3. Verify Status

```bash
docker-compose ps
```

---

Last Updated: 2025-11-14

