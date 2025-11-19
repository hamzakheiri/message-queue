# Message Queue System - RabbitMQ Document Generator

A distributed document generation system using RabbitMQ message broker to generate multiple student documents from a single form submission.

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
- Username: `admin`
- Password: `admin`

### 3. Verify Status
```bash
docker-compose ps
```

---

## Project Structure

```
message-queue/
├── docker-compose.yml              # RabbitMQ setup
├── README.md                       # This file
├── en.subject.pdf                  # Original assignment
├── docs/                           # Documentation
│   ├── README.md                   # Full documentation
│   ├── architecture/               # System architecture docs
│   │   └── SYSTEM_ARCHITECTURE.md
│   ├── templates/                  # Document templates
│   │   └── DOCUMENT_TEMPLATES.md
│   └── guides/                     # How-to guides
│       └── QUICK_START.md
├── producer/                       # Spring Boot producer (to be created)
│   └── StudentsDataProducer/
├── consumers/                      # Java console consumers (to be created)
│   ├── FoodApplicationGenerator/
│   ├── FinancialAssistanceApplicationGenerator/
│   ├── TransportationCostsApplicationGenerator/
│   ├── ConsentGenerator/
│   ├── GuaranteeLetterGenerator/
│   ├── GrantApplicationGenerator/
│   └── ContractGenerator/
└── shared-documents/               # Generated documents output
```

---

## Documentation

**All documentation is organized in the [`docs/`](docs/) directory.**

### Quick Links
- [Documentation Index](docs/INDEX.md) - Quick reference to all docs
- [Full Documentation](docs/README.md) - Complete documentation overview
- [Quick Start Guide](docs/guides/QUICK_START.md) - Get started quickly

### By Category
- **Architecture**: [System Architecture](docs/architecture/SYSTEM_ARCHITECTURE.md) - Complete data flow and component design
- **Templates**: [Document Templates](docs/templates/DOCUMENT_TEMPLATES.md) - All 7 document templates with examples
- **Guides**:
  - [Quick Start](docs/guides/QUICK_START.md)
  - [RabbitMQ Concepts](docs/guides/RABBITMQ_CONCEPTS.md)
  - [Spring Boot Setup](docs/guides/SPRING_RABBITMQ_SETUP.md)
  - [Consumer Setup](docs/guides/CONSUMER_SETUP.md)
  - [Docker Consumers](docs/guides/DOCKER_CONSUMERS.md)
  - [Project Roadmap](docs/guides/PROJECT_ROADMAP.md)

---

## System Overview

### Components
1. **Producer**: Spring Boot web application for student data input
2. **RabbitMQ Broker**: Message routing and queuing
3. **Consumers**: 7 Java console applications that generate documents

### Exchanges
- **SOCIAL_ASSISTANCE_EXCHANGE** (FANOUT) - Broadcasts to all social assistance queues
- **GRANT_EXCHANGE** (TOPIC) - Routes based on course number

### Generated Documents
- Food Application
- Financial Assistance Application
- Transportation Costs Application
- Consent to Personal Data Processing
- Letter of Guarantee
- Grant Application
- Grant Contract (Course 1 only)

---

## Development Status

- [x] RabbitMQ setup
- [x] Documentation
- [ ] Producer application
- [ ] Consumer applications
- [ ] Testing

---

## Learn More

For detailed information, see the [documentation](docs/) directory.

---

## Docker Commands

```bash
# Start RabbitMQ
docker-compose up -d

# Stop RabbitMQ
docker-compose down

# View logs
docker-compose logs -f rabbitmq

# Restart
docker-compose restart

# Stop and remove all data
docker-compose down -v
```

---
