# Practice: Automate Build, Test, and Docker Image Publishing Using GitHub Actions

## Problem Statement

Prepare a fresh **LearnSphere Course Service** project for Continuous Integration and container image publishing using **GitHub Actions** and **GitHub Container Registry (GHCR)**.

The starter project should contain only the Course Service application code and its **service-layer test file**.

Do not include any existing:

- Dockerfile
- Docker Compose file
- Kubernetes manifest
- GitHub Actions workflow

Before configuring CI, verify that all Course Service tests pass locally.

---


## Task-1: Verify the Course Service Locally

### Task

Run the existing service-layer tests locally before creating the GitHub Actions workflow.

### Requirements

The project must:

- Contain the Course Service application code.
- Contain the service-layer test file.
- Run the tests successfully using Maven.
- Show that all tests pass before the project is pushed to GitHub.

Run:

```bash
mvn clean test
```

Expected result:

```text
BUILD SUCCESS
```

---

## Task-2: Push the Project to GitHub

### Task

Create a personal GitHub repository and push the Course Service project.

**Check Demo1 and Demo2 README.md file to follow the instructions to push to git**

### Requirements

- Create a new GitHub repository.
- Push the existing Course Service source code.
- Do not add Docker, Docker Compose, Kubernetes, or CI/CD files before starting the practice.
- Verify that the project is available in the repository.

---

## Task-3: Create the GitHub Actions Workflow

### Task

Create a GitHub Actions workflow that automatically builds and tests the Course Service.

### Requirements

Create:

```text
.github/workflows/ci.yml
```

Configure the workflow to:

- Run on push to `main`.
- Run on pull requests targeting `main`.
- Use Java 25.
- Run the Maven build and unit tests.
- Show whether the workflow passes or fails.

Expected flow:

```text
Code Push / Pull Request
        ↓
GitHub Actions
        ↓
Set up Java 25
        ↓
Maven Build + Tests
        ↓
Pass / Fail
```

---

## Task-4: Diagnose a Failing Workflow

### Task

Introduce a deliberate failure in one Course Service test and use GitHub Actions logs to diagnose it.

### Requirements

- Modify one assertion so that the test fails.
- Commit and push the change.
- Verify that the GitHub Actions workflow turns red.
- Open the workflow logs.
- Identify the failed test and the expected/actual values.
- Correct the test.
- Push the fix.
- Verify that the workflow returns to green.

Expected flow:

```text
Working Test
    ↓
Introduce Failure
    ↓
Push Code
    ↓
Workflow Fails
    ↓
Inspect Logs
    ↓
Fix Test
    ↓
Push Again
    ↓
Workflow Passes
```

---

## Task-5: Add Docker Image Build and GHCR Publishing

### Task

Extend the existing GitHub Actions workflow so that it builds and publishes a Course Service Docker image.

### Requirements

- Create a Dockerfile for the Course Service.
- Reuse the same `ci.yml` workflow.
- Add the required package publishing permission.
- Log in to GHCR using the GitHub-provided token.
- Build the Course Service Docker image.
- Publish the image to GHCR on push to `main`.
- Do not store credentials directly in the workflow file.

The workflow should include:

```yaml
permissions:
  contents: read
  packages: write
```

Use:

```text
GITHUB_TOKEN
```

for GHCR authentication.

GHCR image names must be lowercase. Tag the image as `ghcr.io/<lowercase-github-username>/course-service:latest`, either by writing your GitHub username in lowercase or by deriving a lowercase owner value in the workflow, for example:

```yaml
- name: Set lowercase image owner
  run: echo "OWNER_LC=${GITHUB_REPOSITORY_OWNER,,}" >> "$GITHUB_ENV"
```

and then using `ghcr.io/${{ env.OWNER_LC }}/course-service:latest` as the tag. Do not leave a placeholder such as `<github-username>` in the tag.

Expected flow:

```text
Push to main
     ↓
Build + Tests
     ↓
Tests Pass
     ↓
Build Docker Image
     ↓
Publish Image to GHCR
```

---

## Task-6: Verify the Published Image

### Task

Verify that the Course Service image is available in GitHub Packages.

### Requirements

Verify:

- The workflow completes successfully.
- The Docker image is published to GHCR.
- The Course Service package is visible in GitHub Packages.
- The expected tag, such as `latest`, is available.
- The image can be referenced using the GHCR image path.

Example:

```text
ghcr.io/<lowercase-github-username>/course-service:latest
```

Use the GitHub username in lowercase in the image path.

---

## Constraints

- Use a fresh Course Service project.
- Keep only the application code and service-layer test file initially.
- All tests must pass locally before configuring GitHub Actions.
- Do not start with Docker, Docker Compose, Kubernetes, or CI/CD files.
- Use GitHub Actions for build and test automation.
- Use GHCR for Docker image publishing.
- Publish the image only after the build and tests succeed.
- Use `GITHUB_TOKEN` for GHCR authentication.
- Do not store PATs or other credentials directly in `ci.yml`.
- Do not add Kubernetes deployment or self-hosted runner configuration.

---

## Project Structure

Initial project:

```text
course-service/
├── pom.xml
├── src/
│   ├── main/
│   │   └── ...
│   └── test/
│       └── ...ServiceTest.java
└── README.md
```

After completing the practice:

```text
course-service/
├── .github/
│   └── workflows/
│       └── ci.yml
├── src/
│   ├── main/
│   │   └── ...
│   └── test/
│       └── ...ServiceTest.java
├── Dockerfile
├── pom.xml
└── README.md
```

---

## Final Workflow

```text
Course Service
     ↓
Local Tests Pass
     ↓
Push to GitHub
     ↓
GitHub Actions
     ↓
Build + Unit Tests
     ↓
Pass
     ↓
Docker Image Build
     ↓
GHCR
     ↓
course-service:latest
```

---

## Evaluation Criteria

1. A GitHub Actions workflow is present at `.github/workflows/ci.yml` and runs on push and pull request to `main`.
2. The workflow sets up Java 25 and runs the Maven build and tests.
3. The workflow logs in to GHCR with `GITHUB_TOKEN`, has `packages: write` permission, and has no hard-coded credentials.
4. The workflow builds and publishes the Docker image to GHCR as `ghcr.io/<lowercase-owner>/course-service:latest`, using a lowercase owner value (for example, derived from `github.repository_owner`) with no placeholder.
5. A Dockerfile and the service-layer test file are present.
