# Distributed Data Processing Platform

A Java-based distributed platform for concurrent job execution, designed to demonstrate enterprise-grade application development practices including concurrency, API design, testing, and CI/CD.

---

## Overview

This project implements a lightweight data processing platform that accepts jobs via APIs, executes them concurrently using worker pools, and exposes job lifecycle state for monitoring and control.  
It is designed with a platform-first mindset, focusing on correctness, extensibility, and production readiness.

---

## Key Features

- Concurrent job execution using Java Executor Services and worker pools
- REST-based control plane for job submission, status tracking, and cancellation
- Clean separation of concerns across API, service, and execution layers
- Unit testing with JUnit and Mockito using mocks and stubs
- Dockerized application for reproducible builds and deployments
- Automated CI pipeline using GitHub Actions

---

## Architecture

- **API Layer**: Exposes REST endpoints for job lifecycle management
- **Service Layer**: Handles job orchestration, state management, and validation
- **Execution Layer**: Executes jobs asynchronously using a bounded thread pool
- **State Management**: Tracks job metadata and execution status in memory (extensible to persistent stores)

The design follows object-oriented principles and emphasizes clear ownership of responsibilities across components.

---

## Tech Stack

- **Language**: Java 17
- **APIs**: REST (extensible to gRPC)
- **Concurrency**: ExecutorService, worker pools
- **Testing**: JUnit 5, Mockito
- **Build Tool**: Maven
- **CI/CD**: GitHub Actions
- **Containerization**: Docker

---

## Running Locally

### Prerequisites
- Java 17
- Maven
- Docker (optional)

### Build and Run
```bash
mvn clean spring-boot:run
