# Smart Support & Lead Triage Hub

A full-stack application that receives customer inquiries, uses Google Gemini to classify and analyse them, and provides an admin dashboard to manage the resulting leads and support requests.

## Project Overview

Smart Support & Lead Triage Hub helps businesses organise incoming customer inquiries. When a customer submits a message, the backend sends it to an LLM for classification. The application stores the inquiry and its structured AI analysis in PostgreSQL.

An administrator can view inquiries through a dashboard, filter the records, review AI-generated suggestions, and update each inquiry's status.

## Features

### Customer Inquiry Form
- Submit customer name, email, phone number, and message.
- At least one contact method is required: email or phone.
- Receive the AI classification after submission.

### AI-Powered Classification
Google Gemini analyses each inquiry and returns:
- **Category:** Sales, Support, Appointment, Billing, Spam, or Needs Manual Review.
- **Urgency:** Low, Medium, or High.
- **Summary:** A short description of the customer's issue or request.
- **Suggested Reply:** A polite and concise response draft.

### Admin Dashboard
- View stored customer inquiries.
- View category, urgency, summary, and suggested reply.
- Search inquiries and filter records.
- Update inquiry status to New, Reviewed, or Resolved.
- View inquiry details.

### Failure Handling
If the LLM request fails or its response cannot be processed, the application uses a fallback classification:
- Category: Needs Manual Review
- Urgency: Medium
- A safe fallback summary and suggested reply

The inquiry is still saved so that an LLM failure does not prevent the application from recording the customer's request.

### Database Persistence
Customer inquiries and their classification results are stored in PostgreSQL and remain available after refreshing the application.

## Technology Stack

| Layer | Technology |
|---|---|
| Frontend | Angular, TypeScript, HTML, CSS |
| Backend | Java 17, Spring Boot |
| Database | PostgreSQL |
| ORM | Spring Data JPA, Hibernate |
| AI Integration | Google Gemini API |
| Build Tool | Maven |
| API Communication | REST APIs |

## Application Architecture

1. The customer submits an inquiry through the Angular frontend.
2. Angular sends the request to the Spring Boot REST API.
3. The backend sends the inquiry message to Google Gemini.
4. Gemini returns structured classification data.
5. Spring Boot validates and stores the inquiry and its analysis in PostgreSQL.
6. The Angular admin dashboard retrieves and displays the saved records.
7. Administrators can update inquiry statuses through the REST API.

## Project Structure

```text
smart-support-lead-triage-hub/
│
├── backend/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/winnoviz/smartsupport/
│   │       │   ├── ai/
│   │       │   ├── controller/
│   │       │   ├── dto/
│   │       │   ├── exception/
│   │       │   ├── inquiry/
│   │       │   ├── repository/
│   │       │   ├── service/
│   │       │   ├── HealthController.java
│   │       │   └── SmartSupportBackendApplication.java
│   │       └── resources/
│   │           └── application.properties
│   └── pom.xml
│
├── frontend/
│   ├── src/
│   │   └── app/
│   │       ├── components/
│   │       │   ├── inquiry-form/
│   │       │   └── admin-dashboard/
│   │       ├── models/
│   │       ├── services/
│   │       ├── app.config.ts
│   │       └── app.routes.ts
│   ├── proxy.conf.json
│   └── package.json
│
├── .env.example
├── .gitignore
└── README.md
```

## Prerequisites

Install the following before running the project:

- Java JDK 17 or later
- Node.js and npm
- Angular CLI
- PostgreSQL
- Google Gemini API key

## Local Setup

### 1. Clone the Repository

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
cd smart-support-lead-triage-hub
```

### 2. Create the PostgreSQL Database

Open PostgreSQL and execute:

```sql
CREATE DATABASE smart_support_hub;
```

The Spring Boot application uses the database connection settings configured through environment variables.

### 3. Configure Environment Variables

Configure these environment variables on your system:

```text
DB_URL=jdbc:postgresql://localhost:5432/smart_support_hub
DB_USERNAME=postgres
DB_PASSWORD=your_postgresql_password
GOOGLE_API_KEY=your_gemini_api_key
```

Use your own PostgreSQL password and Gemini API key. Do not commit actual credentials or API keys to GitHub.

`.env.example` documents the required variables. Spring Boot does not automatically load that example file; configure the variables in your operating system or deployment environment.

### 4. Run the Backend

Open a terminal:

```bash
cd backend
```

Set Java 17 for the terminal if necessary, then run:

```bash
mvnw.cmd spring-boot:run
```

Backend address:

```text
http://localhost:8080
```

Health endpoint:

```text
http://localhost:8080/api/health
```

### 5. Run the Frontend

Open another terminal:

```bash
cd frontend
npm install
npx ng serve --proxy-config proxy.conf.json
```

Frontend address:

```text
http://localhost:4200
```

Admin dashboard:

```text
http://localhost:4200/admin
```

Keep both the backend and frontend running while using the application.

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/inquiries` | Submit a new inquiry |
| GET | `/api/inquiries` | Retrieve all inquiries |
| GET | `/api/inquiries/{id}` | Retrieve one inquiry |
| PATCH | `/api/inquiries/{id}/status?status=REVIEWED` | Update inquiry status |
| GET | `/api/health` | Check backend health |

### Example Inquiry Request

```json
{
  "customerName": "Aarav Mehta",
  "email": "aarav@example.com",
  "phone": "9876543210",
  "message": "I would like to know more about your annual subscription plans."
}
```

At least one contact method must be provided.

## Testing

Run backend tests from the `backend` directory:

```bash
mvnw.cmd clean test
```

Build the Angular frontend from the `frontend` directory:

```bash
npx ng build
```

## Security Notes

- API keys and database passwords must be stored as environment variables.
- Never upload `.env` files or real credentials to GitHub.
- `.env.example` should contain placeholder values only.

## Project Status

The application has been implemented for local development. Public deployment and the final project walkthrough are pending.