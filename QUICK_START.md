# Quick Start Guide

## ✅ Step 1: RabbitMQ is Running!

Your RabbitMQ container is now running successfully.

### Access RabbitMQ Management UI

Open your browser and go to:
```
http://localhost:15672
```

**Login:**
- Username: `admin`
- Password: `admin`

### Container Status

```bash
# Check if RabbitMQ is running
docker-compose ps

# View logs
docker-compose logs -f rabbitmq

# Stop RabbitMQ
docker-compose down

# Start RabbitMQ
docker-compose up -d
```

---

## 📋 What's Next?

### Current Status:
- ✅ RabbitMQ broker is running
- ✅ Management UI is accessible
- ✅ Documentation created (SYSTEM_ARCHITECTURE.md, DOCUMENT_TEMPLATES.md)
- ⬜ Producer application (Spring Boot)
- ⬜ Consumer applications (7 Java console apps)
- ⬜ Shared documents folder

### Next Steps:

1. **Create the Producer (Spring Boot Web App)**
   - Set up Spring Boot project with RabbitMQ dependencies
   - Create web form for student data input
   - Configure exchanges, queues, and bindings
   - Implement message publishing to both exchanges

2. **Create the Consumers (7 Java Console Apps)**
   - FoodApplicationGenerator
   - FinancialAssistanceApplicationGenerator
   - TransportationCostsApplicationGenerator
   - ConsentGenerator
   - GuaranteeLetterGenerator
   - GrantApplicationGenerator
   - ContractGenerator

3. **Test the Complete System**
   - Submit student data through web form
   - Verify messages are routed correctly
   - Check that all documents are generated

---

## 🔍 Verify RabbitMQ in Browser

Once you access http://localhost:15672, you should see:

1. **Overview Tab**: System status and message rates
2. **Connections Tab**: Active connections (will show when apps connect)
3. **Channels Tab**: Communication channels
4. **Exchanges Tab**: Will show our exchanges once created:
   - SOCIAL_ASSISTANCE_EXCHANGE (fanout)
   - GRANT_EXCHANGE (topic)
5. **Queues Tab**: Will show our queues once created:
   - social_food
   - financial_assistance
   - transportation_costs
   - grant_other_documents
   - grant_contracts

---

## 📊 Expected System Behavior

### When a Course 1 Student Submits the Form:

**Input:**
```json
{
  "name": "John Doe",
  "studentId": "STU2024001",
  "course": 1,
  "phone": "+1-555-123-4567",
  "email": "john.doe@example.com",
  "address": "123 Main St",
  "city": "New York",
  "zipCode": "10001"
}
```

**Output (7 documents):**
1. `STU2024001_food_application_[timestamp].txt`
2. `STU2024001_financial_assistance_[timestamp].txt`
3. `STU2024001_transportation_costs_[timestamp].txt`
4. `STU2024001_consent_[timestamp].txt`
5. `STU2024001_guarantee_letter_[timestamp].txt`
6. `STU2024001_grant_application_[timestamp].txt`
7. `STU2024001_grant_contract_[timestamp].txt` ← Only for course 1

### When a Course 2+ Student Submits the Form:

**Output (6 documents):**
- Same as above, but NO contract (document #7)

---

## 🛠️ Troubleshooting

### Can't Access Management UI?
- Make sure RabbitMQ is running: `docker-compose ps`
- Check if port 15672 is available
- Try: `docker-compose restart`

### Container Won't Start?
```bash
# View detailed logs
docker-compose logs rabbitmq

# Reset everything
docker-compose down -v
docker-compose up -d
```

### Need to Change Ports?
Edit `docker-compose.yml` and change the host ports:
```yaml
ports:
  - "5673:5672"    # AMQP
  - "15673:15672"  # Management UI
```

---

## 📚 Reference Documents

- **SYSTEM_ARCHITECTURE.md** - Complete system design and data flow
- **DOCUMENT_TEMPLATES.md** - All 7 document templates
- **README.md** - Full project documentation
- **en.subject.pdf** - Original assignment

---

## 🎯 Development Workflow

1. **Start RabbitMQ**: `docker-compose up -d`
2. **Develop Producer**: Create Spring Boot app
3. **Develop Consumers**: Create 7 Java console apps
4. **Test**: Submit form → verify documents generated
5. **Monitor**: Use RabbitMQ Management UI to watch messages flow
6. **Stop**: `docker-compose down` when done

---

## 💡 Tips

- Keep the Management UI open while developing to monitor message flow
- Start with text files (.txt) before implementing PDF generation
- Test with one consumer first, then add the rest
- Use the routing key pattern to test Course 1 vs Course 2+ students
- Check the shared-documents folder to verify output

---

Ready to build the producer application? 🚀

