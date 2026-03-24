# EPR SurfCo v2

A modernized migration of the EPR SurfCo application from a traditional **Spring Boot + Thymeleaf** server-side rendering architecture to a contemporary **React + Spring Boot** full-stack setup.

## Overview

This project represents a complete frontend refactor, transitioning from template-based rendering to a dynamic, component-driven React application while maintaining the robust Spring Boot backend.

## Tech Stack

### Frontend
- **React** - UI library for building interactive components
- **Node.js & npm** - JavaScript runtime and package manager

### Backend
- **Spring Boot** - Java framework for REST APIs and business logic
- **Maven** - Dependency management

## Key Changes

| Aspect | Before | After |
|--------|--------|-------|
| Frontend | Thymeleaf Templates | React Components |
| Rendering | Server-side | Client-side |
| API Model | Server pages | REST endpoints |

## Getting Started

### Prerequisites
- Node.js 16+
- Java 11+
- Maven 3.6+

### Installation

```bash
# Backend
mvn clean install
mvn spring-boot:run

# Frontend
cd frontend
npm install
npm start
```

## Project Structure

```
├── backend/                 # Spring Boot backend
├── frontend/                # React application
└── README.md
```

## Development Notes

The Spring Boot backend now serves as a REST API, with all UI logic moved to React components.
