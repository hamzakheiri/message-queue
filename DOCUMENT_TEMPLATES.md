# Document Templates

This file contains text templates for all 7 document types that will be generated.

---

## 1. Food Application

**File:** `{studentId}_food_application_{timestamp}.txt`

**Consumer:** FoodApplicationGenerator

**Queue:** social_food

**Template:**
```
═══════════════════════════════════════════════
        FOOD ASSISTANCE APPLICATION
═══════════════════════════════════════════════

Student Information:
--------------------
Name:           {name}
Student ID:     {studentId}
Date of Birth:  {dateOfBirth}
Course:         {course}

Contact Information:
--------------------
Phone:          {phone}
Email:          {email}
Address:        {address}
                {city}, {zipCode}

Application Details:
--------------------
I hereby apply for food assistance program to support
my nutritional needs during my studies.

Application Date: {currentDate}

Signature: _____________________
```

---

## 2. Financial Assistance Application

**File:** `{studentId}_financial_assistance_{timestamp}.txt`

**Consumer:** FinancialAssistanceApplicationGenerator

**Queue:** financial_assistance

**Template:**
```
═══════════════════════════════════════════════
    FINANCIAL ASSISTANCE APPLICATION
═══════════════════════════════════════════════

Applicant Information:
----------------------
Full Name:      {name}
Student ID:     {studentId}
Date of Birth:  {dateOfBirth}
Course Year:    {course}

Contact Details:
----------------
Phone:          {phone}
Email:          {email}

Residential Address:
--------------------
{address}
{city}, {zipCode}

Purpose:
--------
I hereby request financial assistance to support my
educational expenses and living costs during my studies.

Application Date: {currentDate}

Applicant Signature: _____________________
```

---

## 3. Transportation Costs Application

**File:** `{studentId}_transportation_costs_{timestamp}.txt`

**Consumer:** TransportationCostsApplicationGenerator

**Queue:** transportation_costs

**Template:**
```
═══════════════════════════════════════════════
   TRANSPORTATION COSTS ASSISTANCE
═══════════════════════════════════════════════

Student Details:
----------------
Name:           {name}
Student ID:     {studentId}
Course:         Year {course}
Phone:          {phone}
Email:          {email}

Home Address:
-------------
{address}
{city}, {zipCode}

Request:
--------
I request assistance for transportation costs to cover
my daily commute to the training center.

Submitted: {currentDate}

Student Signature: _____________________
```

---

## 4. Consent to Personal Data Processing

**File:** `{studentId}_consent_{timestamp}.txt`

**Consumer:** ConsentGenerator

**Queue:** grant_other_documents

**Template:**
```
═══════════════════════════════════════════════
  CONSENT TO PERSONAL DATA PROCESSING
═══════════════════════════════════════════════

I, {name} (Student ID: {studentId}), hereby give my
consent to the processing of my personal data for
educational and administrative purposes.

Personal Data:
--------------
Full Name:      {name}
Date of Birth:  {dateOfBirth}
Student ID:     {studentId}
Address:        {address}, {city}, {zipCode}
Phone:          {phone}
Email:          {email}
Course:         Year {course}

Declaration:
------------
I understand that my data will be processed in accordance
with applicable data protection laws and regulations.
I consent to the collection, storage, and processing of
my personal information for the purposes of:
- Academic administration
- Grant processing
- Communication regarding my studies
- Statistical analysis

I have the right to withdraw this consent at any time.

Date: {currentDate}

Signature: _____________________
```

---

## 5. Letter of Guarantee

**File:** `{studentId}_guarantee_letter_{timestamp}.txt`

**Consumer:** GuaranteeLetterGenerator

**Queue:** grant_other_documents

**Template:**
```
═══════════════════════════════════════════════
         LETTER OF GUARANTEE
═══════════════════════════════════════════════

Date: {currentDate}

To Whom It May Concern,

This letter serves as a guarantee for:

Student Information:
--------------------
Full Name:      {name}
Student ID:     {studentId}
Date of Birth:  {dateOfBirth}
Course Year:    {course}

Contact Information:
--------------------
Phone:          {phone}
Email:          {email}
Address:        {address}
                {city}, {zipCode}

Guarantee Statement:
--------------------
The student guarantees to:
1. Fulfill all academic obligations
2. Meet all financial commitments
3. Comply with institutional policies
4. Complete the course requirements
5. Maintain satisfactory academic progress

This guarantee is valid for the duration of the
student's enrollment in the program.

_____________________
Student Signature

Date: {currentDate}
```

