# Secure Java Web Server (SaaS Assignment)

## Overview
This project is a prototype secure web server developed in Java using low-level socket programming for a secure software engineering assignment. It demonstrates core HTTP functionality together with practical secure coding measures, structured design, and testing evidence gathered on a Fedora Linux virtual machine.

The server supports:
- HTTP `GET` requests for static file serving
- HTTP `POST` requests for form submission
- Serving files from subdirectories under `www/`
- Input validation
- Logging and auditing
- Basic security protections such as path traversal prevention and request size limiting
- Explicit HTTP responses including `200`, `400`, `404`, `405`, and `413`

## Assignment Alignment
This prototype was built to address the main functional and security requirements in the assignment brief.

Implemented areas include:
- Organised Java package structure covering server, HTTP, routing, service, security, and logging concerns
- Multi-threaded request handling using a dedicated thread per client connection
- Safe resource handling with try-with-resources and controlled socket/file lifecycle management
- Handling of untrusted input through request parsing, validation, file path normalisation, and request size checks
- Error handling with explicit HTTP responses for common failure cases
- Logging and auditing of requests, failures, and security-relevant events
- Validation and testing carried out on a Fedora Linux VM

Current limitations that should be acknowledged in the report:
- HTTPS/TLS is not implemented because it is outside the prototype scope in the brief
- Form submission is implemented via `POST`; accepting submission data via `GET` is not yet implemented
- OS-level sandboxing/isolation is not fully implemented beyond thread separation

## Version Control and Development Practice
The project was developed using version control with Git as part of standard software engineering practice. Version control was used to:
- Track incremental changes during development
- Preserve a history of implementation and testing progress
- Support safer experimentation and rollback when needed
- Demonstrate disciplined development workflow expected by the assignment

Inline comments and the package structure were also used to support peer review and maintainability.

## Features

### Core Functionality
- Multi-threaded HTTP server
- Static file serving from `www/`
- Subdirectory support
- Custom 404 error page

### Form Handling
- HTML form submission via `POST`
- Data stored in CSV format
- Server-side validation

### Security Features
- Path traversal protection
- Request size limiting
- Input validation
- File type restrictions
- Safe error handling with explicit status codes

### Logging
- Request logging
- Error logging
- Security-related events recorded

## Project Structure

```
secure-web-server-java/
│
├── src/
│   └── main/java/com/example/server/
│       ├── server/        (Server + ClientHandler)
│       ├── http/          (Request/Response handling)
│       ├── routing/       (Router)
│       ├── service/       (Business logic)
│       ├── security/      (Validation + limits)
│       └── logging/       (AuditLogger)
│
├── www/                  (Static files)
│   ├── index.html
│   ├── 404.html
│   └── form/
│
├── data/
│   └── submissions.csv
│
├── logs/
│   └── server.log
│
└── pom.xml
## Requirements
- Java JDK 21 or higher
- Maven 3.9+
- Linux, Fedora VM, Windows, or macOS
- Any Java IDE or text editor such as VS Code
## Build and Run

### 1. Open a Terminal
Navigate to project root:

```bash
cd secure-web-server-java
```

### 2. Build the Project

```bash
mvn clean
mvn compile
```
### 3. Run the Server

```bash
mvn exec:java
```

### 4. Open in a Browser
Visit:

```text
http://localhost:8080/
```

## Fedora VM Validation
This project was tested on a Fedora Linux virtual machine as required by the assignment brief.

The following checks were completed successfully on the VM:
- Project builds with Maven
- Server starts and listens on port `8080`
- Static files are served correctly using `GET`
- Files in subdirectories are served correctly
- HTML pages render in Firefox
- Form submission works using `POST`
- Valid submissions are stored in `data/submissions.csv`
- Invalid submissions are rejected with `400 Bad Request`
- Missing files return `404 Not Found`
- Unsupported methods return `405 Method Not Allowed`
- Oversized request bodies return `413 Payload Too Large`
- Path traversal attempts are blocked
- Requests and security-relevant events are recorded in `logs/server.log`

This provides direct evidence that the project can compile, run, and be exercised on Linux in a way that is consistent with the assignment expectations.

## Testing

### Browser Tests
Open these URLs in Firefox or another browser:

- `http://localhost:8080/`
- `http://localhost:8080/pages/about.html`
- `http://localhost:8080/form/form.html`
- `http://localhost:8080/doesnotexist.html`

Expected browser behaviour:
- `/` loads the homepage
- `/pages/about.html` loads a file from a subdirectory
- `/form/form.html` renders the HTML form
- `/doesnotexist.html` displays the custom 404 page

### Command-Line Tests on Fedora/Linux

#### GET request

```bash
curl -i http://localhost:8080/
```

#### Subdirectory file

```bash
curl -i http://localhost:8080/pages/about.html
```

#### 404 test

```bash
curl -i http://localhost:8080/doesnotexist.html
```

#### POST test (valid submission)

```bash
curl -i -X POST http://localhost:8080/submit \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "name=Ali&email=ali@gmail.com&message=Hello"
```

#### POST test (invalid submission)

```bash
curl -i -X POST http://localhost:8080/submit \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "name=&email=bad&message="
```

#### Unsupported method test

```bash
curl -i -X PUT http://localhost:8080/
```

#### Path traversal protection test

```bash
curl --path-as-is -i http://localhost:8080/../../etc/passwd
```

#### Request size limit test

```bash
MSG=$(printf 'A%.0s' {1..5000})
curl -i -X POST http://localhost:8080/submit \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "name=Ali&email=ali@gmail.com&message=$MSG"
```

### Windows Equivalents
If testing from Windows PowerShell, use `curl.exe` instead of `curl`, for example:

```powershell
curl.exe -i http://localhost:8080/
```

## Expected Behaviour

- `/` returns `200 OK` and loads the homepage
- `/pages/about.html` returns `200 OK`
- `/form/form.html` returns `200 OK` and renders correctly in a browser
- Invalid URLs return `404 Not Found`
- Valid form submissions return `200 OK` and display the success page
- Invalid form submissions return `400 Bad Request`
- Unsupported methods such as `PUT` return `405 Method Not Allowed`
- Oversized POST requests return `413 Payload Too Large`
- Path traversal attempts are blocked
- Successful submissions are stored in `data/submissions.csv`
- Requests are recorded in `logs/server.log`
---
## Data Storage

Form submissions are stored in:

```text
data/submissions.csv
```

## Logs

Server logs are stored in:

```text
logs/server.log
```

## Limitations

- No HTTPS or TLS support
- No authentication or session management
- Basic HTTP parsing only
- Form submission is implemented with `POST`; accepting submission data via `GET` is not yet implemented
- OS-level sandboxing is not fully implemented in this prototype
- Prototype only and not production-ready

## Author

SaaS Assignment - Secure Java Web Server Prototype



