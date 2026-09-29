# SmartPay

SmartPay is a full-stack banking and payments application built with a React frontend, Spring Boot backend, and automated test suites using Java Selenium, Cucumber, and Python Playwright. It supports user login, OTP verification, dashboard flows, recurring payments, and API automation checks.

This project is organized into the following main areas:

- `frontend/` - React + Vite frontend application
- `backend/` - Spring Boot backend application
- `qa-automation/smartpay-ui-tests/` - Java + Selenium + Cucumber UI automation
- `qa-automation/smartpay-api-tests/` - Java + REST Assured API automation
- `qa-automation/smartpay-ui-tests-cucumber-python/` - Python + Behave + Playwright UI automation

## Project architecture

- Frontend: React, Vite, Material UI
- Backend: Java 21, Spring Boot 4.x, Spring Security, JPA, JWT, Mail
- Email testing: MailHog
- UI automation (Java): Selenium WebDriver + Cucumber + JUnit
- UI automation (Python): Playwright + Behave
- API automation: REST Assured + Cucumber or Java test framework

## Required software

Install these before running the app or test suite:

- Java 21
- Maven
- Node.js 18+ or newer
- Python 3.10+
- Git
- MailHog
- Chrome or Chromium (for Playwright)
- VS Code or any preferred IDE

## Clone and setup

```bash
git clone <your-repository-url>
cd smartpay
```

If you are using a branch-based workflow, switch to the development branch if available:

```bash
git checkout develop
```

## Local application URLs

Once the stack is running, you can access:

- Frontend: http://localhost:5173
- Backend API: http://localhost:8080
- Swagger / OpenAPI UI: http://localhost:8080/swagger-ui/index.html
- MailHog UI: http://localhost:8025
- H2 Console (if enabled in local setup): http://localhost:8080/h2-console

## Default test credentials

The seeded test user is usually:

- Email: `test@example.com`
- Password: `Test@1234`

This is the credential used for the login and OTP flow in automation and local validation.

## Run the application stack

### 1) Start MailHog

MailHog is required for OTP email delivery.

#### Windows

```powershell
mailhog.exe
```

If `mailhog.exe` is not on PATH, open the MailHog installation folder and run it directly.

#### macOS / Linux

```bash
mailhog
```

Then open:

```text
http://localhost:8025
```

### 2) Start the backend

Use Maven from the backend folder:

```bash
cd backend
mvn spring-boot:run
```

If your IDE supports running Spring Boot apps directly, run the main class `SmartPayBackEndApplication` from the backend project.

The backend usually starts on:

```text
http://localhost:8080
```

### 3) Start the frontend

```bash
cd frontend
npm install
npm run dev
```

The frontend should run on:

```text
http://localhost:5173
```

## Backend details

The backend is a Spring Boot project with:

- Spring Security
- JWT-based auth
- JPA and database persistence
- OTP flow and mail sending
- REST API endpoints for user, payment, and recurring-payment features

Main project path:

```text
backend/
```

Key build file:

```text
backend/pom.xml
```

Run tests for the Java backend with:

```bash
cd backend
mvn test
```

## Java + Selenium automation project

The Java-based UI automation suite is under:

```text
qa-automation/smartpay-ui-tests/
```

This project uses:

- Java 21
- Maven
- Selenium WebDriver
- Cucumber
- JUnit
- WebDriverManager (for browser driver setup)

### Run Java Selenium tests

```bash
cd qa-automation/smartpay-ui-tests
mvn test
```

You may also run only a specific Cucumber feature or test tag depending on the project configuration.

## Python + Playwright automation project

The Python automation project is here:

```text
qa-automation/smartpay-ui-tests-cucumber-python/
```

This project uses:

- Python 3.10+
- Behave (Cucumber-style BDD)
- Playwright
- Requests

### Install Python dependencies

```bash
cd qa-automation/smartpay-ui-tests-cucumber-python
python -m venv .venv
```

Activate the virtual environment:

#### Windows (PowerShell)

```powershell
.\.venv\Scripts\Activate.ps1
```

#### Windows (cmd)

```cmd
.venv\Scripts\activate.bat
```

#### macOS / Linux

```bash
source .venv/bin/activate
```

Then install dependencies:

```bash
pip install -r requirements.txt
python -m playwright install chromium
```

### Run the Python suite

#### Run all Behave tests

```bash
python -m behave
```

#### Run a single feature

```bash
python -m behave features/F1_TestLogin.feature
```

#### Run with custom runner (recommended)

The project includes a custom runner that generates multiple reports:

```bash
python runner.py
```

This runner creates:

- `pretty.output`
- `report.json`
- `report.html`
- JUnit XML results in `reports/`

### Where to find the reports

After running the Python suite, check:

```text
qa-automation/smartpay-ui-tests-cucumber-python/
├── pretty.output
├── report.json
├── report.html
└── reports/
```

Open `report.html` in a browser to view the generated HTML summary.

## API automation project

The API automation project is in:

```text
qa-automation/smartpay-api-tests/
```

This project typically tests REST endpoints using Java and REST Assured.

### Run API tests

```bash
cd qa-automation/smartpay-api-tests
mvn test
```

## Troubleshooting

### Browser not opening

This usually means one of these is wrong:

- Frontend is not running on `http://localhost:5173`
- Playwright browser binaries are not installed
- The app is failing to start on the backend

Fix:

```bash
cd qa-automation/smartpay-ui-tests-cucumber-python
python -m playwright install chromium
```

And ensure the app is running:

```bash
cd backend
mvn spring-boot:run
cd frontend
npm run dev
```

### OTP not received in MailHog

Check:

- MailHog is running
- Backend mail sender is configured correctly
- Backend is running and you are using valid credentials

Open MailHog UI:

```text
http://localhost:8025
```

### Java or Maven issues

Make sure Java 21 is installed and active in PATH:

```bash
java -version
mvn -version
```

### Node dependencies issues

```bash
cd frontend
rm -rf node_modules package-lock.json
npm install
```

## Useful commands summary

### Backend

```bash
cd backend
mvn spring-boot:run
```

### Frontend

```bash
cd frontend
npm install
npm run dev
```

### Java Selenium UI tests

```bash
cd qa-automation/smartpay-ui-tests
mvn test
```

### Python Playwright Behave suite

```bash
cd qa-automation/smartpay-ui-tests-cucumber-python
python -m venv .venv
# activate venv here
pip install -r requirements.txt
python -m playwright install chromium
python -m behave
# or
python runner.py
```

### API tests

```bash
cd qa-automation/smartpay-api-tests
mvn test
```

## Development notes

- The frontend and backend must both be running for end-to-end automation flows to work.
- OTP-based login flow depends on MailHog and valid backend SMTP configuration.
- The Python Playwright suite is the most direct way to simulate real browser interactions for the SmartPay UI.
- Java Selenium tests are useful for traditional Cucumber-style UI automation in the Java ecosystem.

## Security and code guidelines

- Admin endpoints must include `/admin` in the route path where required.
- User-owned resources should always verify ownership using the authenticated user context before committing actions.
- New routes and endpoints need to be reviewed for authorization and security checks.

## Final note

This project includes multiple automation approaches, so you can choose the stack that matches your workflow:

- Use Java Selenium when you want Maven-based Java UI automation.
- Use Python Playwright when you want a lightweight, browser-based BDD flow with detailed reports.
- Use the backend and frontend together for full end-to-end testing with actual app behavior.

This repository is designed for full-stack development, testing, and automation in a realistic banking application flow.
# smartpayappwithautomation
# smartpayappwithautomation