---

## 6. Grant Application

**File:** `{studentId}_grant_application_{timestamp}.txt`

**Consumer:** GrantApplicationGenerator

**Queue:** grant_other_documents

**Template:**
```
═══════════════════════════════════════════════
      EDUCATIONAL GRANT APPLICATION
═══════════════════════════════════════════════

Applicant Information:
----------------------
Full Name:      {name}
Student ID:     {studentId}
Date of Birth:  {dateOfBirth}
Course Year:    {course}

Contact Details:
----------------
Phone:          {phone}
Email:          {email}

Residential Address:
--------------------
{address}
{city}, {zipCode}

Application Statement:
----------------------
I hereby apply for an educational grant to support
my studies. I commit to maintaining the required
academic standards and fulfilling all obligations
associated with this grant.

I understand that the grant is subject to:
- Academic performance requirements
- Regular attendance
- Compliance with institutional policies
- Timely submission of required documentation

Application Date: {currentDate}

Applicant Signature: _____________________
```

---

## 7. Grant Contract (Freshmen Only - Course 1)

**File:** `{studentId}_grant_contract_{timestamp}.txt`

**Consumer:** ContractGenerator

**Queue:** grant_contracts

**Binding Key:** grant.1.* (only matches course 1)

**Template:**
```
═══════════════════════════════════════════════
         EDUCATIONAL GRANT CONTRACT
═══════════════════════════════════════════════

CONTRACT NO: GRANT-{year}-{studentId}

This contract is entered into on {currentDate}

BETWEEN:
--------
The Training Center (hereinafter "The Institution")

AND:
----
{name} (hereinafter "The Student")

Student Details:
----------------
Student ID:     {studentId}
Date of Birth:  {dateOfBirth}
Course:         Year {course} (Freshman)

Contact Information:
--------------------
Phone:          {phone}
Email:          {email}
Address:        {address}
                {city}, {zipCode}

TERMS AND CONDITIONS:
---------------------

1. GRANT PROVISIONS
   The Institution agrees to provide educational grant
   support to the Student for the academic year.

2. STUDENT OBLIGATIONS
   The Student agrees to:
   a) Maintain a minimum academic standard
   b) Attend all required classes and activities
   c) Complete all assignments and examinations
   d) Comply with institutional policies
   e) Provide accurate information

3. DURATION
   This contract is valid for the current academic year
   and may be renewed subject to satisfactory performance.

4. TERMINATION
   This contract may be terminated if the Student fails
   to meet the obligations outlined herein.

5. GOVERNING LAW
   This contract is governed by applicable educational
   regulations and laws.

SIGNATURES:
-----------

For The Institution:

_____________________          Date: {currentDate}
Authorized Signatory


For The Student:

_____________________          Date: {currentDate}
{name}
Student ID: {studentId}
```

---

## Variable Placeholders

All templates use the following placeholders that will be replaced with actual student data:

- `{name}` - Student's full name
- `{studentId}` - Unique student identifier
- `{dateOfBirth}` - Student's date of birth
- `{course}` - Course year (1, 2, 3, 4, etc.)
- `{phone}` - Phone number
- `{email}` - Email address
- `{address}` - Street address
- `{city}` - City name
- `{zipCode}` - Postal/ZIP code
- `{currentDate}` - Current date when document is generated
- `{timestamp}` - Timestamp for unique file naming
- `{year}` - Current year

---

## Implementation Notes

1. **Text First, PDF Later:** Start by generating .txt files, then upgrade to PDF
2. **Template Engine:** Use simple string replacement or a template engine like Thymeleaf
3. **File Naming:** Include studentId and timestamp to avoid conflicts
4. **Shared Folder:** All consumers must have write access to the same directory
5. **Error Handling:** Log failures if document generation fails

