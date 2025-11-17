# Project Roadmap - Remaining Steps

## ✅ Completed So Far:

- [x] RabbitMQ Docker setup (docker-compose.yml)
- [x] Producer web application structure (Spring Boot)
- [x] Student submission form (4 fields: name, phone, course, address)
- [x] Basic RabbitMQ config (1 test queue)
- [x] Documentation structure

---

## 🚀 Remaining Steps:

### **Step 1: Configure RabbitMQ Topology** ⏳

**File**: `producer/src/main/java/fr/_42/producer/config/RabbitmqConfig.java`

**What to do**:
- Declare 2 exchanges (FANOUT + TOPIC)
- Declare 7 queues
- Create 7 bindings with routing patterns

**Why**: Without this, messages won't be routed to the correct queues.

---

### **Step 2: Implement Producer Message Sending** ⏳

**File**: `producer/src/main/java/fr/_42/producer/controller/StudentFormController.java`

**What to do**:
- Inject `RabbitTemplate`
- Send student data to both exchanges when form is submitted
- Use routing key: `grant.{course}.documents` for TOPIC exchange

**Why**: Currently the form just prints to console - need to actually send to RabbitMQ.

---

### **Step 3: Start RabbitMQ** ⏳

**Command**: `docker-compose up -d`

**What to do**:
- Start RabbitMQ container
- Verify it's running: `docker-compose ps`
- Access management UI: http://localhost:15672 (admin/admin)

**Why**: Producer needs RabbitMQ running to connect.

---

### **Step 4: Test Producer** ⏳

**What to do**:
- Start producer: `cd producer && mvn spring-boot:run`
- Open form: http://localhost:8080
- Submit test data for Course 1
- Check RabbitMQ UI to see messages in queues

**Expected result**:
- 3 messages in social assistance queues
- 4 messages in grant queues (including contract queue)

---

### **Step 5: Create Consumer Applications (7 total)** ⏳

**What to do**: Create 7 separate Java applications (can be simple console apps)

Each consumer should:
1. Connect to RabbitMQ
2. Listen to its specific queue
3. Receive student data (JSON)
4. Generate a text document with student info
5. Save to file: `{name}_{document_type}_{timestamp}.txt`

**Consumers needed**:
1. FoodApplicationGenerator → `food_application_queue`
2. FinancialAssistanceGenerator → `financial_assistance_queue`
3. TransportationCostsGenerator → `transportation_costs_queue`
4. ConsentGenerator → `consent_queue`
5. GuaranteeLetterGenerator → `guarantee_letter_queue`
6. GrantApplicationGenerator → `grant_application_queue`
7. GrantContractGenerator → `grant_contract_queue`

**Why**: These generate the actual documents from the messages.

---

### **Step 6: Test End-to-End Flow** ⏳

**Test Case 1 - Course 1 Student**:
- Submit form with Course = 1
- Expected: **7 text files** generated
- Verify contract document is created

**Test Case 2 - Course 2+ Student**:
- Submit form with Course = 2, 3, or 4
- Expected: **6 text files** generated
- Verify NO contract document

**Why**: Validates the TOPIC routing pattern works correctly.

---

### **Step 7: (Optional) Enhance Documents** ⏳

**What to do**:
- Use document templates from `docs/templates/DOCUMENT_TEMPLATES.md`
- Format documents with proper headers and structure
- Add timestamps and formatting

**Why**: Makes documents look professional.

---

### **Step 8: (Optional) Upgrade to PDF** ⏳

**What to do**:
- Add PDF library (e.g., iText, Apache PDFBox)
- Convert text documents to PDF format
- Keep same naming convention

**Why**: Assignment mentions PDF generation (but text files work for validation).

---

## 📊 Progress Tracker:

```
[████░░░░░░] 40% Complete

✅ Infrastructure setup
✅ Producer web form
⏳ RabbitMQ configuration (Step 1)
⏳ Producer integration (Step 2)
⏳ Consumer applications (Step 5)
⏳ End-to-end testing (Step 6)
```

---

## 🎯 Next Immediate Action:

**Start with Step 1**: Update `RabbitmqConfig.java` to declare all exchanges, queues, and bindings.

This is the foundation - without it, nothing else will work!

