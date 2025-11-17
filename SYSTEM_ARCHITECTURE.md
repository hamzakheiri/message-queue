# Message Queue System - Data Flow Architecture

## System Overview

This document describes the complete data flow through the RabbitMQ-based document generation system.

---

## Components

### 1. Producer
- **StudentsDataProducer** (Spring Boot Web Application)
  - Provides web form for student data input
  - Creates exchanges, queues, and bindings on startup
  - Sends messages to multiple exchanges simultaneously

### 2. RabbitMQ Broker
- **SOCIAL_ASSISTANCE_EXCHANGE** (Type: FANOUT)
- **GRANT_EXCHANGE** (Type: TOPIC)

### 3. Consumers (7 Java Console Applications)
- FoodApplicationGenerator
- FinancialAssistanceApplicationGenerator
- TransportationCostsApplicationGenerator
- ConsentGenerator
- GuaranteeLetterGenerator
- GrantApplicationGenerator
- ContractGenerator

---

## Data Flow Diagram

```
┌─────────────────────────────────────────────────────────────────────┐
│                         STUDENT INPUT (Web Form)                     │
│                                                                       │
│  Name: John Doe                    Course: 1                         │
│  Phone: +1-555-123-4567           Email: john.doe@example.com        │
│  Address: 123 Main Street, Apt 4B  City: New York                    │
│  Student ID: STU2024001           Date of Birth: 2005-03-15          │
└───────────────────────────────┬─────────────────────────────────────┘
                                │
                                ▼
                ┌───────────────────────────────┐
                │   StudentsDataProducer        │
                │   (Spring Boot Web App)       │
                └───────────┬───────────────────┘
                            │
                            │ Sends JSON message to BOTH exchanges
                            │
            ┌───────────────┴────────────────┐
            │                                │
            ▼                                ▼
┌───────────────────────────┐    ┌──────────────────────────────┐
│ SOCIAL_ASSISTANCE_EXCHANGE│    │    GRANT_EXCHANGE            │
│      (FANOUT)             │    │      (TOPIC)                 │
│                           │    │  Routing Key:                │
│  Broadcasts to ALL queues │    │  grant.{course}.documents    │
└───────────┬───────────────┘    └────────┬─────────────────────┘
            │                             │
            │                             │
    ┌───────┼────────┐           ┌────────┼──────────────┐
    │       │        │           │        │              │
    ▼       ▼        ▼           ▼        ▼              ▼
┌────────┐ ┌──────┐ ┌──────┐  ┌─────┐  ┌─────┐      ┌─────┐
│social_ │ │finan-│ │trans-│  │grant│  │grant│      │grant│
│food    │ │cial_ │ │porta-│  │_other│ │_other│     │_con-│
│        │ │assis-│ │tion_ │  │_docu-│ │_docu-│     │tracts│
│        │ │tance │ │costs │  │ments │ │ments │     │     │
└───┬────┘ └───┬──┘ └───┬──┘  └──┬───┘ └──┬───┘     └──┬──┘
    │          │        │        │        │            │
    │          │        │        │        │            │
    │          │        │        │        │            │ Binding Key:
    │          │        │        │        │            │ grant.1.*
    │          │        │        │        │            │ (Freshmen only)
    │          │        │        │        │            │
    │          │        │        │        │            │
    │          │        │        │        │            │ Binding Key:
    │          │        │        │        │            │ grant.#
    │          │        │        │        │            │ (All courses)
    ▼          ▼        ▼        ▼        ▼            ▼
┌─────────┐ ┌──────┐ ┌──────┐ ┌──────┐ ┌──────┐   ┌──────┐
│Food     │ │Finan-│ │Trans-│ │Consent│ │Guaran│  │Contract│
│Applica- │ │cial  │ │porta-│ │Genera-│ │tee   │  │Genera- │
│tion     │ │Assis-│ │tion  │ │tor   │ │Letter│  │tor     │
│Generator│ │tance │ │Costs │ │      │ │Genera│  │        │
│         │ │Appli-│ │Appli-│ │      │ │tor   │  │        │
│         │ │cation│ │cation│ │      │ │      │  │        │
│         │ │Gener-│ │Gener-│ │      │ │      │  │        │
│         │ │ator  │ │ator  │ │      │ │      │  │        │
└────┬────┘ └───┬──┘ └───┬──┘ └───┬──┘ └───┬──┘  └───┬───┘
     │          │        │        │        │         │
     │          │        │        │        │         │
     └──────────┴────────┴────────┴────────┴─────────┘
                         │
                         ▼
              ┌──────────────────────┐
              │  SHARED FOLDER       │
              │  (Generated PDFs)    │
              └──────────────────────┘
```

---

## Detailed Data Flow

### Step 1: Student Submits Form
**Input Data (JSON):**
```json
{
  "name": "John Doe",
  "phone": "+1-555-123-4567",
  "email": "john.doe@example.com",
  "course": 1,
  "address": "123 Main Street, Apt 4B",
  "city": "New York",
  "zipCode": "10001",
  "dateOfBirth": "2005-03-15",
  "studentId": "STU2024001"
}
```

### Step 2: Producer Sends Messages

**Message 1 → SOCIAL_ASSISTANCE_EXCHANGE (FANOUT)**
- Exchange Type: FANOUT
- Routing Key: (ignored in FANOUT)
- Message: Full JSON student data

**Message 2 → GRANT_EXCHANGE (TOPIC)**
- Exchange Type: TOPIC
- Routing Key: `grant.1.documents` (where 1 = course number)
- Message: Full JSON student data

---

## Routing Logic

### SOCIAL_ASSISTANCE_EXCHANGE (FANOUT)
FANOUT exchanges broadcast to ALL bound queues regardless of routing key.

| Queue | Bound? | Consumer | Output |
|-------|--------|----------|--------|
| social_food | ✓ | FoodApplicationGenerator | food_application.txt/pdf |
| financial_assistance | ✓ | FinancialAssistanceApplicationGenerator | financial_assistance.txt/pdf |
| transportation_costs | ✓ | TransportationCostsApplicationGenerator | transportation_costs.txt/pdf |

**Result:** 3 documents generated

---

### GRANT_EXCHANGE (TOPIC)
TOPIC exchanges route based on pattern matching.

**For Course 1 Student (Routing Key: `grant.1.documents`):**

| Queue | Binding Key | Match? | Consumers | Output |
|-------|-------------|--------|-----------|--------|
| grant_other_documents | grant.# | ✓ | ConsentGenerator | consent.txt/pdf |
| grant_other_documents | grant.# | ✓ | GuaranteeLetterGenerator | guarantee_letter.txt/pdf |
| grant_other_documents | grant.# | ✓ | GrantApplicationGenerator | grant_application.txt/pdf |
| grant_contracts | grant.1.* | ✓ | ContractGenerator | grant_contract.txt/pdf |

**Result:** 4 documents generated

**Total for Course 1:** 7 documents

---

**For Course 2+ Student (Routing Key: `grant.2.documents`, `grant.3.documents`, etc.):**

| Queue | Binding Key | Match? | Consumers | Output |
|-------|-------------|--------|-----------|--------|
| grant_other_documents | grant.# | ✓ | ConsentGenerator | consent.txt/pdf |
| grant_other_documents | grant.# | ✓ | GuaranteeLetterGenerator | guarantee_letter.txt/pdf |
| grant_other_documents | grant.# | ✓ | GrantApplicationGenerator | grant_application.txt/pdf |
| grant_contracts | grant.1.* | ✗ | - | - |

**Result:** 3 documents generated

**Total for Course 2+:** 6 documents

---

## Output Files

All generated files are saved to a shared folder with naming convention:
`{studentId}_{documentType}_{timestamp}.txt` (or .pdf)

### Example Output for John Doe (Course 1):
```
shared-documents/
├── STU2024001_food_application_20251114_143022.txt
├── STU2024001_financial_assistance_20251114_143022.txt
├── STU2024001_transportation_costs_20251114_143022.txt
├── STU2024001_consent_20251114_143023.txt
├── STU2024001_guarantee_letter_20251114_143023.txt
├── STU2024001_grant_application_20251114_143023.txt
└── STU2024001_grant_contract_20251114_143023.txt
```

---

## Message Flow Timeline

```
T+0ms:   Student submits form
T+10ms:  Producer receives form data
T+15ms:  Producer sends to SOCIAL_ASSISTANCE_EXCHANGE
T+15ms:  Producer sends to GRANT_EXCHANGE (parallel)
T+20ms:  SOCIAL_ASSISTANCE_EXCHANGE broadcasts to 3 queues
T+20ms:  GRANT_EXCHANGE routes to matching queues
T+25ms:  All 7 consumers receive messages
T+100ms: Consumers generate and save documents
T+150ms: All documents available in shared folder
```

---

## Key Concepts

### FANOUT Exchange
- Ignores routing keys
- Broadcasts to ALL bound queues
- Use case: When same message needs to go everywhere

### TOPIC Exchange
- Uses pattern matching on routing keys
- Wildcards:
  - `#` = matches zero or more words
  - `*` = matches exactly one word
- Use case: Selective routing based on criteria

### Routing Key Pattern Examples
- `grant.1.documents` matches `grant.1.*` ✓
- `grant.1.documents` matches `grant.#` ✓
- `grant.2.documents` matches `grant.1.*` ✗
- `grant.2.documents` matches `grant.#` ✓

---

## System Initialization

On startup, StudentsDataProducer creates:

1. **Exchanges:**
   - SOCIAL_ASSISTANCE_EXCHANGE (fanout)
   - GRANT_EXCHANGE (topic)

2. **Queues:**
   - social_food
   - financial_assistance
   - transportation_costs
   - grant_other_documents
   - grant_contracts

3. **Bindings:**
   - social_food → SOCIAL_ASSISTANCE_EXCHANGE
   - financial_assistance → SOCIAL_ASSISTANCE_EXCHANGE
   - transportation_costs → SOCIAL_ASSISTANCE_EXCHANGE
   - grant_other_documents → GRANT_EXCHANGE (key: grant.#)
   - grant_contracts → GRANT_EXCHANGE (key: grant.1.*)

