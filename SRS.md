# Software Requirements Specification

## Poslic - Mobile Application

**Version:** 1.0
**Date:** January 13, 2026
**Author:** Selim Mesic

---

## Table of Contents

1. [Introduction](#1-introduction)
   - 1.1 [Purpose](#11-purpose)
   - 1.2 [Document Conventions](#12-document-conventions)
   - 1.3 [Intended Audience and Reading Suggestions](#13-intended-audience-and-reading-suggestions)
   - 1.4 [Product Scope](#14-product-scope)
   - 1.5 [Definitions, Acronyms, and Abbreviations](#15-definitions-acronyms-and-abbreviations)

2. [Overall Description](#2-overall-description)
   - 2.1 [Product Perspective](#21-product-perspective)
   - 2.2 [Product Functions](#22-product-functions)
   - 2.3 [User Classes and Characteristics](#23-user-classes-and-characteristics)
   - 2.4 [Operating Environment](#24-operating-environment)
   - 2.5 [Design and Implementation Constraints](#25-design-and-implementation-constraints)
   - 2.6 [Assumptions and Dependencies](#26-assumptions-and-dependencies)

3. [Project Requirements](#3-project-requirements)
   - 3.1 [Functional Requirements](#31-functional-requirements)
      - 3.1.1 [Authentication Requirements](#311-authentication-requirements)
      - 3.1.2 [Job Discovery Requirements](#312-job-discovery-requirements)
      - 3.1.3 [Job Management Requirements](#313-job-management-requirements)
      - 3.1.4 [Application Management Requirements](#314-application-management-requirements)
      - 3.1.5 [Messaging Requirements](#315-messaging-requirements)
      - 3.1.6 [Profile Management Requirements](#316-profile-management-requirements)
      - 3.1.7 [Review and Rating Requirements](#317-review-and-rating-requirements)
      - 3.1.8 [Notification Requirements](#318-notification-requirements)
   - 3.2 [Non-Functional Requirements](#32-non-functional-requirements)
      - 3.2.1 [Performance Requirements](#321-performance-requirements)
      - 3.2.2 [Security Requirements](#322-security-requirements)
      - 3.2.3 [Reliability and Availability Requirements](#323-reliability-and-availability-requirements)
      - 3.2.4 [Usability Requirements](#324-usability-requirements)
      - 3.2.5 [Scalability Requirements](#325-scalability-requirements)
      - 3.2.6 [Maintainability Requirements](#326-maintainability-requirements)
      - 3.2.7 [Portability and Compatibility Requirements](#327-portability-and-compatibility-requirements)
      - 3.2.8 [Data Requirements](#328-data-requirements)
      - 3.2.9 [Localization Requirements](#329-localization-requirements)

4. [Appendices](#4-appendices)
   - 4.1 [Database Schema](#41-database-schema)
      - 4.1.1 [Entity-Relationship Overview](#411-entity-relationship-overview)
      - 4.1.2 [Database Creation Script (MySQL)](#412-database-creation-script-mysql)
      - 4.1.3 [Table Descriptions](#413-table-descriptions)
   - 4.3 [Design Patterns](#43-design-patterns)
      - 4.3.1 [Builder Pattern](#431-builder-pattern)
      - 4.3.2 [Singleton Pattern](#432-singleton-pattern)
   - 4.4 [Unit Test Cases](#44-unit-test-cases)
      - 4.4.1 [Authentication Test Cases](#441-authentication-test-cases)
      - 4.4.2 [Job Management Test Cases](#442-job-management-test-cases)
      - 4.4.3 [Application Management Test Cases](#443-application-management-test-cases)
      - 4.4.4 [Messaging Test Cases](#444-messaging-test-cases)
      - 4.4.5 [Review and Rating Test Cases](#445-review-and-rating-test-cases)
      - 4.4.6 [User Profile Test Cases](#446-user-profile-test-cases)
      - 4.4.7 [Job Discovery Test Cases](#447-job-discovery-test-cases)

---

## 1. Introduction

### 1.1 Purpose

The purpose of this Software Requirements Specification (SRS) document is to provide a comprehensive description of the functional and non-functional requirements for the Poslic mobile application. This document serves as the primary reference for the technical specifications, system behavior, and constraints of the application throughout its development lifecycle.

Poslic is a gig economy task marketplace platform designed to connect service providers (taskers) with clients seeking various services within Bosnia and Herzegovina. The application facilitates job posting, discovery, application, real-time communication, and transaction management between both parties.

This SRS document aims to:

- Define the product's intended functionality and behavior
- Establish a common understanding between stakeholders and developers
- Serve as a basis for system validation and verification
- Provide traceability from requirements to implementation

### 1.2 Document Conventions

This document follows the IEEE 830-1998 standard for Software Requirements Specifications. The following conventions are used throughout:

| Convention | Description |
|------------|-------------|
| **Bold** | Key terms, important concepts, or emphasis |
| *Italic* | Document references, technical terms on first use |
| `Monospace` | Code references, file names, technical identifiers |
| SHALL | Indicates a mandatory requirement |
| SHOULD | Indicates a recommended requirement |
| MAY | Indicates an optional requirement |

Priority levels for requirements are defined as:

- **High**: Essential for system operation; must be implemented
- **Medium**: Important for user experience; should be implemented
- **Low**: Desirable enhancement; may be implemented if resources permit

### 1.3 Intended Audience and Reading Suggestions

This document is intended for the following audiences:

| Audience | Relevant Sections | Purpose |
|----------|-------------------|---------|
| Academic Evaluators | All sections | Assessment of project scope and technical completeness |
| Development Team | Sections 2-4 | Implementation guidance and technical specifications |
| Project Supervisors | Sections 1-2 | Understanding project scope and overall requirements |
| Quality Assurance | Sections 3-4 | Test case development and validation criteria |

**Reading Suggestions:**

- For a high-level understanding, begin with Section 1 (Introduction) and Section 2 (Overall Description)
- For technical implementation details, focus on Section 3 (Specific Requirements)
- For system constraints and quality attributes, refer to Section 4 (Non-Functional Requirements)

### 1.4 Product Scope

Poslic is a native Android mobile application that operates as a two-sided marketplace platform connecting:

1. **Service Seekers (Clients)**: Users who need tasks completed and are willing to pay for services
2. **Service Providers (Taskers)**: Users who offer their skills and time to complete tasks for compensation

**Core Capabilities:**

- **User Management**: Registration, authentication, profile management, and identity verification
- **Job Lifecycle Management**: Job creation, discovery, application, and completion tracking
- **Communication System**: Real-time messaging between clients and taskers with price negotiation capabilities
- **Review System**: Bilateral rating and review system for quality assurance and trust building
- **Location Services**: Geographic job filtering and location-based service discovery

**Geographic Scope:** The application is designed specifically for the Bosnia and Herzegovina market, with localization and features tailored to the regional context.

**Platform:** Android (minimum SDK 29 / Android 10+)

**Out of Scope:**

- iOS mobile application
- Web-based platform
- Payment processing integration
- Background verification services
- Insurance or liability coverage

### 1.5 Definitions, Acronyms, and Abbreviations

#### 1.5.1 General Terms

| Term | Definition |
|------|------------|
| API | Application Programming Interface - a set of protocols for building and integrating software |
| Backend | Server-side components that process data and business logic |
| CRUD | Create, Read, Update, Delete - basic data operations |
| Frontend | Client-side application that users interact with directly |
| Gig Economy | A labor market characterized by short-term, flexible, freelance jobs |
| IDE | Integrated Development Environment |
| JSON | JavaScript Object Notation - lightweight data interchange format |
| REST | Representational State Transfer - architectural style for web services |
| SDK | Software Development Kit |
| SRS | Software Requirements Specification |
| UI | User Interface - visual elements users interact with |
| UX | User Experience - overall experience of using the application |
| UUID | Universally Unique Identifier - 128-bit identifier for resources |
| WebSocket | Communication protocol enabling real-time bidirectional data transfer |

#### 1.5.2 Android & Kotlin Terms

| Term | Definition |
|------|------------|
| AAB | Android App Bundle - publishing format for Android apps |
| Activity | Android component representing a single screen with user interface |
| Android SDK | Software development kit for building Android applications |
| APK | Android Package - file format for distributing Android apps |
| Composable | A function annotated with @Composable that describes UI in Jetpack Compose |
| Coroutines | Kotlin feature for asynchronous programming and concurrency |
| Data Class | Kotlin class primarily used to hold data with auto-generated methods |
| DI | Dependency Injection - design pattern for managing object dependencies |
| Flow | Kotlin type for handling asynchronous data streams |
| Gradle | Build automation tool used for Android projects |
| Jetpack | Suite of Android libraries for best practices and reducing boilerplate |
| Jetpack Compose | Modern declarative UI toolkit for building native Android interfaces |
| Koin | Lightweight dependency injection framework for Kotlin |
| Kotlin | Primary programming language for Android development |
| KTS | Kotlin Script - Kotlin-based Gradle build configuration |
| LazyColumn | Composable for displaying vertically scrolling lists efficiently |
| LiveData | Observable data holder class that is lifecycle-aware |
| Material Design | Google's design system for creating digital experiences |
| Material 3 | Latest version of Material Design (Material You) |
| Min SDK | Minimum Android API level required to run the application |
| Navigation Component | Jetpack library for managing navigation between screens |
| ProGuard | Tool for code shrinking, optimization, and obfuscation |
| R8 | Code shrinker and optimizer replacing ProGuard |
| Recomposition | Process of calling composable functions again when state changes |
| Scaffold | Material Design layout structure in Jetpack Compose |
| Sealed Class | Kotlin class that restricts inheritance to defined subclasses |
| SharedPreferences | Android API for storing key-value pairs persistently |
| State | In Compose, data that can change over time and trigger UI updates |
| StateFlow | Hot Flow that emits the current and subsequent state updates |
| Target SDK | Android API level the app is designed and tested against |
| ViewModel | Architecture component for storing and managing UI-related data |

#### 1.5.3 Supabase & Backend Terms

| Term | Definition |
|------|------------|
| Auth | Supabase authentication service for user management |
| Bucket | Storage container in Supabase Storage for organizing files |
| Column | Vertical field in a database table |
| Foreign Key (FK) | Database constraint linking records between tables |
| JWT | JSON Web Token - compact token format for authentication |
| OTP | One-Time Password - temporary code for verification |
| Postgrest | RESTful API layer for PostgreSQL databases |
| PostgreSQL | Open-source relational database management system |
| Primary Key (PK) | Unique identifier for each record in a database table |
| Query | Request to retrieve or manipulate data from a database |
| Realtime | Supabase service for real-time database subscriptions via WebSocket |
| RLS | Row-Level Security - PostgreSQL feature for row-based access control |
| Row | Horizontal record in a database table |
| Schema | Structure that defines the organization of a database |
| Storage | Supabase service for file storage and management |
| Supabase | Open-source Firebase alternative providing backend services |
| Subscription | Real-time listener for database changes |
| Table | Collection of related data organized in rows and columns |
| Trigger | Database procedure executed automatically on data events |

#### 1.5.4 Architecture & Design Pattern Terms

| Term | Definition |
|------|------------|
| Clean Architecture | Software design philosophy separating code into layers |
| Data Layer | Architecture layer responsible for data access and storage |
| Domain Layer | Architecture layer containing business logic and use cases |
| DTO | Data Transfer Object - object for transferring data between layers |
| Entity | Core business object in the domain layer |
| Mapper | Component that converts data between different representations |
| MVI | Model-View-Intent - unidirectional data flow architecture |
| MVVM | Model-View-ViewModel - architecture separating UI from business logic |
| Presentation Layer | Architecture layer handling UI and user interactions |
| Repository | Pattern abstracting data sources from business logic |
| Single Source of Truth | Design principle where data has one authoritative source |
| State Management | Approach for handling and updating application state |
| Use Case | Application-specific business rule encapsulating single action |

#### 1.5.5 Network & Communication Terms

| Term | Definition |
|------|------------|
| Bandwidth | Maximum data transfer rate of a network connection |
| Cache | Temporary storage for frequently accessed data |
| Endpoint | URL where an API receives requests |
| FCM | Firebase Cloud Messaging - Google's push notification service |
| HTTPS | Hypertext Transfer Protocol Secure - encrypted HTTP |
| Latency | Time delay between request and response |
| Offline Mode | Application functionality without internet connectivity |
| Pagination | Technique for dividing large datasets into pages |
| Payload | Data transmitted in a network request or response |
| Push Notification | Message sent from server to user's device |
| Request | Message sent from client to server |
| Response | Message sent from server to client |
| SSL/TLS | Protocols for secure network communication |
| Timeout | Maximum time allowed for an operation to complete |
| WSS | WebSocket Secure - encrypted WebSocket protocol |

#### 1.5.6 Business Domain Terms

| Term | Definition |
|------|------------|
| Applicant | User who has applied to a job posting |
| Application | Record of a user's request to work on a specific job |
| Application Status | Current state of an application (Pending, Accepted, Rejected, Withdrawn) |
| Client | User who posts jobs and seeks services from taskers |
| Counter-Offer | Alternative price proposed by applicant when applying to a job |
| Conversation | Message thread between two users regarding a specific job |
| Job | A task or service posted by a client seeking workers |
| Job Category | Classification grouping similar types of work |
| Job Listing | A published job available for applications |
| Job Status | Current state of a job (Open, Assigned, In Progress, Completed) |
| Job Subcategory | Secondary classification within a job category |
| KM / BAM | Convertible Mark - official currency of Bosnia and Herzegovina |
| Offer | Price proposal sent within a conversation |
| Rating | Numerical score (1-5) evaluating user performance |
| Review | Written feedback with rating after job completion |
| Tasker | User who provides services and applies for jobs |
| Two-Sided Marketplace | Platform connecting service providers with service seekers |

#### 1.5.7 Bosnia and Herzegovina (BiH) Geographic Terms

| Term | Definition |
|------|------------|
| BiH | Bosnia and Herzegovina - country in Southeast Europe |
| Brčko District | Self-governing administrative unit of BiH |
| Canton | Administrative division within the Federation of BiH (10 total) |
| Entity | Primary political subdivision of BiH (Federation, RS, Brčko) |
| Federation (FBiH) | Federation of Bosnia and Herzegovina - one of two main entities |
| Municipality | Local administrative unit within cantons or regions |
| Region | Administrative subdivision within Republika Srpska (6 total) |
| Republika Srpska (RS) | Republika Srpska - one of two main entities of BiH |

#### 1.5.8 Testing & Quality Assurance Terms

| Term | Definition |
|------|------------|
| Acceptance Testing | Testing to determine if requirements are met |
| Black Box Testing | Testing without knowledge of internal implementation |
| Edge Case | Unusual or extreme input that tests boundary conditions |
| Integration Testing | Testing interactions between components |
| Regression Testing | Testing to ensure new changes don't break existing functionality |
| Test Case | Set of conditions to validate specific functionality |
| UAT | User Acceptance Testing - testing by end users |
| Unit Testing | Testing individual components in isolation |
| White Box Testing | Testing with knowledge of internal implementation |

#### 1.5.9 Project & Documentation Terms

| Term | Definition |
|------|------------|
| Functional Requirement | Specification of what the system should do |
| IEEE 830 | Standard for Software Requirements Specifications |
| Non-Functional Requirement | Specification of how the system should perform |
| Requirement | Documented need that the system must satisfy |
| Scope | Boundaries defining what is included in the project |
| Stakeholder | Person or group with interest in the project outcome |
| Traceability | Ability to track requirements through development lifecycle |
| Use Case | Description of user interaction to achieve a goal |
| User Story | Informal description of a feature from user perspective |

---

*End of Chapter 1 - Introduction*

---

## 2. Overall Description

This chapter provides a detailed overview of the Poslic application, including its context within the broader ecosystem, core functionality, target users, technical environment, and constraints.

### 2.1 Product Perspective

This section provides a comprehensive view of the Poslic application within its operational context, including its position in the market, system architecture, dependencies, and interfaces.

#### 2.1.1 Product Position Statement

| Attribute | Description |
|-----------|-------------|
| **Product Name** | Poslic |
| **Product Type** | Native Android Mobile Application |
| **Market Category** | Gig Economy / Task Marketplace |
| **Target Market** | Bosnia and Herzegovina |
| **Primary Value Proposition** | Connecting local service providers with clients through a mobile-first, swipe-based job discovery platform |

**For** residents of Bosnia and Herzegovina who need services completed or want to offer their skills,
**Poslic is** a mobile task marketplace application
**That** enables easy job posting, discovery, and fulfillment through an intuitive swipe-based interface.
**Unlike** traditional classified ads or informal word-of-mouth referrals,
**Our product** provides a structured platform with ratings, reviews, real-time messaging, and location-based filtering tailored specifically for the BiH market.

#### 2.1.2 System Context

Poslic is a standalone Android mobile application that operates within the gig economy ecosystem of Bosnia and Herzegovina. The system does not replace any existing system but rather introduces a new digital marketplace where none previously existed in this specific format for the local market.

**Context Diagram:**

```
┌──────────────────────────────────────────────────────────────────────────────┐
│                              EXTERNAL ACTORS                                  │
├──────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  ┌────────────────┐   ┌────────────────┐   ┌─────────────────────────────┐  │
│  │    CLIENTS     │   │    TASKERS     │   │      SYSTEM ADMINS          │  │
│  │  (Job Posters) │   │(Service Providers)│ │   (Backend Management)      │  │
│  └───────┬────────┘   └───────┬────────┘   └──────────────┬──────────────┘  │
│          │                    │                           │                  │
│          │    ┌───────────────┴───────────────┐           │                  │
│          │    │                               │           │                  │
│          ▼    ▼                               │           ▼                  │
│  ┌─────────────────────────────────────────────────────────────────────────┐│
│  │                        POSLIC MOBILE APPLICATION                         ││
│  │                                                                          ││
│  │  ┌──────────────────────────────────────────────────────────────────┐   ││
│  │  │                     PRESENTATION LAYER                            │   ││
│  │  │  ┌─────────┐ ┌─────────┐ ┌─────────┐ ┌─────────┐ ┌─────────────┐ │   ││
│  │  │  │  Splash │ │  Auth   │ │  Home   │ │ My Jobs │ │   Profile   │ │   ││
│  │  │  │ Screen  │ │ Screens │ │ Screen  │ │ Screen  │ │   Screens   │ │   ││
│  │  │  └─────────┘ └─────────┘ └─────────┘ └─────────┘ └─────────────┘ │   ││
│  │  │  ┌─────────┐ ┌─────────┐ ┌─────────┐ ┌─────────────────────────┐ │   ││
│  │  │  │ Create  │ │  Job    │ │  Edit   │ │       Messaging         │ │   ││
│  │  │  │   Job   │ │ Details │ │   Job   │ │        Screens          │ │   ││
│  │  │  └─────────┘ └─────────┘ └─────────┘ └─────────────────────────┘ │   ││
│  │  └──────────────────────────────────────────────────────────────────┘   ││
│  │                                    │                                     ││
│  │                                    ▼                                     ││
│  │  ┌──────────────────────────────────────────────────────────────────┐   ││
│  │  │                       DOMAIN LAYER                                │   ││
│  │  │  ┌────────────┐ ┌────────────┐ ┌────────────┐ ┌────────────────┐ │   ││
│  │  │  │    Auth    │ │    Jobs    │ │  Messaging │ │    Profile     │ │   ││
│  │  │  │  Use Cases │ │  Use Cases │ │  Use Cases │ │   Use Cases    │ │   ││
│  │  │  └────────────┘ └────────────┘ └────────────┘ └────────────────┘ │   ││
│  │  └──────────────────────────────────────────────────────────────────┘   ││
│  │                                    │                                     ││
│  │                                    ▼                                     ││
│  │  ┌──────────────────────────────────────────────────────────────────┐   ││
│  │  │                        DATA LAYER                                 │   ││
│  │  │  ┌────────────┐ ┌────────────┐ ┌────────────┐ ┌────────────────┐ │   ││
│  │  │  │    Auth    │ │    Jobs    │ │  Messaging │ │    Profile     │ │   ││
│  │  │  │ Repository │ │ Repository │ │ Repository │ │   Repository   │ │   ││
│  │  │  └────────────┘ └────────────┘ └────────────┘ └────────────────┘ │   ││
│  │  └──────────────────────────────────────────────────────────────────┘   ││
│  │                                    │                                     ││
│  └────────────────────────────────────┼─────────────────────────────────────┘│
│                                       │                                      │
└───────────────────────────────────────┼──────────────────────────────────────┘
                                        │
                                        ▼
┌──────────────────────────────────────────────────────────────────────────────┐
│                           EXTERNAL SERVICES                                   │
├──────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  ┌─────────────────────────────────────────────────────────────────────────┐│
│  │                         SUPABASE PLATFORM                                ││
│  │  ┌─────────────┐ ┌─────────────┐ ┌─────────────┐ ┌─────────────────┐    ││
│  │  │  Supabase   │ │  Supabase   │ │  Supabase   │ │    Supabase     │    ││
│  │  │    Auth     │ │  Postgrest  │ │   Storage   │ │    Realtime     │    ││
│  │  │             │ │ (PostgreSQL)│ │   (Files)   │ │   (WebSocket)   │    ││
│  │  └─────────────┘ └─────────────┘ └─────────────┘ └─────────────────┘    ││
│  └─────────────────────────────────────────────────────────────────────────┘│
│                                                                              │
│  ┌─────────────────────────────┐   ┌─────────────────────────────────────┐  │
│  │   FIREBASE CLOUD MESSAGING  │   │         PHOTON GEOCODING API        │  │
│  │     (Push Notifications)    │   │        (Address Autocomplete)       │  │
│  └─────────────────────────────┘   └─────────────────────────────────────┘  │
│                                                                              │
└──────────────────────────────────────────────────────────────────────────────┘
```

#### 2.1.3 System Architecture Overview

The Poslic application follows **Clean Architecture** principles with clear separation of concerns across three primary layers:

**Architecture Layers:**

| Layer | Responsibility | Components |
|-------|----------------|------------|
| **Presentation** | UI rendering, user interaction, state management | Screens (Composables), ViewModels, UI State, UI Effects |
| **Domain** | Business logic, use cases, domain models | Use Cases, Domain Entities, Business Rules |
| **Data** | Data access, external service communication | Repositories, DTOs, Data Sources, API Clients |

**Module Structure:**

```
app/
├── core/                          # Shared infrastructure
│   ├── di/                        # Dependency injection modules
│   ├── network/                   # Network configuration
│   ├── ui/                        # Shared UI components, theme
│   └── util/                      # Utility classes
│
└── features/                      # Feature modules
    ├── auth/                      # Authentication feature
    │   ├── data/                  # Repositories, DTOs
    │   ├── domain/                # Use cases, models
    │   └── presentation/          # Screens, ViewModels
    │
    ├── home/                      # Job discovery feature
    ├── create_job/                # Job creation feature
    ├── job_details/               # Job details feature
    ├── edit_job/                  # Job editing feature
    ├── my_jobs/                   # Job/application management
    ├── messaging/                 # Real-time messaging
    ├── profile/                   # User profile management
    └── splash/                    # App initialization
```

**State Management Pattern (MVARX):**

The application uses a custom state management pattern based on MVI (Model-View-Intent):

```
┌─────────────────────────────────────────────────────────────┐
│                         USER                                 │
│                          │                                   │
│                          ▼                                   │
│  ┌─────────────────────────────────────────────────────────┐│
│  │                    UI (Composable)                       ││
│  │                          │                               ││
│  │            ┌─────────────┼─────────────┐                 ││
│  │            │             │             │                 ││
│  │            ▼             │             ▼                 ││
│  │     ┌──────────┐         │      ┌───────────┐            ││
│  │     │  Intent  │         │      │   State   │            ││
│  │     │ (Action) │         │      │ (UI Data) │            ││
│  │     └────┬─────┘         │      └─────▲─────┘            ││
│  │          │               │            │                  ││
│  └──────────┼───────────────┼────────────┼──────────────────┘│
│             │               │            │                   │
│             ▼               │            │                   │
│  ┌──────────────────────────┴────────────┴──────────────────┐│
│  │                      ViewModel                            ││
│  │  ┌─────────────┐  ┌─────────────┐  ┌─────────────────┐   ││
│  │  │   Process   │  │   Update    │  │      Emit       │   ││
│  │  │   Intent    │─▶│   State     │─▶│     Effect      │   ││
│  │  └─────────────┘  └─────────────┘  └────────┬────────┘   ││
│  └─────────────────────────────────────────────┼────────────┘│
│                                                │             │
│                                                ▼             │
│  ┌──────────────────────────────────────────────────────────┐│
│  │                      Effect                               ││
│  │         (Navigation, Toast, Dialog, etc.)                 ││
│  └──────────────────────────────────────────────────────────┘│
└─────────────────────────────────────────────────────────────┘
```

#### 2.1.4 External System Dependencies

The Poslic application depends on the following external systems and services:

**Primary Backend: Supabase Platform**

| Service | Description | Data Exchanged | Criticality |
|---------|-------------|----------------|-------------|
| **Supabase Auth** | User authentication and session management | User credentials, JWT tokens, session data | Critical |
| **Supabase Postgrest** | RESTful API for PostgreSQL database operations | All application data (users, jobs, applications, messages, reviews) | Critical |
| **Supabase Realtime** | WebSocket-based real-time subscriptions | Live message updates, conversation changes | High |
| **Supabase Storage** | Object storage for files and media | Profile photos, image assets | Medium |

**Supabase Database Schema:**

| Table | Purpose | Key Fields |
|-------|---------|------------|
| `users` | User profiles and settings | id, email, first_name, last_name, phone, bio, photo_url, client_rating, tasker_rating, favorite_categories |
| `jobs` | Job listings | id, client_id, title, description, category, subcategory, price, location_*, timing, status, assigned_to |
| `applications` | Job applications | id, job_id, applicant_id, status, proposed_price, applied_at |
| `conversations` | Message threads | id, job_id, participant_ids, last_message, unread_count |
| `messages` | Individual messages | id, conversation_id, sender_id, type, content, offer_amount, offer_status |
| `reviews` | User reviews and ratings | id, reviewee_id, reviewer_id, job_id, rating, comment, role |
| `user_swipes` | Job swipe history | id, user_id, job_id, direction, proposed_price |

**Secondary Services:**

| Service | Provider | Purpose | Criticality |
|---------|----------|---------|-------------|
| **Firebase Cloud Messaging** | Google | Push notification delivery | Medium |
| **Photon API** | Komoot | Address search and geocoding | Low |
| **Google Play Services** | Google | FCM dependency, app distribution | Medium |

**Dependency Relationship Diagram:**

```
┌─────────────────────────────────────────────────────────────────────────┐
│                        POSLIC APPLICATION                                │
└────────────────────────────────┬────────────────────────────────────────┘
                                 │
         ┌───────────────────────┼───────────────────────┐
         │                       │                       │
         ▼                       ▼                       ▼
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│    SUPABASE     │    │     FIREBASE    │    │   PHOTON API    │
│   (Critical)    │    │    (Medium)     │    │     (Low)       │
├─────────────────┤    ├─────────────────┤    ├─────────────────┤
│ • Auth          │    │ • FCM           │    │ • Geocoding     │
│ • Postgrest     │    │                 │    │ • Address       │
│ • Realtime      │    │                 │    │   Search        │
│ • Storage       │    │                 │    │                 │
└─────────────────┘    └─────────────────┘    └─────────────────┘
         │                       │                       │
         │                       │                       │
         ▼                       ▼                       ▼
┌─────────────────────────────────────────────────────────────────────────┐
│                              INTERNET                                    │
└─────────────────────────────────────────────────────────────────────────┘
```

**Fallback Behavior:**

| Dependency | Fallback Behavior |
|------------|-------------------|
| Supabase Auth | App cannot function; show error screen |
| Supabase Postgrest | App cannot function; show error screen |
| Supabase Realtime | Messaging works with manual refresh; no live updates |
| Supabase Storage | Profile photos show placeholder; upload disabled |
| Firebase FCM | No push notifications; app functions normally otherwise |
| Photon API | Address search unavailable; manual location entry required |

#### 2.1.5 User Interfaces

The Poslic application provides a comprehensive set of user interfaces organized by feature:

**Screen Inventory:**

| Screen | Feature | Purpose | Key Components |
|--------|---------|---------|----------------|
| Splash Screen | splash | App initialization, auth check | Logo, loading indicator |
| Login Screen | auth | User authentication | Email input, password input, login button, forgot password link |
| Register Screen | auth | New user registration | Form fields (name, email, phone, password), register button |
| Email Verification Screen | auth | Email confirmation | OTP input, resend button, verify button |
| Forgot Password Screen | auth | Password recovery | Email input, send reset link button |
| Change Password Screen | auth | Password update | Current password, new password, confirm button |
| Home Screen | home | Job discovery | Swipeable card stack, filter button, filter bottom sheet |
| Create Job Screen | create_job | Job posting | Form fields, category picker, location picker, date picker |
| Job Details Screen | job_details | View job information | Job info, applicant list (owner), apply button (non-owner) |
| Edit Job Screen | edit_job | Modify job listing | Pre-filled form, save button, delete button |
| My Jobs Screen | my_jobs | Job/application management | Tab bar (Applications/Listings), job cards, filters |
| Profile Screen | profile | View own profile | Profile info, ratings, review tabs, edit button |
| Edit Profile Screen | profile | Update profile | Form fields, photo picker, address search |
| User Profile Screen | profile | View other users | Public profile info, reviews |
| My Interests Screen | profile | Category preferences | Category/subcategory multi-select |

**Navigation Structure:**

```
┌─────────────────────────────────────────────────────────────────┐
│                        APP ENTRY                                 │
│                           │                                      │
│                           ▼                                      │
│                    ┌─────────────┐                               │
│                    │   Splash    │                               │
│                    │   Screen    │                               │
│                    └──────┬──────┘                               │
│                           │                                      │
│            ┌──────────────┴──────────────┐                       │
│            │                             │                       │
│            ▼                             ▼                       │
│  ┌─────────────────┐           ┌─────────────────────────────┐  │
│  │  Not Logged In  │           │         Logged In           │  │
│  │                 │           │                             │  │
│  │  ┌───────────┐  │           │  ┌───────────────────────┐  │  │
│  │  │   Login   │  │           │  │    Bottom Navigation  │  │  │
│  │  │   Screen  │  │           │  │                       │  │  │
│  │  └─────┬─────┘  │           │  │  ┌─────┐ ┌─────┐      │  │  │
│  │        │        │           │  │  │Home │ │MyJob│      │  │  │
│  │  ┌─────┼─────┐  │           │  │  └──┬──┘ └──┬──┘      │  │  │
│  │  │     │     │  │           │  │     │       │         │  │  │
│  │  ▼     ▼     ▼  │           │  │  ┌──┴──┐ ┌──┴──┐      │  │  │
│  │ Reg  Forgot  │  │           │  │  │Creat│ │Prof │      │  │  │
│  │ ister Pass   │  │           │  │  │eJob │ │ile  │      │  │  │
│  │       │      │  │           │  │  └─────┘ └─────┘      │  │  │
│  │       ▼      │  │           │  └───────────────────────┘  │  │
│  │    Email     │  │           │                             │  │
│  │   Verify     │  │           │  Additional Screens:        │  │
│  └──────────────┘  │           │  • Job Details              │  │
│                    │           │  • Edit Job                 │  │
│                    │           │  • Edit Profile             │  │
│                    │           │  • User Profile             │  │
│                    │           │  • Change Password          │  │
│                    │           │  • My Interests             │  │
│                    │           └─────────────────────────────┘  │
└─────────────────────────────────────────────────────────────────┘
```

**UI Design System:**

| Component | Implementation |
|-----------|----------------|
| Design System | Material Design 3 (Material You) |
| Color Scheme | Dynamic theming with primary, secondary, tertiary colors |
| Typography | Material 3 typography scale |
| Components | Material 3 Compose components (Button, Card, TextField, etc.) |
| Icons | Material Icons |
| Spacing | 8dp grid system |
| Elevation | Material 3 elevation levels |

#### 2.1.6 Hardware Interfaces

| Interface | Usage | Required | Permissions |
|-----------|-------|----------|-------------|
| **Network Adapter** | All internet communication with backend services | Yes | `INTERNET`, `ACCESS_NETWORK_STATE` |
| **Camera** | Capture profile photos | No | `CAMERA` (runtime) |
| **Internal Storage** | Application data, cache, downloaded images | Yes | Scoped storage (no permission needed) |
| **GPS/Location** | Optional device location features | No | `ACCESS_FINE_LOCATION` (runtime) |
| **Notification Service** | Display push notifications | No | `POST_NOTIFICATIONS` (Android 13+) |

#### 2.1.7 Software Interfaces

**Android System Interfaces:**

| Interface | Purpose | API Level |
|-----------|---------|-----------|
| Android SDK | Core Android functionality | 29+ (Android 10+) |
| Jetpack Compose | Declarative UI framework | Compose BOM |
| Navigation Component | Screen navigation | Compose Navigation |
| ViewModel | Lifecycle-aware state management | Lifecycle 2.x |
| Coroutines | Asynchronous programming | Kotlin Coroutines |
| Koin | Dependency injection | Koin 3.x |

**Third-Party Library Interfaces:**

| Library | Purpose | Interface Type |
|---------|---------|----------------|
| Supabase Kotlin SDK | Backend communication | REST/WebSocket |
| Ktor Client | HTTP networking | HTTP/HTTPS |
| Kotlinx Serialization | JSON parsing | Data serialization |
| Coil | Image loading and caching | Image processing |
| OneSignal SDK | Push notification handling | FCM integration |

#### 2.1.8 Communication Interfaces

**Protocol Specifications:**

| Protocol | Port | Usage | Security |
|----------|------|-------|----------|
| HTTPS | 443 | Supabase REST API (Postgrest) | TLS 1.2+ |
| WSS | 443 | Supabase Realtime subscriptions | TLS 1.2+ |
| HTTPS | 443 | Firebase Cloud Messaging | TLS 1.2+ |
| HTTPS | 443 | Photon Geocoding API | TLS 1.2+ |

**Data Exchange Formats:**

| Format | Usage |
|--------|-------|
| JSON | All REST API requests and responses |
| JWT | Authentication tokens |
| Base64 | Image data encoding for uploads |
| ISO 8601 | Date and time representation |
| UUID | Entity identifiers |

**API Endpoints (Supabase Postgrest):**

| Endpoint | Method | Purpose |
|----------|--------|---------|
| `/auth/v1/signup` | POST | User registration |
| `/auth/v1/token` | POST | User login |
| `/auth/v1/logout` | POST | User logout |
| `/rest/v1/users` | GET/POST/PATCH | User CRUD operations |
| `/rest/v1/jobs` | GET/POST/PATCH/DELETE | Job CRUD operations |
| `/rest/v1/applications` | GET/POST/PATCH | Application operations |
| `/rest/v1/conversations` | GET/POST/PATCH | Conversation operations |
| `/rest/v1/messages` | GET/POST | Message operations |
| `/rest/v1/reviews` | GET/POST | Review operations |
| `/storage/v1/object/avatars/*` | GET/POST | Profile photo operations |

**Real-time Channels:**

| Channel | Events | Purpose |
|---------|--------|---------|
| `conversations:{user_id}` | INSERT, UPDATE | New/updated conversations |
| `messages:{conversation_id}` | INSERT | New messages in conversation |

#### 2.1.9 Key Product Functions Summary

The following table summarizes the key product functions organized by functional area:

| Functional Area | Key Functions | Priority |
|-----------------|---------------|----------|
| **Authentication** | Register, Login, Email Verification, Password Reset, Logout | Critical |
| **Job Discovery** | Swipe-based browsing, Category filtering, Location filtering, Counter-offers | Critical |
| **Job Management** | Create job, Edit job, Delete job, View applicants, Accept/reject applicants | Critical |
| **Application Management** | Apply to jobs, View applications, Track application status, Withdraw application | Critical |
| **Messaging** | Create conversation, Send messages, Send/accept offers, Real-time updates | High |
| **Profile Management** | View profile, Edit profile, Upload photo, Set favorite categories | High |
| **Reviews & Ratings** | Submit review, View reviews, Role-based ratings | Medium |
| **Notifications** | Push notifications, In-app notifications, Unread badges | Medium |

#### 2.1.10 Memory and Storage Constraints

| Resource | Constraint | Notes |
|----------|------------|-------|
| App Size (APK) | < 50 MB | Optimized for low storage devices |
| App Size (Installed) | < 100 MB | Including runtime data |
| RAM Usage | < 150 MB | Normal operation |
| Cache Size | < 50 MB | Image cache, API responses |
| Database | Remote (Supabase) | No local SQLite database |
| Offline Storage | Minimal | SharedPreferences for auth tokens only |

#### 2.1.11 Operations and Modes

**Application States:**

| State | Description | Available Features |
|-------|-------------|-------------------|
| **Unauthenticated** | User not logged in | Login, Register, Forgot Password |
| **Authenticated** | User logged in with verified email | All features |
| **Offline** | No network connectivity | View cached data only, queued actions |
| **Background** | App in background | Push notifications, message sync |
| **Foreground** | App actively used | Full functionality |

**Build Variants:**

| Variant | Purpose | Backend |
|---------|---------|---------|
| devDebug | Development and testing | Development Supabase instance |
| stagingDebug | Pre-production testing | Staging Supabase instance |
| prodRelease | Production release | Production Supabase instance |

### 2.2 Product Functions

The Poslic application provides the following major functional areas:

#### 2.2.1 Authentication & User Management

| Function | Description |
|----------|-------------|
| User Registration | Create new account with email, password, name, and phone number |
| Email Verification | Verify email address through OTP code |
| User Login | Authenticate with email and password |
| Password Recovery | Reset forgotten password via email link |
| Password Change | Update password for authenticated users |
| Session Management | Automatic session persistence and refresh |
| Logout | Terminate user session and clear credentials |

#### 2.2.2 Job Management

| Function | Description |
|----------|-------------|
| Job Creation | Post new job with title, description, category, price, location, and timing |
| Job Editing | Modify existing job listings (owner only) |
| Job Deletion | Remove job listings (owner only) |
| Job Discovery | Browse available jobs via swipe-based card interface |
| Job Filtering | Filter jobs by category, subcategory, and location |
| Job Details | View comprehensive information about a specific job |
| Job Status Tracking | Monitor job lifecycle (Open → Assigned → In Progress → Completed) |

**Job Categories (11 Primary Categories with 60+ Subcategories):**

| Category | Subcategories |
|----------|---------------|
| Cleaning | House Cleaning, Office Cleaning, Window Cleaning, Carpet Cleaning, Deep Cleaning, Other |
| Construction | Masonry, Carpentry, Electrical, Plumbing, Roofing, Other |
| Repairs | Appliance Repair, Furniture Repair, Electronics Repair, Plumbing Repair, Electrical Repair, Other |
| Moving | Local Moving, Long Distance, Packing Services, Furniture Assembly, Junk Removal, Other |
| Delivery | Package Delivery, Grocery Delivery, Food Delivery, Furniture Delivery, Other |
| Gardening | Lawn Mowing, Hedge Trimming, Tree Service, Garden Design, Snow Removal, Other |
| IT & Tech | Computer Repair, Network Setup, Software Help, Phone Repair, Smart Home, Other |
| Tutoring | Math, Languages, Science, Music, Test Prep, Other |
| Care | Child Care, Elder Care, Pet Care, House Sitting, Personal Assistance, Other |
| Events | Photography, Catering, DJ/Music, Event Planning, Decoration, Other |
| Other | Miscellaneous, Custom, Various, General |

**Job Timing Options:**

| Timing Type | Description |
|-------------|-------------|
| One Day | Single specific date for job completion |
| Period | Date range with start and end dates |
| Flexible | No specific date requirements |

#### 2.2.3 Application System

| Function | Description |
|----------|-------------|
| Job Application | Apply to available jobs via swipe or button |
| Counter-Offer | Propose alternative price when applying |
| Application Tracking | View status of submitted applications |
| Applicant Management | View and manage received applications (job owner) |
| Applicant Acceptance | Accept suitable applicant for job |
| Applicant Rejection | Decline unsuitable applicants |
| Application Withdrawal | Withdraw submitted application |

**Application Status Flow:**

```
┌──────────┐     ┌──────────┐     ┌───────────┐
│ PENDING  │────▶│ ACCEPTED │────▶│ COMPLETED │
└──────────┘     └──────────┘     └───────────┘
     │
     │           ┌──────────┐
     └──────────▶│ REJECTED │
                 └──────────┘
     │
     │           ┌───────────┐
     └──────────▶│ WITHDRAWN │
                 └───────────┘
```

#### 2.2.4 Messaging & Communication

| Function | Description |
|----------|-------------|
| Conversation Management | Create and access job-specific conversations |
| Text Messaging | Send and receive text messages |
| Offer Messaging | Send price offers within conversation |
| Offer Response | Accept or decline price offers |
| Real-time Updates | Live message synchronization via WebSocket |
| Unread Tracking | Track and display unread message counts |

**Message Types:**

| Type | Purpose |
|------|---------|
| TEXT | Standard conversational messages |
| OFFER | Price negotiation messages with accept/decline options |
| SYSTEM | Automated system notifications |

#### 2.2.5 Profile Management

| Function | Description |
|----------|-------------|
| Profile Viewing | View own profile with ratings and statistics |
| Profile Editing | Update personal information, bio, and location |
| Photo Management | Upload and update profile photo |
| Public Profile | View other users' public profiles |
| Review Viewing | View received reviews (separated by role) |
| Favorite Categories | Set preferred job categories for prioritized discovery |
| Favorite Subcategories | Set preferred subcategories |

**Profile Statistics:**

| Statistic | Description |
|-----------|-------------|
| Client Rating | Average rating received as job poster (0-5 stars) |
| Tasker Rating | Average rating received as service provider (0-5 stars) |
| Client Review Count | Number of reviews received as client |
| Tasker Review Count | Number of reviews received as tasker |
| Jobs Created | Total number of jobs posted |
| Completed Jobs | Total number of jobs successfully completed |

#### 2.2.6 Review & Rating System

| Function | Description |
|----------|-------------|
| Review Submission | Rate and review users after job completion |
| Rating System | 1-5 star rating scale |
| Role-Based Reviews | Separate reviews for CLIENT and TASKER roles |
| Review Display | View reviews with reviewer info, rating, and comments |

#### 2.2.7 Location Services

| Function | Description |
|----------|-------------|
| Location Selection | Hierarchical BiH location picker for jobs |
| Location Filtering | Multi-select location filtering on job discovery |
| Address Search | Autocomplete address search for profiles |

**Bosnia and Herzegovina Administrative Hierarchy:**

```
Bosnia and Herzegovina
├── Federation of Bosnia and Herzegovina (10 Cantons)
│   ├── Sarajevo Canton (9 municipalities)
│   ├── Tuzla Canton (13 municipalities)
│   ├── Zenica-Doboj Canton (12 municipalities)
│   ├── Herzegovina-Neretva Canton (9 municipalities)
│   ├── Central Bosnia Canton (12 municipalities)
│   ├── Una-Sana Canton (8 municipalities)
│   ├── Bosnian Podrinje Canton (3 municipalities)
│   ├── Posavina Canton (3 municipalities)
│   ├── West Herzegovina Canton (4 municipalities)
│   └── Canton 10 (6 municipalities)
├── Republika Srpska (6 Regions)
│   ├── Banja Luka Region (22 municipalities)
│   ├── Bijeljina Region (7 municipalities)
│   ├── Doboj Region (10 municipalities)
│   ├── East Sarajevo Region (6 municipalities)
│   ├── Prijedor Region (8 municipalities)
│   └── Trebinje Region (9 municipalities)
└── Brčko District (1 municipality)
```

#### 2.2.8 Notification System

| Function | Description |
|----------|-------------|
| Push Notifications | Remote notifications via Firebase Cloud Messaging |
| In-App Notifications | Toast messages for user actions and feedback |
| Unread Indicators | Badge counts for unread messages |

**Notification Triggers:**

| Event | Recipient | Message |
|-------|-----------|---------|
| New Application | Job Owner | "User applied for your job" |
| Application Accepted | Applicant | "Your application was accepted" |
| Application Rejected | Applicant | "Your application was declined" |
| New Message | Recipient | "New message received" |
| Counter-Offer | Tasker | "Client sent a price offer" |
| Offer Accepted | Client | "Tasker accepted your offer" |
| Job Completed | Both | "Job marked as completed" |

### 2.3 User Classes and Characteristics

#### 2.3.1 Primary User Classes

**User Class 1: Client (Service Seeker)**

| Attribute | Description |
|-----------|-------------|
| Definition | User who posts jobs and seeks services from taskers |
| Primary Goal | Find reliable service providers for tasks |
| Technical Proficiency | Basic smartphone usage |
| Frequency of Use | Occasional to regular |
| Key Actions | Post jobs, review applicants, accept workers, communicate, leave reviews |

**User Class 2: Tasker (Service Provider)**

| Attribute | Description |
|-----------|-------------|
| Definition | User who provides services and applies for jobs |
| Primary Goal | Find work opportunities and earn income |
| Technical Proficiency | Basic smartphone usage |
| Frequency of Use | Regular to frequent |
| Key Actions | Browse jobs, apply for work, negotiate prices, complete tasks, receive reviews |

#### 2.3.2 User Role Matrix

| Feature | Client | Tasker |
|---------|--------|--------|
| Post Jobs | ✓ | ✓ |
| Browse Jobs | ✓ | ✓ |
| Apply for Jobs | ✓ (not own) | ✓ (not own) |
| View Applications | ✓ (own jobs) | ✗ |
| Accept/Reject Applicants | ✓ (own jobs) | ✗ |
| Send Counter-Offer | ✓ | ✗ |
| Accept Offer | ✗ | ✓ |
| Mark Job Complete | ✓ | ✓ |
| Leave Review | ✓ | ✓ |
| Edit Profile | ✓ | ✓ |
| Set Favorite Categories | ✓ | ✓ |

#### 2.3.3 User Characteristics

| Characteristic | Description |
|----------------|-------------|
| Geographic Location | Residents of Bosnia and Herzegovina |
| Language | Bosnian/Croatian/Serbian (Latin script) |
| Age Range | 18-65 years (primary), 65+ (secondary) |
| Device Ownership | Android smartphone with internet connectivity |
| Economic Context | Individuals seeking flexible income or affordable services |

### 2.4 Operating Environment

#### 2.4.1 Hardware Requirements

| Component | Minimum Requirement |
|-----------|---------------------|
| Device Type | Android smartphone or tablet |
| Processor | ARM-based processor (ARMv7 or higher) |
| RAM | 2 GB minimum |
| Storage | 100 MB available space |
| Display | 5" minimum screen size, 720p resolution |
| Network | Wi-Fi or mobile data connectivity |
| Camera | Optional (for profile photo) |
| GPS | Optional (for location features) |

#### 2.4.2 Software Requirements

| Component | Requirement |
|-----------|-------------|
| Operating System | Android 10 (API Level 29) or higher |
| Google Play Services | Required for FCM notifications |
| WebView | System WebView updated |

#### 2.4.3 Network Requirements

| Requirement | Description |
|-------------|-------------|
| Connectivity | Active internet connection required |
| Bandwidth | Minimum 256 Kbps for basic functionality |
| Protocols | HTTPS (port 443), WSS (port 443) |
| Offline Mode | Limited functionality without connectivity |

#### 2.4.4 Backend Infrastructure

| Service | Version/Details |
|---------|-----------------|
| Supabase | Latest stable release |
| PostgreSQL | Version 14+ (managed by Supabase) |
| Firebase | Firebase Cloud Messaging (latest) |
| Photon API | Public geocoding service |

### 2.5 Design and Implementation Constraints

#### 2.5.1 Technical Constraints

| Constraint | Description |
|------------|-------------|
| Platform | Android only (no iOS, Web, or Desktop) |
| Language | Kotlin for application development |
| UI Framework | Jetpack Compose (declarative UI) |
| Architecture | MVVM with Clean Architecture principles |
| Dependency Injection | Koin framework |
| Async Operations | Kotlin Coroutines with Flow |
| Minimum SDK | API Level 29 (Android 10) |
| Target SDK | API Level 34 (Android 14) |

#### 2.5.2 Business Constraints

| Constraint | Description |
|------------|-------------|
| Geographic Scope | Bosnia and Herzegovina market only |
| Currency | Bosnian Convertible Mark (KM/BAM) |
| Language | Primary support for local languages |
| Payment | No integrated payment processing |
| Verification | No background check integration |

#### 2.5.3 Regulatory Constraints

| Constraint | Description |
|------------|-------------|
| Data Privacy | Compliance with local data protection regulations |
| User Content | User-generated content moderation requirements |
| Age Restriction | Users must be 18+ years old |

#### 2.5.4 Security Constraints

| Constraint | Description |
|------------|-------------|
| Authentication | Email verification required |
| Data Transmission | All API calls over HTTPS |
| Session Management | Secure token storage |
| Password Policy | Enforced by Supabase Auth |

### 2.6 Assumptions and Dependencies

#### 2.6.1 Assumptions

| ID | Assumption |
|----|------------|
| A1 | Users have access to Android devices running Android 10 or higher |
| A2 | Users have reliable internet connectivity (Wi-Fi or mobile data) |
| A3 | Users can read and write in Bosnian/Croatian/Serbian |
| A4 | Users have valid email addresses for registration |
| A5 | Users will conduct honest transactions and provide accurate reviews |
| A6 | The BiH administrative structure will remain stable during the application lifecycle |
| A7 | Supabase services will maintain high availability (99.9% uptime) |
| A8 | Firebase Cloud Messaging will reliably deliver notifications |
| A9 | Users are responsible for their own tax obligations and legal compliance |
| A10 | Price negotiations occur between parties without platform intervention |

#### 2.6.2 External Dependencies

| ID | Dependency | Impact if Unavailable |
|----|------------|----------------------|
| D1 | Supabase Authentication | Users cannot register or login |
| D2 | Supabase PostgreSQL | No data persistence; app non-functional |
| D3 | Supabase Realtime | No live messaging updates |
| D4 | Supabase Storage | Cannot upload profile photos |
| D5 | Firebase Cloud Messaging | No push notifications |
| D6 | Photon Geocoding API | Address search unavailable |
| D7 | Google Play Services | FCM notifications may fail |
| D8 | Android System WebView | Potential UI rendering issues |

#### 2.6.3 Internal Dependencies

| ID | Dependency | Description |
|----|------------|-------------|
| I1 | Core Module | All feature modules depend on shared utilities and base classes |
| I2 | User Authentication | All features require authenticated user context |
| I3 | Network Module | All remote operations depend on network layer |
| I4 | Location Data | Job creation and filtering depend on BiH location hierarchy |

---

*End of Chapter 2 - Overall Description*

---

## 3. Project Requirements

This chapter defines the detailed requirements for the Poslic application, organized by functional area. Each requirement follows a standardized format including description, user story, and acceptance criteria.

### 3.1 Functional Requirements

The functional requirements specify what the system shall do. Requirements are organized by feature module and prioritized as follows:

| Priority | Description |
|----------|-------------|
| **Critical** | Core functionality required for basic operation |
| **High** | Important features for complete user experience |
| **Medium** | Valuable features that enhance usability |
| **Low** | Nice-to-have features for future enhancement |

---

#### 3.1.1 Authentication Requirements

##### FR-AUTH-001: User Registration

**Priority:** Critical

**Description:**
As a new user, I should be able to create an account using my email address, personal information, and a secure password so that I can access the Poslic platform and participate in the marketplace.

**Acceptance Criteria:**
1. The registration form SHALL be accessible from the login screen via a "Register" or "Sign Up" link.
2. The registration form SHALL require the following fields:
   - First Name (required, minimum 2 characters)
   - Last Name (required, minimum 2 characters)
   - Email Address (required, valid email format)
   - Phone Number (required, valid phone format with country code)
   - Password (required, minimum 8 characters)
   - Confirm Password (required, must match password)
3. The system SHALL validate all input fields in real-time and display appropriate error messages for invalid inputs.
4. The system SHALL verify that the email address is not already registered in the system.
5. Upon successful registration, the system SHALL create a user account in Supabase Auth and a corresponding record in the users table.
6. Upon successful registration, the system SHALL automatically send a verification email to the provided email address.
7. Upon successful registration, the system SHALL navigate the user to the Email Verification screen.
8. If registration fails, the system SHALL display a clear error message indicating the reason for failure.

---

##### FR-AUTH-002: Email Verification

**Priority:** Critical

**Description:**
As a registered user, I should be able to verify my email address using a one-time password (OTP) sent to my email so that I can confirm my identity and access the full features of the application.

**Acceptance Criteria:**
1. The Email Verification screen SHALL be displayed after successful registration.
2. The system SHALL send a 6-digit OTP code to the user's registered email address.
3. The verification form SHALL contain an input field for entering the OTP code.
4. The system SHALL validate the entered OTP against the code sent to the email.
5. Upon successful verification, the system SHALL update the user's email_verified status to true.
6. Upon successful verification, the system SHALL navigate the user to the Home screen.
7. The user SHALL have the option to request a new OTP if the original code expires or is lost.
8. The system SHALL display the remaining time before the OTP expires.
9. If the OTP is invalid or expired, the system SHALL display an appropriate error message.
10. The system SHALL limit the number of verification attempts to prevent brute-force attacks.

---

##### FR-AUTH-003: User Login

**Priority:** Critical

**Description:**
As a registered user, I should be able to log into my account using my email address and password so that I can access my personalized dashboard and use the application features.

**Acceptance Criteria:**
1. The login screen SHALL be the default screen for unauthenticated users.
2. The login form SHALL contain input fields for email address and password.
3. The system SHALL validate that both fields are filled before allowing submission.
4. The system SHALL authenticate the user credentials against Supabase Auth.
5. If the email is not verified, the system SHALL redirect the user to the Email Verification screen.
6. Upon successful login, the system SHALL store the authentication token securely.
7. Upon successful login, the system SHALL navigate the user to the Home screen.
8. If login fails, the system SHALL display a clear error message (e.g., "Invalid email or password").
9. The login form SHALL include a "Forgot Password" link for password recovery.
10. The system SHALL support session persistence so users remain logged in across app restarts.

---

##### FR-AUTH-004: Password Recovery

**Priority:** High

**Description:**
As a user who has forgotten my password, I should be able to request a password reset link via email so that I can regain access to my account.

**Acceptance Criteria:**
1. The Forgot Password screen SHALL be accessible from the login screen.
2. The form SHALL require the user to enter their registered email address.
3. The system SHALL validate the email format before submission.
4. Upon submission, the system SHALL send a password reset link to the provided email address via Supabase Auth.
5. The system SHALL display a confirmation message indicating that the reset link has been sent.
6. The reset link SHALL expire after a defined period (e.g., 1 hour).
7. If the email is not registered, the system SHALL still display a success message (to prevent email enumeration).
8. The user SHALL be able to set a new password using the link received in the email.

---

##### FR-AUTH-005: Password Change

**Priority:** High

**Description:**
As a logged-in user, I should be able to change my current password to a new one so that I can maintain the security of my account.

**Acceptance Criteria:**
1. The Change Password screen SHALL be accessible from the Profile settings.
2. The form SHALL require the following fields:
   - Current Password (required)
   - New Password (required, minimum 8 characters)
   - Confirm New Password (required, must match new password)
3. The system SHALL verify the current password before allowing the change.
4. The new password SHALL not be the same as the current password.
5. Upon successful password change, the system SHALL display a success message.
6. Upon successful password change, the system SHALL keep the user logged in.
7. If the current password is incorrect, the system SHALL display an appropriate error message.

---

##### FR-AUTH-006: User Logout

**Priority:** High

**Description:**
As a logged-in user, I should be able to log out of my account so that I can secure my session and allow another user to log in on the same device.

**Acceptance Criteria:**
1. The logout option SHALL be accessible from the Profile screen.
2. Upon selecting logout, the system MAY display a confirmation dialog.
3. Upon confirmation, the system SHALL terminate the user session in Supabase Auth.
4. Upon logout, the system SHALL clear all locally stored authentication tokens.
5. Upon logout, the system SHALL navigate the user to the Login screen.
6. Upon logout, the system SHALL clear any cached user-specific data.

---

#### 3.1.2 Job Discovery Requirements

##### FR-HOME-001: Swipe-Based Job Browsing

**Priority:** Critical

**Description:**
As a user looking for work, I should be able to browse available job listings using an intuitive swipe-based card interface so that I can quickly discover opportunities that interest me.

**Acceptance Criteria:**
1. The Home screen SHALL display job listings as swipeable cards.
2. Each job card SHALL display the following information:
   - Job title
   - Job category and subcategory
   - Price offered (in KM)
   - Location (municipality, canton/region)
   - Client name and rating
   - Brief description preview
3. The user SHALL be able to swipe right to apply for a job.
4. The user SHALL be able to swipe left to skip a job.
5. Swiped jobs (both left and right) SHALL be removed from the card stack and not shown again in the current session.
6. The system SHALL NOT display jobs created by the current user.
7. The system SHALL NOT display jobs that the user has already applied to.
8. The system SHALL NOT display jobs that the user has previously swiped.
9. The user SHALL be able to tap on a card to view full job details.
10. If no more jobs are available, the system SHALL display an appropriate message with options to reset filters or refresh.

---

##### FR-HOME-002: Job Filtering

**Priority:** Critical

**Description:**
As a user, I should be able to filter available jobs by category, subcategory, and location so that I can find jobs that match my skills and preferred working area.

**Acceptance Criteria:**
1. A filter button SHALL be prominently displayed on the Home screen.
2. Tapping the filter button SHALL open a bottom sheet with filter options.
3. The filter SHALL support multi-select for categories (11 available categories).
4. Upon selecting a category, the filter SHALL display relevant subcategories for multi-select.
5. The filter SHALL support location filtering using the BiH administrative hierarchy:
   - Entity selection (Federation, Republika Srpska, Brčko District)
   - Canton selection (for Federation)
   - Region selection (for Republika Srpska)
   - Municipality selection
6. All location levels SHALL support multi-select.
7. The user SHALL be able to apply filters to update the job list.
8. The user SHALL be able to clear all filters.
9. Applied filters SHALL persist during the session.
10. The number of jobs matching current filters SHOULD be displayed.
11. If no jobs match the selected filters, the system SHALL display an appropriate message.

---

##### FR-HOME-003: Counter-Offer on Application

**Priority:** High

**Description:**
As a user applying for a job, I should be able to propose a different price than the one listed so that I can negotiate compensation before committing to the work.

**Acceptance Criteria:**
1. When swiping right (or long-pressing the apply action), the user SHALL have the option to submit a counter-offer.
2. A dialog SHALL appear allowing the user to enter their proposed price.
3. The proposed price field SHALL only accept positive numeric values.
4. The system SHALL display the original job price for reference.
5. Upon submitting the counter-offer, the system SHALL create an application with the proposed price.
6. The job owner SHALL be able to see the proposed price in the applicant list.
7. If the user applies without a counter-offer, the original price SHALL be assumed.
8. A toast notification SHALL confirm successful application submission.

---

##### FR-HOME-004: Reset Skipped Jobs

**Priority:** Medium

**Description:**
As a user, I should be able to reset my skipped jobs so that I can reconsider opportunities I previously dismissed.

**Acceptance Criteria:**
1. A "Reset Skipped Jobs" option SHALL be accessible from the Home screen or settings.
2. Upon activation, the system SHALL clear the user's left-swipe history.
3. Previously skipped jobs SHALL reappear in the job discovery feed.
4. Jobs that the user has applied to SHALL NOT reappear.
5. A confirmation message SHALL be displayed after successful reset.

---

##### FR-HOME-005: Favorite Categories Prioritization

**Priority:** Medium

**Description:**
As a user with set favorite categories, I should see jobs matching my preferences prioritized in my feed so that relevant opportunities appear first.

**Acceptance Criteria:**
1. The system SHALL prioritize jobs matching the user's favorite categories.
2. Jobs in favorite categories SHALL appear before jobs in other categories.
3. The prioritization SHALL work in conjunction with other active filters.
4. If no favorite categories are set, jobs SHALL be displayed in default order (most recent first).

---

#### 3.1.3 Job Management Requirements

##### FR-JOB-001: Create Job Listing

**Priority:** Critical

**Description:**
As a client, I should be able to create a new job listing with detailed information so that I can attract qualified taskers to complete my task.

**Acceptance Criteria:**
1. The Create Job screen SHALL be accessible from the bottom navigation bar.
2. The job creation form SHALL require the following fields:
   - Title (required, minimum 5 characters, maximum 100 characters)
   - Description (required, minimum 20 characters)
   - Category (required, selection from 11 categories)
   - Subcategory (optional, based on selected category)
   - Price in KM (required, positive integer)
   - Location - Entity (required)
   - Location - Canton/Region (required for Federation/RS)
   - Location - Municipality (required)
   - Timing type (required: One Day, Period, or Flexible)
   - Selected Date (required if timing is One Day)
   - Start Date and End Date (required if timing is Period)
   - Requirements (optional, additional job requirements)
3. The form SHALL validate all inputs before submission.
4. Real-time validation errors SHALL be displayed for invalid fields.
5. Upon successful creation, the system SHALL save the job to Supabase with status "OPEN".
6. Upon successful creation, the system SHALL display a success message.
7. Upon successful creation, the user SHALL be navigated to their Listings in My Jobs.
8. The newly created job SHALL be visible to other users in the job discovery feed.

---

##### FR-JOB-002: Edit Job Listing

**Priority:** High

**Description:**
As a job owner, I should be able to edit my existing job listing so that I can update information or correct mistakes.

**Acceptance Criteria:**
1. The Edit Job option SHALL be accessible from the Job Details screen (for owner only).
2. The Edit Job option SHALL also be accessible from the My Jobs Listings tab.
3. The edit form SHALL be pre-populated with the existing job data.
4. All editable fields SHALL follow the same validation rules as job creation.
5. The system SHALL prevent editing jobs that have an assigned worker.
6. Upon successful update, the system SHALL save the changes to Supabase.
7. Upon successful update, the system SHALL display a success message.
8. Changes SHALL be reflected immediately in all views showing the job.

---

##### FR-JOB-003: Delete Job Listing

**Priority:** High

**Description:**
As a job owner, I should be able to delete my job listing so that I can remove jobs that are no longer needed.

**Acceptance Criteria:**
1. The Delete Job option SHALL be accessible from the Edit Job screen.
2. The Delete Job option SHALL also be accessible from the My Jobs Listings tab.
3. Upon selecting delete, the system SHALL display a confirmation dialog.
4. The confirmation dialog SHALL clearly indicate that deletion is permanent.
5. The system SHALL prevent deletion of jobs with accepted applicants or in-progress status.
6. Upon confirmation, the system SHALL remove the job from Supabase.
7. Upon successful deletion, all related applications SHALL be removed or marked as cancelled.
8. Upon successful deletion, the user SHALL be navigated back to the listings view.
9. The deleted job SHALL no longer appear in any user's feed or search results.

---

##### FR-JOB-004: View Job Details

**Priority:** Critical

**Description:**
As a user, I should be able to view the complete details of a job listing so that I can make an informed decision about applying or managing the job.

**Acceptance Criteria:**
1. The Job Details screen SHALL be accessible by tapping on a job card or listing.
2. The screen SHALL display all job information:
   - Title and description
   - Category and subcategory
   - Price (and agreed price if negotiated)
   - Full location details
   - Timing and date information
   - Requirements
   - Job status
   - Client information (name, photo, rating)
3. For non-owners who haven't applied, an "Apply" button SHALL be displayed.
4. For non-owners who have applied, the application status SHALL be displayed.
5. For job owners, the list of applicants SHALL be displayed.
6. For job owners, each applicant entry SHALL show:
   - Applicant name and photo
   - Applicant rating
   - Proposed price (if different from listing)
   - Application date
   - Accept/Reject buttons (if status is pending)
7. For jobs with an assigned worker, the worker's details SHALL be displayed.

---

##### FR-JOB-005: View My Job Listings

**Priority:** High

**Description:**
As a job owner, I should be able to view all jobs I have posted so that I can manage my listings and track their status.

**Acceptance Criteria:**
1. The My Jobs screen SHALL have a "Listings" tab showing all jobs created by the user.
2. Each listing entry SHALL display:
   - Job title
   - Job status (Open, Assigned, In Progress, Completed)
   - Number of applicants
   - Creation date
   - Price
3. The user SHALL be able to filter listings by status.
4. The user SHALL be able to search listings by title.
5. Listings SHALL be paginated for performance.
6. Tapping a listing SHALL navigate to the Job Details screen.
7. The user SHALL be able to access edit and delete options from the listing entry.

---

#### 3.1.4 Application Management Requirements

##### FR-APP-001: Apply to Job

**Priority:** Critical

**Description:**
As a tasker, I should be able to apply to job listings so that I can express my interest in completing the work and potentially get hired.

**Acceptance Criteria:**
1. The Apply action SHALL be available via right swipe on the Home screen.
2. The Apply action SHALL be available via an "Apply" button on the Job Details screen.
3. The user SHALL NOT be able to apply to their own jobs.
4. The user SHALL NOT be able to apply to the same job multiple times.
5. Upon applying, the system SHALL create an application record with status "PENDING".
6. Upon applying, the system SHALL record the swipe in user_swipes table.
7. A confirmation toast SHALL be displayed upon successful application.
8. The job owner SHALL receive a notification about the new application.
9. The applied job SHALL be removed from the user's discovery feed.

---

##### FR-APP-002: View My Applications

**Priority:** High

**Description:**
As a tasker, I should be able to view all jobs I have applied to so that I can track the status of my applications.

**Acceptance Criteria:**
1. The My Jobs screen SHALL have an "Applications" tab showing all user's applications.
2. Each application entry SHALL display:
   - Job title
   - Client name
   - Application status (Pending, Accepted, Rejected, Withdrawn)
   - Applied date
   - Price (proposed or original)
   - Job category
   - Job location
3. The user SHALL be able to filter applications by status.
4. The user SHALL be able to search applications by job title.
5. Applications SHALL be paginated for performance.
6. Tapping an application SHALL navigate to the Job Details screen.
7. The list SHALL be sorted by application date (most recent first).

---

##### FR-APP-003: Accept Applicant

**Priority:** Critical

**Description:**
As a job owner, I should be able to accept a suitable applicant for my job so that I can assign the work and begin the task process.

**Acceptance Criteria:**
1. The Accept button SHALL be displayed for each pending applicant on the Job Details screen.
2. Upon accepting an applicant, the system SHALL update the application status to "ACCEPTED".
3. Upon accepting an applicant, the system SHALL update the job status to "ASSIGNED".
4. Upon accepting an applicant, the system SHALL set the job's assigned_to field to the applicant's ID.
5. If the applicant proposed a different price, the agreed_price field SHALL be updated.
6. All other pending applications for the same job SHALL be automatically rejected.
7. The accepted applicant SHALL receive a notification about their acceptance.
8. Rejected applicants SHALL receive notifications about their rejection.
9. A conversation between the job owner and accepted tasker SHALL be created or activated.

---

##### FR-APP-004: Reject Applicant

**Priority:** High

**Description:**
As a job owner, I should be able to reject applicants who are not suitable for my job so that I can narrow down my choices.

**Acceptance Criteria:**
1. The Reject button SHALL be displayed for each pending applicant on the Job Details screen.
2. Upon rejecting an applicant, the system SHALL update the application status to "REJECTED".
3. The rejected applicant SHALL receive a notification about their rejection.
4. The rejected application SHALL be removed from the pending applicants list.
5. The job SHALL remain open for other applications if not all applicants are rejected.

---

##### FR-APP-005: Withdraw Application

**Priority:** Medium

**Description:**
As a tasker, I should be able to withdraw my pending application so that I can change my mind before being accepted.

**Acceptance Criteria:**
1. A Withdraw option SHALL be available for pending applications.
2. Upon withdrawal, the system SHALL update the application status to "WITHDRAWN".
3. A confirmation dialog SHOULD be displayed before withdrawal.
4. The job owner SHALL be notified about the withdrawal.
5. Withdrawn applications SHALL be marked appropriately in the user's application list.
6. The user MAY be able to re-apply to the same job after withdrawal.

---

##### FR-APP-006: Mark Job as Completed

**Priority:** High

**Description:**
As a job participant (owner or assigned tasker), I should be able to mark a job as completed so that the work can be finalized and reviews can be exchanged.

**Acceptance Criteria:**
1. A "Mark Complete" button SHALL be available for jobs with status "IN_PROGRESS".
2. Either the job owner or the assigned tasker SHALL be able to initiate completion.
3. Upon marking complete, the job status SHALL be updated to "COMPLETED".
4. Both parties SHALL be prompted to leave a review for each other.
5. A notification SHALL be sent to the other party about job completion.
6. Completed jobs SHALL be moved to the appropriate section in My Jobs.

---

#### 3.1.5 Messaging Requirements

##### FR-MSG-001: Create Conversation

**Priority:** High

**Description:**
As a job participant, I should have a dedicated conversation created when an application is accepted so that I can communicate with the other party about job details.

**Acceptance Criteria:**
1. A conversation SHALL be automatically created when an application is accepted.
2. The conversation SHALL be linked to the specific job.
3. The conversation SHALL only be accessible to the job owner and accepted tasker.
4. The conversation SHALL display the job title for context.
5. The conversation SHALL appear in both participants' messaging lists.

---

##### FR-MSG-002: Send Text Messages

**Priority:** High

**Description:**
As a job participant, I should be able to send text messages in the conversation so that I can discuss job details, requirements, and logistics with the other party.

**Acceptance Criteria:**
1. A text input field SHALL be available at the bottom of the conversation screen.
2. The user SHALL be able to type and send text messages.
3. Sent messages SHALL appear immediately in the conversation with a "sending" indicator.
4. The message status SHALL update to "sent" upon successful delivery.
5. Messages SHALL display the sender's name/photo, content, and timestamp.
6. Messages SHALL be ordered chronologically (oldest first, newest at bottom).
7. The conversation SHALL scroll to the latest message automatically.
8. Failed messages SHALL display with an error indicator and retry option.

---

##### FR-MSG-003: Send Price Offers

**Priority:** High

**Description:**
As a job owner, I should be able to send price offers within the conversation so that I can negotiate the final price with the tasker.

**Acceptance Criteria:**
1. An "Offer" button or option SHALL be available in the conversation.
2. Upon selecting, a dialog SHALL appear to enter the offer amount.
3. The offer amount SHALL be validated as a positive number.
4. Upon sending, an OFFER type message SHALL be created in the conversation.
5. The offer message SHALL display distinctly from regular text messages.
6. The offer message SHALL show the proposed amount and status (PENDING).
7. Only one offer SHALL be pending at a time per conversation.

---

##### FR-MSG-004: Respond to Price Offers

**Priority:** High

**Description:**
As a tasker, I should be able to accept or decline price offers so that I can agree to terms or continue negotiating.

**Acceptance Criteria:**
1. Offer messages sent by the job owner SHALL display Accept and Decline buttons for the tasker.
2. Upon accepting, the offer status SHALL update to "ACCEPTED".
3. Upon accepting, the job's agreed_price SHALL be updated to the offer amount.
4. Upon declining, the offer status SHALL update to "DECLINED".
5. The job owner SHALL be notified of the tasker's response.
6. After an offer is resolved, the buttons SHALL be replaced with the final status.
7. A system message MAY be posted indicating the offer resolution.

---

##### FR-MSG-005: Real-Time Message Updates

**Priority:** High

**Description:**
As a conversation participant, I should receive new messages in real-time without refreshing so that I can have fluid communication.

**Acceptance Criteria:**
1. The system SHALL use Supabase Realtime to subscribe to message updates.
2. New messages from the other participant SHALL appear automatically.
3. Message status updates SHALL be reflected in real-time.
4. Offer status changes SHALL be reflected in real-time.
5. The real-time subscription SHALL be active while the conversation screen is open.
6. The subscription SHALL be properly cleaned up when leaving the screen.

---

##### FR-MSG-006: Unread Message Tracking

**Priority:** Medium

**Description:**
As a user, I should be able to see which conversations have unread messages so that I can prioritize my communication.

**Acceptance Criteria:**
1. Conversations with unread messages SHALL display an unread indicator/badge.
2. The unread count SHALL be displayed on the conversation entry.
3. Upon opening a conversation, messages SHALL be marked as read.
4. The unread count SHALL update in real-time.
5. A total unread count MAY be displayed on the messaging navigation item.

---

#### 3.1.6 Profile Management Requirements

##### FR-PROF-001: View Own Profile

**Priority:** High

**Description:**
As a logged-in user, I should be able to view my profile information so that I can see how I appear to other users and review my statistics.

**Acceptance Criteria:**
1. The Profile screen SHALL be accessible from the bottom navigation bar.
2. The screen SHALL display:
   - Profile photo (or placeholder if none)
   - Display name
   - Email address
   - Phone number
   - Bio
   - Address/location
   - Client rating and review count
   - Tasker rating and review count
   - Jobs created count
   - Completed jobs count
3. The screen SHALL have tabs or sections for Client Reviews and Tasker Reviews.
4. An "Edit Profile" button SHALL be prominently displayed.
5. Access to Change Password and My Interests SHALL be available.
6. A Logout option SHALL be accessible.

---

##### FR-PROF-002: Edit Profile

**Priority:** High

**Description:**
As a user, I should be able to edit my profile information so that I can keep my details up to date.

**Acceptance Criteria:**
1. The Edit Profile screen SHALL be accessible from the Profile screen.
2. The following fields SHALL be editable:
   - First Name
   - Last Name
   - Phone Number
   - Bio (multi-line text)
   - Address (with autocomplete search)
3. Profile photo SHALL be editable (covered in separate requirement).
4. Email SHALL NOT be editable (displayed as read-only).
5. All fields SHALL be validated before saving.
6. Upon successful update, changes SHALL be saved to Supabase.
7. Upon successful update, a success message SHALL be displayed.
8. The user SHALL be navigated back to the Profile screen.

---

##### FR-PROF-003: Upload Profile Photo

**Priority:** Medium

**Description:**
As a user, I should be able to upload a profile photo so that other users can identify me and I can personalize my account.

**Acceptance Criteria:**
1. A photo upload option SHALL be available on the Edit Profile screen.
2. The user SHALL be able to select a photo from their device gallery.
3. The user SHALL be able to take a new photo using the camera.
4. The system SHALL validate the image format (JPEG, PNG).
5. The system SHALL resize/compress large images for optimal storage.
6. Upon selection, the photo SHALL be uploaded to Supabase Storage.
7. Upon successful upload, the user's photo_url SHALL be updated.
8. The new photo SHALL be displayed immediately across the app.
9. A loading indicator SHALL be shown during upload.
10. If upload fails, an error message SHALL be displayed.

---

##### FR-PROF-004: View Other User Profile

**Priority:** High

**Description:**
As a user, I should be able to view other users' public profiles so that I can assess their reputation and history before working with them.

**Acceptance Criteria:**
1. Tapping on a user's name/photo in job listings or applicant lists SHALL open their profile.
2. The public profile SHALL display:
   - Profile photo
   - Display name
   - Bio
   - Client rating and review count
   - Tasker rating and review count
   - Completed jobs count
3. The public profile SHALL have tabs for Client Reviews and Tasker Reviews.
4. Private information (email, phone, address) SHALL NOT be displayed.
5. A back button SHALL return the user to the previous screen.

---

##### FR-PROF-005: Set Favorite Categories

**Priority:** Medium

**Description:**
As a user, I should be able to set my favorite job categories so that relevant jobs are prioritized in my discovery feed.

**Acceptance Criteria:**
1. The My Interests screen SHALL be accessible from the Profile screen.
2. All 11 job categories SHALL be displayed with multi-select capability.
3. Upon selecting a category, relevant subcategories SHALL be displayed.
4. The user SHALL be able to select multiple categories and subcategories.
5. Upon saving, the selections SHALL be stored in the user's profile.
6. The Home screen job feed SHALL prioritize jobs matching favorite categories.
7. The user SHALL be able to clear all favorite selections.
8. A success message SHALL be displayed upon saving.

---

##### FR-PROF-006: Address Autocomplete Search

**Priority:** Low

**Description:**
As a user editing my profile, I should be able to search for my address with autocomplete suggestions so that I can accurately set my location.

**Acceptance Criteria:**
1. An address search field SHALL be available on the Edit Profile screen.
2. As the user types, the system SHALL query the Photon API for suggestions.
3. Suggestions SHALL be displayed in a dropdown list.
4. Selecting a suggestion SHALL populate the address field.
5. The search SHALL have debounce to prevent excessive API calls.
6. If the API is unavailable, the user SHALL be able to enter the address manually.
7. The search SHOULD prioritize results within Bosnia and Herzegovina.

---

#### 3.1.7 Review and Rating Requirements

##### FR-REV-001: Submit Review

**Priority:** High

**Description:**
As a job participant, I should be able to submit a review for the other party after job completion so that I can share my experience and contribute to the platform's trust system.

**Acceptance Criteria:**
1. A review prompt SHALL be shown after a job is marked as completed.
2. The review form SHALL include:
   - Star rating (1-5 stars, required)
   - Comment text field (optional, minimum 10 characters if provided)
3. The review SHALL specify the role being reviewed (CLIENT or TASKER).
4. Upon submission, the review SHALL be saved to Supabase.
5. Upon submission, the reviewee's rating SHALL be recalculated.
6. Each user SHALL only be able to submit one review per job.
7. A success message SHALL be displayed upon submission.
8. The review SHALL appear on the reviewee's profile.

---

##### FR-REV-002: View Reviews

**Priority:** High

**Description:**
As a user, I should be able to view reviews left for other users so that I can assess their reliability and quality of work/service.

**Acceptance Criteria:**
1. Reviews SHALL be accessible from both own profile and other users' profiles.
2. Reviews SHALL be separated by role (Client Reviews, Tasker Reviews).
3. Each review entry SHALL display:
   - Reviewer's name and photo
   - Star rating (visual representation)
   - Review comment
   - Job title (for context)
   - Review date
4. Reviews SHALL be ordered by date (most recent first).
5. Reviews SHALL be paginated if there are many.
6. The average rating and total review count SHALL be prominently displayed.

---

##### FR-REV-003: Role-Based Ratings

**Priority:** High

**Description:**
As a platform user, I should see separate ratings for users as clients versus taskers so that I can accurately assess their reputation in each role.

**Acceptance Criteria:**
1. Each user profile SHALL display two separate ratings:
   - Client Rating (average of reviews received as a job poster)
   - Tasker Rating (average of reviews received as a service provider)
2. Each rating SHALL be displayed with its corresponding review count.
3. Ratings SHALL be displayed as star visuals (e.g., 4.5/5 stars).
4. Ratings SHALL be updated automatically when new reviews are submitted.
5. Users with no reviews in a role SHALL display "No reviews yet" or similar.

---

#### 3.1.8 Notification Requirements

##### FR-NOT-001: Push Notifications

**Priority:** Medium

**Description:**
As a user, I should receive push notifications for important events so that I stay informed about activity relevant to me even when not using the app.

**Acceptance Criteria:**
1. The system SHALL use Firebase Cloud Messaging for push notifications.
2. The following events SHALL trigger push notifications:
   - New application received (to job owner)
   - Application accepted (to applicant)
   - Application rejected (to applicant)
   - New message received (to recipient)
   - Price offer received (to tasker)
   - Offer accepted/declined (to job owner)
   - Job marked as completed (to both parties)
3. Each notification SHALL display a relevant title and message.
4. Tapping a notification SHALL navigate to the relevant screen in the app.
5. The user SHALL be able to grant/deny notification permissions.
6. Notifications SHALL be delivered even when the app is in the background or closed.

---

##### FR-NOT-002: In-App Notifications

**Priority:** Medium

**Description:**
As a user actively using the app, I should receive immediate feedback for my actions and notifications for events so that I understand the result of my actions.

**Acceptance Criteria:**
1. Toast messages SHALL be displayed for action confirmations:
   - "Application submitted successfully"
   - "Job created successfully"
   - "Profile updated successfully"
   - "Message sent"
2. Error toasts SHALL be displayed for failed actions.
3. Toasts SHALL automatically dismiss after a few seconds.
4. Toasts SHALL not block user interaction with the app.

---

##### FR-NOT-003: Unread Message Badges

**Priority:** Low

**Description:**
As a user, I should see badge indicators for unread messages so that I am aware of pending communications.

**Acceptance Criteria:**
1. The messaging/conversation section SHALL display an unread count badge.
2. The badge SHALL show the total number of unread messages across all conversations.
3. The badge SHALL update in real-time as messages are received or read.
4. Individual conversation entries SHALL show their specific unread count.
5. The badge SHALL disappear when all messages are read.

---

### 3.1.9 Functional Requirements Traceability Matrix

| Requirement ID | Feature | Priority | Status |
|----------------|---------|----------|--------|
| FR-AUTH-001 | User Registration | Critical | Implemented |
| FR-AUTH-002 | Email Verification | Critical | Implemented |
| FR-AUTH-003 | User Login | Critical | Implemented |
| FR-AUTH-004 | Password Recovery | High | Implemented |
| FR-AUTH-005 | Password Change | High | Implemented |
| FR-AUTH-006 | User Logout | High | Implemented |
| FR-HOME-001 | Swipe-Based Job Browsing | Critical | Implemented |
| FR-HOME-002 | Job Filtering | Critical | Implemented |
| FR-HOME-003 | Counter-Offer on Application | High | Implemented |
| FR-HOME-004 | Reset Skipped Jobs | Medium | Implemented |
| FR-HOME-005 | Favorite Categories Prioritization | Medium | Implemented |
| FR-JOB-001 | Create Job Listing | Critical | Implemented |
| FR-JOB-002 | Edit Job Listing | High | Implemented |
| FR-JOB-003 | Delete Job Listing | High | Implemented |
| FR-JOB-004 | View Job Details | Critical | Implemented |
| FR-JOB-005 | View My Job Listings | High | Implemented |
| FR-APP-001 | Apply to Job | Critical | Implemented |
| FR-APP-002 | View My Applications | High | Implemented |
| FR-APP-003 | Accept Applicant | Critical | Implemented |
| FR-APP-004 | Reject Applicant | High | Implemented |
| FR-APP-005 | Withdraw Application | Medium | Implemented |
| FR-APP-006 | Mark Job as Completed | High | Implemented |
| FR-MSG-001 | Create Conversation | High | Implemented |
| FR-MSG-002 | Send Text Messages | High | Implemented |
| FR-MSG-003 | Send Price Offers | High | Implemented |
| FR-MSG-004 | Respond to Price Offers | High | Implemented |
| FR-MSG-005 | Real-Time Message Updates | High | Implemented |
| FR-MSG-006 | Unread Message Tracking | Medium | Implemented |
| FR-PROF-001 | View Own Profile | High | Implemented |
| FR-PROF-002 | Edit Profile | High | Implemented |
| FR-PROF-003 | Upload Profile Photo | Medium | Implemented |
| FR-PROF-004 | View Other User Profile | High | Implemented |
| FR-PROF-005 | Set Favorite Categories | Medium | Implemented |
| FR-PROF-006 | Address Autocomplete Search | Low | Implemented |
| FR-REV-001 | Submit Review | High | Implemented |
| FR-REV-002 | View Reviews | High | Implemented |
| FR-REV-003 | Role-Based Ratings | High | Implemented |
| FR-NOT-001 | Push Notifications | Medium | Implemented |
| FR-NOT-002 | In-App Notifications | Medium | Implemented |
| FR-NOT-003 | Unread Message Badges | Low | Implemented |

---

### 3.2 Non-Functional Requirements

Non-functional requirements define the quality attributes and constraints of the system. These requirements specify how the system should perform rather than what it should do.

---

#### 3.2.1 Performance Requirements

##### NFR-PERF-001: Application Launch Time

**Priority:** High

**Description:**
The application shall launch and display the initial screen within an acceptable time frame to ensure a responsive user experience.

**Acceptance Criteria:**
1. Cold start (first launch after device reboot) SHALL complete within 3 seconds on target devices.
2. Warm start (app in background) SHALL complete within 1 second.
3. The splash screen SHALL be displayed immediately while background initialization occurs.
4. Authentication state check SHALL complete within 1 second of app launch.
5. Performance SHALL be measured on devices with minimum specifications (2GB RAM, Android 10).

---

##### NFR-PERF-002: Screen Load Time

**Priority:** High

**Description:**
Individual screens shall load and become interactive within acceptable time limits to maintain user engagement.

**Acceptance Criteria:**
1. Screen transitions SHALL complete within 300 milliseconds.
2. Content-heavy screens (Home, My Jobs) SHALL display initial content within 2 seconds.
3. Skeleton loaders or shimmer effects SHALL be displayed while content loads.
4. The UI SHALL remain responsive during data loading operations.
5. Pagination SHALL load additional items within 1 second.

---

##### NFR-PERF-003: API Response Time

**Priority:** High

**Description:**
Backend API calls shall return responses within acceptable time limits under normal network conditions.

**Acceptance Criteria:**
1. Simple read operations (GET) SHALL return within 500 milliseconds.
2. Write operations (POST, PATCH) SHALL complete within 1 second.
3. Complex queries with joins SHALL return within 2 seconds.
4. File uploads (profile photos) SHALL complete within 5 seconds for images under 5MB.
5. Timeout thresholds SHALL be set to 30 seconds for all API calls.
6. Failed requests SHALL be retried automatically up to 3 times with exponential backoff.

---

##### NFR-PERF-004: Real-Time Messaging Latency

**Priority:** High

**Description:**
Real-time messaging shall deliver messages with minimal latency to enable fluid conversation.

**Acceptance Criteria:**
1. Message delivery latency SHALL be under 500 milliseconds under normal conditions.
2. Real-time subscriptions SHALL reconnect within 5 seconds after connection loss.
3. Message ordering SHALL be preserved regardless of network conditions.
4. Optimistic UI updates SHALL display sent messages immediately before server confirmation.

---

##### NFR-PERF-005: Memory Usage

**Priority:** Medium

**Description:**
The application shall manage memory efficiently to prevent crashes and ensure smooth operation.

**Acceptance Criteria:**
1. Application memory usage SHALL NOT exceed 150 MB during normal operation.
2. Memory usage SHALL NOT exceed 250 MB during peak usage (large image loading).
3. The application SHALL release unused memory when moving to background.
4. Image caching SHALL be limited to 50 MB.
5. Memory leaks SHALL be prevented through proper lifecycle management.
6. The application SHALL NOT cause OutOfMemory errors on minimum specification devices.

---

##### NFR-PERF-006: Battery Consumption

**Priority:** Medium

**Description:**
The application shall minimize battery consumption to avoid negatively impacting device battery life.

**Acceptance Criteria:**
1. Background processes SHALL be minimized when the app is not in active use.
2. Real-time subscriptions SHALL be paused when the app is in background.
3. Location services SHALL only be used when explicitly required by user action.
4. Network requests SHALL be batched where possible to reduce radio usage.
5. The application SHALL comply with Android Doze mode restrictions.

---

##### NFR-PERF-007: Network Bandwidth

**Priority:** Medium

**Description:**
The application shall optimize network usage to function efficiently on limited data connections.

**Acceptance Criteria:**
1. API responses SHALL be compressed using gzip encoding.
2. Images SHALL be loaded in appropriate resolutions based on display size.
3. Thumbnail images SHALL be used in list views, with full images loaded on demand.
4. Unnecessary network requests SHALL be avoided through caching.
5. The application SHOULD function on 3G network speeds (1 Mbps).

---

#### 3.2.2 Security Requirements

##### NFR-SEC-001: Authentication Security

**Priority:** Critical

**Description:**
User authentication shall be implemented with industry-standard security measures to protect user accounts.

**Acceptance Criteria:**
1. Passwords SHALL be hashed using bcrypt or equivalent algorithm (handled by Supabase).
2. Authentication tokens (JWT) SHALL be stored securely using Android Keystore or EncryptedSharedPreferences.
3. Tokens SHALL have appropriate expiration times and be refreshed automatically.
4. Failed login attempts SHALL be rate-limited to prevent brute-force attacks.
5. Password reset tokens SHALL expire after 1 hour.
6. Session tokens SHALL be invalidated upon logout.
7. The application SHALL NOT store passwords in plain text under any circumstances.

---

##### NFR-SEC-002: Data Transmission Security

**Priority:** Critical

**Description:**
All data transmitted between the application and backend services shall be encrypted.

**Acceptance Criteria:**
1. All API communications SHALL use HTTPS with TLS 1.2 or higher.
2. WebSocket connections SHALL use WSS (WebSocket Secure).
3. Certificate pinning SHOULD be implemented for production builds.
4. The application SHALL reject connections with invalid or expired certificates.
5. Sensitive data SHALL NOT be transmitted in URL parameters.

---

##### NFR-SEC-003: Data Storage Security

**Priority:** High

**Description:**
Sensitive data stored on the device shall be protected from unauthorized access.

**Acceptance Criteria:**
1. Authentication tokens SHALL be stored using EncryptedSharedPreferences.
2. Sensitive user data SHALL NOT be stored in plain text.
3. Application data SHALL be cleared upon user logout.
4. The application SHALL NOT write sensitive data to logs in production builds.
5. Cached data SHALL be stored in the application's private directory.
6. The application SHALL support Android's backup exclusion for sensitive files.

---

##### NFR-SEC-004: Input Validation

**Priority:** High

**Description:**
All user inputs shall be validated to prevent injection attacks and ensure data integrity.

**Acceptance Criteria:**
1. All user inputs SHALL be validated on the client side before submission.
2. Input validation SHALL also be enforced on the server side (Supabase RLS).
3. SQL injection SHALL be prevented through parameterized queries.
4. XSS attacks SHALL be mitigated by sanitizing user-generated content.
5. File uploads SHALL validate file types and sizes.
6. Input length limits SHALL be enforced to prevent buffer overflow attacks.

---

##### NFR-SEC-005: Authorization and Access Control

**Priority:** Critical

**Description:**
Users shall only be able to access and modify resources they are authorized to use.

**Acceptance Criteria:**
1. Row-Level Security (RLS) SHALL be enabled on all Supabase tables.
2. Users SHALL only be able to view their own applications and job listings.
3. Users SHALL only be able to modify their own profile and job listings.
4. Job details SHALL only be viewable by the owner and applicants.
5. Conversations SHALL only be accessible to participating users.
6. The application SHALL verify user permissions before performing sensitive operations.

---

##### NFR-SEC-006: Privacy Protection

**Priority:** High

**Description:**
User privacy shall be protected in accordance with data protection principles.

**Acceptance Criteria:**
1. Private user information (email, phone, address) SHALL NOT be displayed on public profiles.
2. User location data SHALL only be collected with explicit consent.
3. The application SHALL provide clear privacy policy information.
4. Users SHALL be able to delete their account and associated data.
5. Data collection SHALL be limited to what is necessary for application functionality.

---

#### 3.2.3 Reliability and Availability Requirements

##### NFR-REL-001: Application Stability

**Priority:** Critical

**Description:**
The application shall operate reliably without unexpected crashes or freezes.

**Acceptance Criteria:**
1. The crash-free rate SHALL be at least 99.5% of user sessions.
2. ANR (Application Not Responding) rate SHALL be below 0.5%.
3. Critical user flows (login, job creation, application) SHALL have 99.9% success rate.
4. The application SHALL gracefully handle and recover from errors.
5. Crash reports SHALL be collected and monitored for analysis.

---

##### NFR-REL-002: Error Handling

**Priority:** High

**Description:**
The application shall handle errors gracefully and provide meaningful feedback to users.

**Acceptance Criteria:**
1. All API errors SHALL be caught and handled appropriately.
2. User-friendly error messages SHALL be displayed for all failure scenarios.
3. Technical error details SHALL be logged but not displayed to users.
4. Network errors SHALL trigger retry mechanisms with user notification.
5. The application SHALL NOT crash due to unhandled exceptions.
6. Error states SHALL provide clear recovery actions (retry, go back, contact support).

---

##### NFR-REL-003: Offline Behavior

**Priority:** Medium

**Description:**
The application shall handle offline scenarios gracefully and inform users of limited functionality.

**Acceptance Criteria:**
1. The application SHALL detect network connectivity status.
2. When offline, the application SHALL display a clear offline indicator.
3. Cached data (if any) SHALL be accessible while offline.
4. Actions requiring network SHALL be queued or display appropriate messaging.
5. The application SHALL automatically retry operations when connectivity is restored.
6. The user SHALL be informed about actions that failed due to offline status.

---

##### NFR-REL-004: Backend Availability

**Priority:** High

**Description:**
The application shall be designed to handle backend service unavailability gracefully.

**Acceptance Criteria:**
1. The application SHALL implement timeout handling for all API calls.
2. Fallback behaviors SHALL be defined for each external dependency.
3. If Supabase is unavailable, users SHALL be shown an appropriate error screen.
4. If FCM is unavailable, the app SHALL function normally without push notifications.
5. If Photon API is unavailable, address search SHALL be disabled with manual entry available.
6. Health check mechanisms SHOULD be implemented to detect service degradation.

---

##### NFR-REL-005: Data Consistency

**Priority:** High

**Description:**
The application shall maintain data consistency across all views and operations.

**Acceptance Criteria:**
1. Data updates SHALL be reflected consistently across all screens.
2. Optimistic updates SHALL be rolled back if the server operation fails.
3. Real-time updates SHALL maintain data ordering and integrity.
4. Concurrent modifications SHALL be handled to prevent data corruption.
5. The application SHALL refresh stale data when returning from background.

---

#### 3.2.4 Usability Requirements

##### NFR-USE-001: User Interface Consistency

**Priority:** High

**Description:**
The application shall provide a consistent user interface following Material Design guidelines.

**Acceptance Criteria:**
1. The application SHALL follow Material Design 3 guidelines.
2. UI components SHALL be consistent across all screens.
3. Navigation patterns SHALL be intuitive and predictable.
4. Color scheme SHALL be consistent throughout the application.
5. Typography SHALL follow the Material 3 type scale.
6. Icons SHALL be from the Material Icons library for consistency.

---

##### NFR-USE-002: Accessibility

**Priority:** Medium

**Description:**
The application shall be accessible to users with disabilities.

**Acceptance Criteria:**
1. All interactive elements SHALL have appropriate content descriptions for screen readers.
2. Touch targets SHALL be at least 48dp x 48dp.
3. Color contrast ratios SHALL meet WCAG 2.1 AA standards (4.5:1 for normal text).
4. The application SHALL support system font size scaling.
5. The application SHOULD support TalkBack screen reader.
6. Important information SHALL NOT be conveyed by color alone.

---

##### NFR-USE-003: Intuitive Navigation

**Priority:** High

**Description:**
Users shall be able to navigate the application intuitively without requiring instructions.

**Acceptance Criteria:**
1. Primary navigation SHALL be accessible via bottom navigation bar.
2. Back navigation SHALL work consistently using system back button/gesture.
3. Users SHALL be able to complete core tasks within 3-5 taps.
4. Navigation depth SHALL NOT exceed 4 levels.
5. Current location within the app SHALL be clearly indicated.
6. Destructive actions SHALL require confirmation.

---

##### NFR-USE-004: Feedback and Response

**Priority:** High

**Description:**
The application shall provide immediate feedback for user actions.

**Acceptance Criteria:**
1. Button presses SHALL provide visual feedback (ripple effect).
2. Loading states SHALL be indicated with progress indicators.
3. Successful actions SHALL be confirmed with toast messages or visual feedback.
4. Form validation errors SHALL be displayed inline next to the relevant field.
5. Swipe gestures SHALL provide visual feedback during the gesture.
6. Long-running operations SHALL show progress indication.

---

##### NFR-USE-005: Learnability

**Priority:** Medium

**Description:**
New users shall be able to learn to use the application quickly.

**Acceptance Criteria:**
1. Core functionality SHALL be discoverable without external documentation.
2. The swipe-based job discovery SHALL be intuitive (similar to popular dating apps).
3. Error messages SHALL be actionable and guide users to resolution.
4. Empty states SHALL provide guidance on next steps.
5. First-time users SHOULD be able to complete registration and apply to a job within 5 minutes.

---

##### NFR-USE-006: Form Usability

**Priority:** High

**Description:**
Forms shall be easy to complete with minimal friction.

**Acceptance Criteria:**
1. Forms SHALL use appropriate keyboard types for each field (email, phone, number).
2. Forms SHALL support autofill where appropriate.
3. Required fields SHALL be clearly marked.
4. Validation SHALL occur in real-time, not just on submission.
5. Forms SHALL preserve user input on configuration changes (rotation).
6. Long forms SHALL be broken into logical sections or steps.

---

#### 3.2.5 Scalability Requirements

##### NFR-SCA-001: User Base Scalability

**Priority:** Medium

**Description:**
The application architecture shall support growth in user base without degradation.

**Acceptance Criteria:**
1. The application architecture SHALL support up to 100,000 registered users.
2. The application SHALL maintain performance with up to 10,000 concurrent users.
3. Database queries SHALL be optimized with appropriate indexes.
4. Pagination SHALL be implemented for all list views.
5. The backend (Supabase) SHALL be configured for appropriate scaling.

---

##### NFR-SCA-002: Data Volume Scalability

**Priority:** Medium

**Description:**
The application shall handle growing data volumes efficiently.

**Acceptance Criteria:**
1. The application SHALL efficiently handle users with 100+ applications.
2. The application SHALL efficiently handle jobs with 50+ applicants.
3. Conversations with 1000+ messages SHALL load and scroll smoothly.
4. Search and filter operations SHALL remain performant with large datasets.
5. Pagination SHALL be used for all data lists to limit query size.

---

##### NFR-SCA-003: Geographic Scalability

**Priority:** Low

**Description:**
The application architecture shall allow for potential expansion to other markets.

**Acceptance Criteria:**
1. Location data structures SHALL be extensible to other countries.
2. Currency handling SHALL be configurable for different markets.
3. Language resources SHALL be externalized for localization.
4. Backend infrastructure SHALL support multi-region deployment if needed.

---

#### 3.2.6 Maintainability Requirements

##### NFR-MNT-001: Code Quality

**Priority:** High

**Description:**
The codebase shall be maintainable and follow established coding standards.

**Acceptance Criteria:**
1. Code SHALL follow Kotlin coding conventions.
2. Code SHALL be organized following Clean Architecture principles.
3. Functions and classes SHALL have single responsibilities.
4. Code duplication SHALL be minimized through proper abstraction.
5. Complex logic SHALL be documented with comments.
6. Magic numbers and strings SHALL be replaced with named constants.

---

##### NFR-MNT-002: Modular Architecture

**Priority:** High

**Description:**
The application shall be structured in a modular fashion to enable independent development and testing.

**Acceptance Criteria:**
1. Features SHALL be organized in separate packages/modules.
2. Each feature SHALL have clear boundaries (presentation, domain, data layers).
3. Dependencies between modules SHALL be minimized and well-defined.
4. Shared functionality SHALL be extracted to core modules.
5. Modules SHALL be independently testable.

---

##### NFR-MNT-003: Dependency Management

**Priority:** Medium

**Description:**
External dependencies shall be managed to ensure stability and security.

**Acceptance Criteria:**
1. All dependencies SHALL be declared with specific version numbers.
2. Dependencies SHALL be regularly reviewed for security vulnerabilities.
3. Deprecated dependencies SHALL be replaced or updated.
4. The number of external dependencies SHALL be minimized.
5. Dependency updates SHALL be tested before deployment.

---

##### NFR-MNT-004: Logging and Monitoring

**Priority:** Medium

**Description:**
The application shall include logging and monitoring capabilities for troubleshooting.

**Acceptance Criteria:**
1. Debug builds SHALL include detailed logging for development.
2. Release builds SHALL include crash reporting (e.g., Firebase Crashlytics).
3. Logs SHALL NOT contain sensitive user information.
4. Log levels SHALL be configurable (DEBUG, INFO, WARN, ERROR).
5. Performance metrics SHOULD be collected for key user flows.

---

##### NFR-MNT-005: Build and Deployment

**Priority:** Medium

**Description:**
The build and deployment process shall be automated and reliable.

**Acceptance Criteria:**
1. The application SHALL support multiple build variants (dev, staging, prod).
2. Build configurations SHALL be externalized and not hardcoded.
3. Signing configurations SHALL be secure and not committed to version control.
4. Build process SHALL complete within 5 minutes on standard hardware.
5. ProGuard/R8 SHALL be enabled for release builds.

---

#### 3.2.7 Portability and Compatibility Requirements

##### NFR-PORT-001: Android Version Compatibility

**Priority:** Critical

**Description:**
The application shall be compatible with the target range of Android versions.

**Acceptance Criteria:**
1. The application SHALL support Android 10 (API 29) as minimum SDK.
2. The application SHALL target Android 14 (API 34) or latest stable.
3. The application SHALL be tested on Android 10, 11, 12, 13, and 14.
4. Deprecated APIs SHALL be handled with appropriate compatibility measures.
5. New features in later Android versions SHALL degrade gracefully on older versions.

---

##### NFR-PORT-002: Device Compatibility

**Priority:** High

**Description:**
The application shall function correctly across a variety of Android devices.

**Acceptance Criteria:**
1. The application SHALL support phones with screen sizes from 5" to 7".
2. The application SHALL support tablets (optional, with adaptive layout).
3. The application SHALL handle different screen densities (mdpi to xxxhdpi).
4. The application SHALL support both portrait and landscape orientations.
5. The application SHALL function on devices with minimum 2GB RAM.
6. The application SHALL be tested on popular device manufacturers (Samsung, Xiaomi, etc.).

---

##### NFR-PORT-003: Screen Adaptation

**Priority:** High

**Description:**
The application UI shall adapt to different screen sizes and orientations.

**Acceptance Criteria:**
1. Layouts SHALL be responsive and adapt to screen width.
2. Text SHALL scale appropriately on different screen sizes.
3. Touch targets SHALL remain accessible on all screen sizes.
4. The application SHALL handle orientation changes without data loss.
5. System UI elements (notch, navigation bar) SHALL be handled correctly.

---

#### 3.2.8 Data Requirements

##### NFR-DATA-001: Data Validation

**Priority:** High

**Description:**
All data entering the system shall be validated for integrity and correctness.

**Acceptance Criteria:**
1. Email addresses SHALL conform to RFC 5322 format.
2. Phone numbers SHALL conform to E.164 format with country code.
3. Prices SHALL be positive integers (KM currency, no decimals).
4. Dates SHALL be validated for logical consistency (end date after start date).
5. Text fields SHALL have defined minimum and maximum lengths.
6. Enumerated values SHALL be validated against allowed options.

---

##### NFR-DATA-002: Data Backup and Recovery

**Priority:** Medium

**Description:**
User data shall be protected against loss through appropriate backup mechanisms.

**Acceptance Criteria:**
1. All user data SHALL be stored in Supabase (cloud-based).
2. Supabase SHALL be configured with appropriate backup policies.
3. Point-in-time recovery SHOULD be available for database data.
4. User-generated content (photos) SHALL be stored redundantly.
5. Local device data loss SHALL NOT result in account or data loss.

---

##### NFR-DATA-003: Data Retention

**Priority:** Medium

**Description:**
Data shall be retained according to defined policies.

**Acceptance Criteria:**
1. User account data SHALL be retained as long as the account is active.
2. Completed job data SHALL be retained for historical reference.
3. Messages SHALL be retained for the lifetime of the conversation.
4. Deleted job listings SHALL be removed from the database.
5. Upon account deletion, user data SHALL be removed in compliance with privacy requirements.

---

##### NFR-DATA-004: Data Export

**Priority:** Low

**Description:**
Users shall be able to export their personal data.

**Acceptance Criteria:**
1. Users SHOULD be able to request an export of their personal data.
2. Exported data SHOULD include profile information, jobs, and applications.
3. Export format SHOULD be machine-readable (JSON or CSV).
4. Export requests SHOULD be fulfilled within a reasonable timeframe.

---

#### 3.2.9 Localization Requirements

##### NFR-LOC-001: Language Support

**Priority:** Medium

**Description:**
The application shall support the primary languages of the target market.

**Acceptance Criteria:**
1. The application SHALL support Bosnian/Croatian/Serbian (Latin script).
2. All user-facing strings SHALL be externalized in string resources.
3. The application SHOULD support English as a secondary language.
4. Date and time formats SHALL follow local conventions.
5. Number formats SHALL use appropriate separators for the locale.

---

##### NFR-LOC-002: Regional Formatting

**Priority:** Medium

**Description:**
The application shall use appropriate regional formats for the target market.

**Acceptance Criteria:**
1. Currency SHALL be displayed as KM (Convertible Mark).
2. Date format SHALL follow regional conventions (dd.MM.yyyy).
3. Time format SHALL support 24-hour format common in the region.
4. Address formats SHALL accommodate BiH address structure.
5. Phone numbers SHALL default to +387 country code.

---

##### NFR-LOC-003: Cultural Considerations

**Priority:** Low

**Description:**
The application shall be culturally appropriate for the target market.

**Acceptance Criteria:**
1. Icons and imagery SHALL be culturally neutral or appropriate.
2. Color choices SHALL consider cultural associations.
3. Job categories SHALL be relevant to the local market.
4. Location data SHALL accurately reflect BiH administrative structure.

---

### 3.2.10 Non-Functional Requirements Traceability Matrix

| Requirement ID | Category | Priority | Description |
|----------------|----------|----------|-------------|
| NFR-PERF-001 | Performance | High | Application Launch Time |
| NFR-PERF-002 | Performance | High | Screen Load Time |
| NFR-PERF-003 | Performance | High | API Response Time |
| NFR-PERF-004 | Performance | High | Real-Time Messaging Latency |
| NFR-PERF-005 | Performance | Medium | Memory Usage |
| NFR-PERF-006 | Performance | Medium | Battery Consumption |
| NFR-PERF-007 | Performance | Medium | Network Bandwidth |
| NFR-SEC-001 | Security | Critical | Authentication Security |
| NFR-SEC-002 | Security | Critical | Data Transmission Security |
| NFR-SEC-003 | Security | High | Data Storage Security |
| NFR-SEC-004 | Security | High | Input Validation |
| NFR-SEC-005 | Security | Critical | Authorization and Access Control |
| NFR-SEC-006 | Security | High | Privacy Protection |
| NFR-REL-001 | Reliability | Critical | Application Stability |
| NFR-REL-002 | Reliability | High | Error Handling |
| NFR-REL-003 | Reliability | Medium | Offline Behavior |
| NFR-REL-004 | Reliability | High | Backend Availability |
| NFR-REL-005 | Reliability | High | Data Consistency |
| NFR-USE-001 | Usability | High | User Interface Consistency |
| NFR-USE-002 | Usability | Medium | Accessibility |
| NFR-USE-003 | Usability | High | Intuitive Navigation |
| NFR-USE-004 | Usability | High | Feedback and Response |
| NFR-USE-005 | Usability | Medium | Learnability |
| NFR-USE-006 | Usability | High | Form Usability |
| NFR-SCA-001 | Scalability | Medium | User Base Scalability |
| NFR-SCA-002 | Scalability | Medium | Data Volume Scalability |
| NFR-SCA-003 | Scalability | Low | Geographic Scalability |
| NFR-MNT-001 | Maintainability | High | Code Quality |
| NFR-MNT-002 | Maintainability | High | Modular Architecture |
| NFR-MNT-003 | Maintainability | Medium | Dependency Management |
| NFR-MNT-004 | Maintainability | Medium | Logging and Monitoring |
| NFR-MNT-005 | Maintainability | Medium | Build and Deployment |
| NFR-PORT-001 | Portability | Critical | Android Version Compatibility |
| NFR-PORT-002 | Portability | High | Device Compatibility |
| NFR-PORT-003 | Portability | High | Screen Adaptation |
| NFR-DATA-001 | Data | High | Data Validation |
| NFR-DATA-002 | Data | Medium | Data Backup and Recovery |
| NFR-DATA-003 | Data | Medium | Data Retention |
| NFR-DATA-004 | Data | Low | Data Export |
| NFR-LOC-001 | Localization | Medium | Language Support |
| NFR-LOC-002 | Localization | Medium | Regional Formatting |
| NFR-LOC-003 | Localization | Low | Cultural Considerations |

---

### 3.3 Requirements Summary

#### 3.3.1 Total Requirements Count

| Category | Count | Critical | High | Medium | Low |
|----------|-------|----------|------|--------|-----|
| Functional Requirements | 39 | 8 | 22 | 7 | 2 |
| Non-Functional Requirements | 42 | 5 | 19 | 14 | 4 |
| **Total** | **81** | **13** | **41** | **21** | **6** |

#### 3.3.2 Requirements by Feature Area

| Feature Area | Functional | Non-Functional | Total |
|--------------|------------|----------------|-------|
| Authentication | 6 | 3 | 9 |
| Job Discovery | 5 | - | 5 |
| Job Management | 5 | - | 5 |
| Application Management | 6 | - | 6 |
| Messaging | 6 | 1 | 7 |
| Profile Management | 6 | - | 6 |
| Review and Rating | 3 | - | 3 |
| Notifications | 3 | - | 3 |
| Performance | - | 7 | 7 |
| Security | - | 6 | 6 |
| Reliability | - | 5 | 5 |
| Usability | - | 6 | 6 |
| Scalability | - | 3 | 3 |
| Maintainability | - | 5 | 5 |
| Portability | - | 3 | 3 |
| Data | - | 4 | 4 |
| Localization | - | 3 | 3 |

---

*End of Chapter 3 - Project Requirements*

---

## 4. Appendices

### 4.1 Database Schema

This section provides the complete database schema for the Poslic application. The schema is designed for MySQL and follows the naming conventions specified for this project.

#### 4.1.1 Entity-Relationship Overview

The Poslic database consists of seven primary tables that manage all application data:

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                        POSLIC DATABASE SCHEMA                                │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│    ┌──────────┐                                                              │
│    │  users   │◄─────────────────────────────────────────┐                  │
│    └────┬─────┘                                          │                  │
│         │                                                │                  │
│         │ 1:N                                            │                  │
│         ▼                                                │                  │
│    ┌──────────┐         ┌──────────────┐                │                  │
│    │   jobs   │◄────────│ applications │                │                  │
│    └────┬─────┘   N:1   └──────────────┘                │                  │
│         │                      ▲                         │                  │
│         │                      │ N:1                     │                  │
│         │                      │                         │                  │
│         │               ┌──────┴───────┐                │                  │
│         │               │    users     │────────────────┘                  │
│         │               └──────────────┘                                    │
│         │                                                                    │
│         │ 1:N                                                                │
│         ▼                                                                    │
│    ┌───────────────┐    1:N    ┌──────────┐                                 │
│    │ conversations │──────────►│ messages │                                 │
│    └───────────────┘           └──────────┘                                 │
│                                      │                                       │
│                                      │ N:1                                   │
│                                      ▼                                       │
│                               ┌──────────┐                                  │
│                               │  users   │                                  │
│                               └──────────┘                                  │
│                                                                              │
│    ┌──────────┐    N:1    ┌──────────┐                                      │
│    │ reviews  │──────────►│  users   │ (reviewee)                           │
│    │          │──────────►│  users   │ (reviewer)                           │
│    │          │──────────►│   jobs   │                                      │
│    └──────────┘           └──────────┘                                      │
│                                                                              │
│    ┌─────────────┐   N:1   ┌──────────┐                                     │
│    │ user_swipes │────────►│  users   │                                     │
│    │             │────────►│   jobs   │                                     │
│    └─────────────┘         └──────────┘                                     │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘
```

**Table Relationships Summary:**

| Parent Table | Child Table | Relationship | Foreign Key |
|--------------|-------------|--------------|-------------|
| users | jobs | 1:N | client_id |
| users | jobs | 1:N | assigned_to |
| users | applications | 1:N | applicant_id |
| jobs | applications | 1:N | job_id |
| jobs | conversations | 1:N | job_id |
| conversations | messages | 1:N | conversation_id |
| users | messages | 1:N | sender_id |
| users | reviews | 1:N | reviewee_id |
| users | reviews | 1:N | reviewer_id |
| jobs | reviews | 1:N | job_id |
| users | user_swipes | 1:N | user_id |
| jobs | user_swipes | 1:N | job_id |

---

#### 4.1.2 Database Creation Script (MySQL)

```sql
-- ============================================================================
-- POSLIC DATABASE CREATION SCRIPT
-- ============================================================================
-- Database: poslic_db
-- Version: 1.0
-- Date: January 13, 2026
-- Author: Selim Mesic
--
-- Naming Conventions:
--   - Table names: lowercase, plural, underscore-separated
--   - Column names: lowercase, singular, underscore-separated
--   - Primary keys: named 'id', auto-incremented
--   - Foreign keys: referenced_table_singular_id
-- ============================================================================

-- Create database
CREATE DATABASE IF NOT EXISTS poslic_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE poslic_db;

-- ============================================================================
-- TABLE: users
-- Description: Stores user account information and profile data
-- ============================================================================
CREATE TABLE users (
    id                      INT             AUTO_INCREMENT PRIMARY KEY,
    uid                     VARCHAR(128)    NOT NULL UNIQUE COMMENT 'External auth provider ID (Firebase/Supabase)',
    email                   VARCHAR(255)    NOT NULL UNIQUE,
    display_name            VARCHAR(100)    NOT NULL,
    first_name              VARCHAR(50)     NOT NULL,
    last_name               VARCHAR(50)     NOT NULL,
    phone                   VARCHAR(20)     NOT NULL,
    bio                     TEXT            DEFAULT NULL,
    address                 VARCHAR(255)    DEFAULT NULL,
    city                    VARCHAR(100)    DEFAULT NULL,
    region                  VARCHAR(100)    DEFAULT NULL,
    latitude                DECIMAL(10, 8)  DEFAULT NULL,
    longitude               DECIMAL(11, 8)  DEFAULT NULL,
    photo_url               VARCHAR(500)    DEFAULT NULL,
    client_rating           DECIMAL(3, 2)   DEFAULT 0.00 COMMENT 'Average rating as client (0-5)',
    tasker_rating           DECIMAL(3, 2)   DEFAULT 0.00 COMMENT 'Average rating as tasker (0-5)',
    client_review_count     INT             DEFAULT 0,
    tasker_review_count     INT             DEFAULT 0,
    job_created             INT             DEFAULT 0 COMMENT 'Total jobs created by user',
    completed_job           INT             DEFAULT 0 COMMENT 'Total jobs completed as tasker',
    email_verified          BOOLEAN         DEFAULT FALSE,
    phone_verified          BOOLEAN         DEFAULT FALSE,
    push_token              VARCHAR(255)    DEFAULT NULL COMMENT 'Firebase Cloud Messaging token',
    favorite_category       JSON            DEFAULT NULL COMMENT 'Array of preferred job categories',
    favorite_subcategory    JSON            DEFAULT NULL COMMENT 'Array of preferred job subcategories',
    created_at              TIMESTAMP       DEFAULT CURRENT_TIMESTAMP,
    updated_at              TIMESTAMP       DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    INDEX idx_user_email (email),
    INDEX idx_user_uid (uid),
    INDEX idx_user_location (city, region)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- TABLE: jobs
-- Description: Stores job listings posted by clients
-- ============================================================================
CREATE TABLE jobs (
    id                      INT             AUTO_INCREMENT PRIMARY KEY,
    client_id               INT             NOT NULL COMMENT 'User who created the job',
    client_name             VARCHAR(100)    NOT NULL COMMENT 'Cached client display name',
    client_rating           DECIMAL(3, 2)   DEFAULT NULL COMMENT 'Cached client rating at job creation',
    title                   VARCHAR(200)    NOT NULL,
    description             TEXT            NOT NULL,
    category                VARCHAR(50)     NOT NULL COMMENT 'Job category enum value',
    subcategory             VARCHAR(50)     DEFAULT NULL COMMENT 'Job subcategory enum value',
    price                   INT             NOT NULL COMMENT 'Offered price in KM (Convertible Mark)',
    agreed_price            INT             DEFAULT NULL COMMENT 'Final negotiated price',
    location_entity         VARCHAR(50)     DEFAULT NULL COMMENT 'BiH entity: FEDERATION, REPUBLIKA_SRPSKA, BRCKO_DISTRICT',
    location_canton         VARCHAR(100)    DEFAULT NULL COMMENT 'Canton (for Federation entity)',
    location_municipality   VARCHAR(100)    NOT NULL COMMENT 'Municipality name',
    timing                  VARCHAR(20)     DEFAULT 'flexible' COMMENT 'Job timing: one_day, period, flexible',
    selected_date           DATE            DEFAULT NULL COMMENT 'Specific date for one_day timing',
    start_date              DATE            DEFAULT NULL COMMENT 'Start date for period timing',
    end_date                DATE            DEFAULT NULL COMMENT 'End date for period timing',
    requirement             TEXT            DEFAULT NULL COMMENT 'Additional job requirements',
    status                  VARCHAR(20)     DEFAULT 'open' COMMENT 'Job status: open, assigned, in_progress, completed, paid',
    assigned_to             INT             DEFAULT NULL COMMENT 'Tasker assigned to the job',
    applicant_count         INT             DEFAULT 0 COMMENT 'Cached count of applications',
    created_at              TIMESTAMP       DEFAULT CURRENT_TIMESTAMP,
    updated_at              TIMESTAMP       DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_job_client
        FOREIGN KEY (client_id) REFERENCES users(id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_job_assigned
        FOREIGN KEY (assigned_to) REFERENCES users(id)
        ON DELETE SET NULL ON UPDATE CASCADE,

    INDEX idx_job_client (client_id),
    INDEX idx_job_status (status),
    INDEX idx_job_category (category, subcategory),
    INDEX idx_job_location (location_entity, location_canton, location_municipality),
    INDEX idx_job_created (created_at DESC),
    INDEX idx_job_assigned (assigned_to)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- TABLE: applications
-- Description: Stores job applications submitted by taskers
-- ============================================================================
CREATE TABLE applications (
    id                      INT             AUTO_INCREMENT PRIMARY KEY,
    applicant_id            INT             NOT NULL COMMENT 'User applying for the job',
    job_id                  INT             NOT NULL COMMENT 'Job being applied to',
    status                  VARCHAR(20)     DEFAULT 'pending' COMMENT 'Application status: pending, accepted, rejected, withdrawn',
    proposed_price          INT             DEFAULT NULL COMMENT 'Counter-offer price proposed by applicant',
    applied_at              TIMESTAMP       DEFAULT CURRENT_TIMESTAMP,
    updated_at              TIMESTAMP       DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_application_applicant
        FOREIGN KEY (applicant_id) REFERENCES users(id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_application_job
        FOREIGN KEY (job_id) REFERENCES jobs(id)
        ON DELETE CASCADE ON UPDATE CASCADE,

    UNIQUE INDEX idx_unique_application (applicant_id, job_id),
    INDEX idx_application_job (job_id),
    INDEX idx_application_status (status),
    INDEX idx_application_date (applied_at DESC)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- TABLE: conversations
-- Description: Stores messaging conversations between users about jobs
-- ============================================================================
CREATE TABLE conversations (
    id                      INT             AUTO_INCREMENT PRIMARY KEY,
    job_id                  INT             NOT NULL COMMENT 'Associated job',
    job_title               VARCHAR(200)    DEFAULT NULL COMMENT 'Cached job title',
    participant_id          JSON            NOT NULL COMMENT 'Array of participating user IDs',
    participant_info        JSON            DEFAULT NULL COMMENT 'Cached participant details (name, photo)',
    last_message            TEXT            DEFAULT NULL COMMENT 'Preview of last message',
    last_message_at         TIMESTAMP       DEFAULT NULL COMMENT 'Timestamp of last message',
    is_archived             BOOLEAN         DEFAULT FALSE,
    created_at              TIMESTAMP       DEFAULT CURRENT_TIMESTAMP,
    updated_at              TIMESTAMP       DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_conversation_job
        FOREIGN KEY (job_id) REFERENCES jobs(id)
        ON DELETE CASCADE ON UPDATE CASCADE,

    INDEX idx_conversation_job (job_id),
    INDEX idx_conversation_last_message (last_message_at DESC),
    INDEX idx_conversation_archived (is_archived)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- TABLE: messages
-- Description: Stores individual messages within conversations
-- ============================================================================
CREATE TABLE messages (
    id                      INT             AUTO_INCREMENT PRIMARY KEY,
    conversation_id         INT             NOT NULL COMMENT 'Parent conversation',
    sender_id               INT             NOT NULL COMMENT 'User who sent the message',
    type                    VARCHAR(20)     DEFAULT 'text' COMMENT 'Message type: text, offer, system',
    content                 TEXT            DEFAULT NULL COMMENT 'Message text content',
    offer_amount            DECIMAL(10, 2)  DEFAULT NULL COMMENT 'Price amount for offer type messages',
    offer_status            VARCHAR(20)     DEFAULT NULL COMMENT 'Offer status: pending, accepted, declined',
    is_read                 BOOLEAN         DEFAULT FALSE,
    created_at              TIMESTAMP       DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_message_conversation
        FOREIGN KEY (conversation_id) REFERENCES conversations(id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_message_sender
        FOREIGN KEY (sender_id) REFERENCES users(id)
        ON DELETE CASCADE ON UPDATE CASCADE,

    INDEX idx_message_conversation (conversation_id),
    INDEX idx_message_sender (sender_id),
    INDEX idx_message_created (created_at DESC),
    INDEX idx_message_unread (conversation_id, is_read)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- TABLE: reviews
-- Description: Stores user reviews and ratings after job completion
-- ============================================================================
CREATE TABLE reviews (
    id                      INT             AUTO_INCREMENT PRIMARY KEY,
    reviewee_id             INT             NOT NULL COMMENT 'User being reviewed',
    reviewer_id             INT             NOT NULL COMMENT 'User writing the review',
    reviewer_name           VARCHAR(100)    DEFAULT NULL COMMENT 'Cached reviewer display name',
    job_id                  INT             NOT NULL COMMENT 'Associated completed job',
    job_title               VARCHAR(200)    DEFAULT NULL COMMENT 'Cached job title',
    rating                  TINYINT         NOT NULL COMMENT 'Rating value (1-5 stars)',
    comment                 TEXT            DEFAULT NULL COMMENT 'Review text',
    role                    VARCHAR(20)     NOT NULL COMMENT 'Context: client (reviewed as employer) or tasker (reviewed as worker)',
    created_at              TIMESTAMP       DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_review_reviewee
        FOREIGN KEY (reviewee_id) REFERENCES users(id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_review_reviewer
        FOREIGN KEY (reviewer_id) REFERENCES users(id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_review_job
        FOREIGN KEY (job_id) REFERENCES jobs(id)
        ON DELETE CASCADE ON UPDATE CASCADE,

    CONSTRAINT chk_rating_range
        CHECK (rating >= 1 AND rating <= 5),

    UNIQUE INDEX idx_unique_review (reviewer_id, job_id, role),
    INDEX idx_review_reviewee (reviewee_id),
    INDEX idx_review_job (job_id),
    INDEX idx_review_role (role),
    INDEX idx_review_created (created_at DESC)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- TABLE: user_swipes
-- Description: Tracks user swipe interactions with job cards (Tinder-style UI)
-- ============================================================================
CREATE TABLE user_swipes (
    id                      INT             AUTO_INCREMENT PRIMARY KEY,
    user_id                 INT             NOT NULL COMMENT 'User who swiped',
    job_id                  INT             NOT NULL COMMENT 'Job that was swiped on',
    direction               VARCHAR(10)     NOT NULL COMMENT 'Swipe direction: left (skip) or right (interested)',
    swiped_at               TIMESTAMP       DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_swipe_user
        FOREIGN KEY (user_id) REFERENCES users(id)
        ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_swipe_job
        FOREIGN KEY (job_id) REFERENCES jobs(id)
        ON DELETE CASCADE ON UPDATE CASCADE,

    UNIQUE INDEX idx_unique_swipe (user_id, job_id),
    INDEX idx_swipe_user (user_id),
    INDEX idx_swipe_job (job_id),
    INDEX idx_swipe_direction (direction),
    INDEX idx_swipe_date (swiped_at DESC)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- ============================================================================
-- TRIGGERS: Automatic counter updates
-- ============================================================================

-- Trigger: Update applicant_count when application is inserted
DELIMITER //
CREATE TRIGGER trg_application_insert_count
AFTER INSERT ON applications
FOR EACH ROW
BEGIN
    UPDATE jobs
    SET applicant_count = applicant_count + 1
    WHERE id = NEW.job_id;
END//
DELIMITER ;

-- Trigger: Update applicant_count when application is deleted
DELIMITER //
CREATE TRIGGER trg_application_delete_count
AFTER DELETE ON applications
FOR EACH ROW
BEGIN
    UPDATE jobs
    SET applicant_count = applicant_count - 1
    WHERE id = OLD.job_id;
END//
DELIMITER ;

-- Trigger: Update job_created count when job is inserted
DELIMITER //
CREATE TRIGGER trg_job_insert_count
AFTER INSERT ON jobs
FOR EACH ROW
BEGIN
    UPDATE users
    SET job_created = job_created + 1
    WHERE id = NEW.client_id;
END//
DELIMITER ;

-- Trigger: Update completed_job and ratings when job status changes to 'completed'
DELIMITER //
CREATE TRIGGER trg_job_completed_update
AFTER UPDATE ON jobs
FOR EACH ROW
BEGIN
    IF NEW.status = 'completed' AND OLD.status != 'completed' AND NEW.assigned_to IS NOT NULL THEN
        UPDATE users
        SET completed_job = completed_job + 1
        WHERE id = NEW.assigned_to;
    END IF;
END//
DELIMITER ;

-- Trigger: Update user ratings when review is inserted
DELIMITER //
CREATE TRIGGER trg_review_insert_rating
AFTER INSERT ON reviews
FOR EACH ROW
BEGIN
    IF NEW.role = 'client' THEN
        UPDATE users
        SET client_rating = (
            SELECT AVG(rating) FROM reviews
            WHERE reviewee_id = NEW.reviewee_id AND role = 'client'
        ),
        client_review_count = client_review_count + 1
        WHERE id = NEW.reviewee_id;
    ELSE
        UPDATE users
        SET tasker_rating = (
            SELECT AVG(rating) FROM reviews
            WHERE reviewee_id = NEW.reviewee_id AND role = 'tasker'
        ),
        tasker_review_count = tasker_review_count + 1
        WHERE id = NEW.reviewee_id;
    END IF;
END//
DELIMITER ;

-- Trigger: Update last_message and last_message_at in conversation when message is inserted
DELIMITER //
CREATE TRIGGER trg_message_insert_update_conversation
AFTER INSERT ON messages
FOR EACH ROW
BEGIN
    UPDATE conversations
    SET last_message = LEFT(NEW.content, 100),
        last_message_at = NEW.created_at,
        updated_at = CURRENT_TIMESTAMP
    WHERE id = NEW.conversation_id;
END//
DELIMITER ;

-- ============================================================================
-- END OF DATABASE CREATION SCRIPT
-- ============================================================================
```

---

#### 4.1.3 Table Descriptions

##### 4.1.3.1 Users Table

The `users` table stores all registered user accounts and their profile information.

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | INT | PK, AUTO_INCREMENT | Unique user identifier |
| uid | VARCHAR(128) | NOT NULL, UNIQUE | External authentication provider ID |
| email | VARCHAR(255) | NOT NULL, UNIQUE | User email address |
| display_name | VARCHAR(100) | NOT NULL | Public display name |
| first_name | VARCHAR(50) | NOT NULL | User's first name |
| last_name | VARCHAR(50) | NOT NULL | User's last name |
| phone | VARCHAR(20) | NOT NULL | Phone number with country code |
| bio | TEXT | NULL | User biography/description |
| address | VARCHAR(255) | NULL | Street address |
| city | VARCHAR(100) | NULL | City name |
| region | VARCHAR(100) | NULL | Region/canton name |
| latitude | DECIMAL(10,8) | NULL | GPS latitude coordinate |
| longitude | DECIMAL(11,8) | NULL | GPS longitude coordinate |
| photo_url | VARCHAR(500) | NULL | Profile photo URL |
| client_rating | DECIMAL(3,2) | DEFAULT 0.00 | Average rating when acting as client |
| tasker_rating | DECIMAL(3,2) | DEFAULT 0.00 | Average rating when acting as tasker |
| client_review_count | INT | DEFAULT 0 | Total reviews received as client |
| tasker_review_count | INT | DEFAULT 0 | Total reviews received as tasker |
| job_created | INT | DEFAULT 0 | Total jobs posted |
| completed_job | INT | DEFAULT 0 | Total jobs completed as tasker |
| email_verified | BOOLEAN | DEFAULT FALSE | Email verification status |
| phone_verified | BOOLEAN | DEFAULT FALSE | Phone verification status |
| push_token | VARCHAR(255) | NULL | FCM push notification token |
| favorite_category | JSON | NULL | Preferred job categories array |
| favorite_subcategory | JSON | NULL | Preferred subcategories array |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Account creation timestamp |
| updated_at | TIMESTAMP | AUTO UPDATE | Last modification timestamp |

---

##### 4.1.3.2 Jobs Table

The `jobs` table stores all job listings posted by clients.

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | INT | PK, AUTO_INCREMENT | Unique job identifier |
| client_id | INT | FK → users(id) | Job poster user ID |
| client_name | VARCHAR(100) | NOT NULL | Cached client display name |
| client_rating | DECIMAL(3,2) | NULL | Client rating at job creation |
| title | VARCHAR(200) | NOT NULL | Job title/headline |
| description | TEXT | NOT NULL | Detailed job description |
| category | VARCHAR(50) | NOT NULL | Job category code |
| subcategory | VARCHAR(50) | NULL | Job subcategory code |
| price | INT | NOT NULL | Offered price in KM |
| agreed_price | INT | NULL | Final negotiated price |
| location_entity | VARCHAR(50) | NULL | BiH administrative entity |
| location_canton | VARCHAR(100) | NULL | Canton (Federation only) |
| location_municipality | VARCHAR(100) | NOT NULL | Municipality name |
| timing | VARCHAR(20) | DEFAULT 'flexible' | Timing preference |
| selected_date | DATE | NULL | Specific date (one_day timing) |
| start_date | DATE | NULL | Period start date |
| end_date | DATE | NULL | Period end date |
| requirement | TEXT | NULL | Additional requirements |
| status | VARCHAR(20) | DEFAULT 'open' | Current job status |
| assigned_to | INT | FK → users(id) | Assigned tasker user ID |
| applicant_count | INT | DEFAULT 0 | Total application count |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Job creation timestamp |
| updated_at | TIMESTAMP | AUTO UPDATE | Last modification timestamp |

**Job Status Values:**

| Status | Description |
|--------|-------------|
| open | Job is accepting applications |
| assigned | Tasker has been selected |
| in_progress | Work has started |
| completed | Work has been finished |
| paid | Payment has been processed |

**Job Category Values:**

| Category Code | Display Name |
|---------------|--------------|
| CLEANING | Cleaning Services |
| CONSTRUCTION | Construction & Building |
| REPAIRS | Repairs & Maintenance |
| MOVING | Moving & Transportation |
| DELIVERY | Delivery Services |
| GARDENING | Gardening & Landscaping |
| IT_TECH | IT & Technology |
| TUTORING | Tutoring & Education |
| CARE | Care Services |
| EVENTS | Events & Catering |
| OTHER | Other Services |

---

##### 4.1.3.3 Applications Table

The `applications` table tracks job applications submitted by taskers.

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | INT | PK, AUTO_INCREMENT | Unique application identifier |
| applicant_id | INT | FK → users(id) | Applying user ID |
| job_id | INT | FK → jobs(id) | Target job ID |
| status | VARCHAR(20) | DEFAULT 'pending' | Application status |
| proposed_price | INT | NULL | Counter-offer price |
| applied_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Application submission time |
| updated_at | TIMESTAMP | AUTO UPDATE | Last status change time |

**Application Status Values:**

| Status | Description |
|--------|-------------|
| pending | Awaiting client review |
| accepted | Application accepted by client |
| rejected | Application rejected by client |
| withdrawn | Application withdrawn by applicant |

---

##### 4.1.3.4 Conversations Table

The `conversations` table manages messaging threads between users.

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | INT | PK, AUTO_INCREMENT | Unique conversation identifier |
| job_id | INT | FK → jobs(id) | Related job ID |
| job_title | VARCHAR(200) | NULL | Cached job title |
| participant_id | JSON | NOT NULL | Array of user IDs [client, tasker] |
| participant_info | JSON | NULL | Cached user info {id: {name, photo}} |
| last_message | TEXT | NULL | Preview of most recent message |
| last_message_at | TIMESTAMP | NULL | Time of last message |
| is_archived | BOOLEAN | DEFAULT FALSE | Archive status |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Conversation start time |
| updated_at | TIMESTAMP | AUTO UPDATE | Last activity time |

---

##### 4.1.3.5 Messages Table

The `messages` table stores individual messages within conversations.

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | INT | PK, AUTO_INCREMENT | Unique message identifier |
| conversation_id | INT | FK → conversations(id) | Parent conversation ID |
| sender_id | INT | FK → users(id) | Sending user ID |
| type | VARCHAR(20) | DEFAULT 'text' | Message type |
| content | TEXT | NULL | Message text content |
| offer_amount | DECIMAL(10,2) | NULL | Price for offer messages |
| offer_status | VARCHAR(20) | NULL | Offer response status |
| is_read | BOOLEAN | DEFAULT FALSE | Read receipt status |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Message send time |

**Message Type Values:**

| Type | Description |
|------|-------------|
| text | Regular text message |
| offer | Price negotiation offer |
| system | System-generated notification |

**Offer Status Values:**

| Status | Description |
|--------|-------------|
| pending | Awaiting response |
| accepted | Offer accepted |
| declined | Offer declined |

---

##### 4.1.3.6 Reviews Table

The `reviews` table stores user ratings and reviews after job completion.

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | INT | PK, AUTO_INCREMENT | Unique review identifier |
| reviewee_id | INT | FK → users(id) | User being reviewed |
| reviewer_id | INT | FK → users(id) | User writing review |
| reviewer_name | VARCHAR(100) | NULL | Cached reviewer name |
| job_id | INT | FK → jobs(id) | Associated job ID |
| job_title | VARCHAR(200) | NULL | Cached job title |
| rating | TINYINT | NOT NULL, CHECK(1-5) | Star rating (1-5) |
| comment | TEXT | NULL | Review text content |
| role | VARCHAR(20) | NOT NULL | Review context (client/tasker) |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Review submission time |

**Role Values:**

| Role | Description |
|------|-------------|
| client | Review received when user acted as job poster/employer |
| tasker | Review received when user acted as service provider/worker |

---

##### 4.1.3.7 User Swipes Table

The `user_swipes` table tracks swipe interactions in the Tinder-style job discovery interface.

| Column | Type | Constraints | Description |
|--------|------|-------------|-------------|
| id | INT | PK, AUTO_INCREMENT | Unique swipe identifier |
| user_id | INT | FK → users(id) | Swiping user ID |
| job_id | INT | FK → jobs(id) | Swiped job ID |
| direction | VARCHAR(10) | NOT NULL | Swipe direction |
| swiped_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Swipe timestamp |

**Direction Values:**

| Direction | Description |
|-----------|-------------|
| left | Not interested (skip) |
| right | Interested (potential application) |

---

### 4.2 Enumeration Reference

#### 4.2.1 Job Categories and Subcategories

| Category | Subcategories |
|----------|---------------|
| CLEANING | Home Cleaning, Office Cleaning, Window Cleaning, Deep Cleaning, Post-Construction Cleaning |
| CONSTRUCTION | General Construction, Painting, Flooring, Roofing, Tiling, Plastering |
| REPAIRS | Plumbing, Electrical, Appliance Repair, Furniture Repair, HVAC |
| MOVING | Local Moving, Long Distance, Furniture Assembly, Packing Services |
| DELIVERY | Package Delivery, Grocery Delivery, Food Delivery, Courier Services |
| GARDENING | Lawn Care, Tree Trimming, Landscaping, Garden Maintenance, Snow Removal |
| IT_TECH | Computer Repair, Network Setup, Software Installation, Smart Home Setup |
| TUTORING | Academic Tutoring, Language Learning, Music Lessons, Sports Coaching |
| CARE | Child Care, Elder Care, Pet Care, House Sitting |
| EVENTS | Catering, Event Planning, Photography, DJ Services, Decoration |
| OTHER | General Labor, Handyman, Custom Tasks |

#### 4.2.2 BiH Administrative Divisions

| Entity | Cantons/Regions |
|--------|-----------------|
| FEDERATION | Una-Sana, Posavina, Tuzla, Zenica-Doboj, Bosnian Podrinje, Central Bosnia, Herzegovina-Neretva, West Herzegovina, Sarajevo, Canton 10 |
| REPUBLIKA_SRPSKA | Banja Luka Region, Bijeljina Region, Doboj Region, Istočno Sarajevo Region, Prijedor Region, Trebinje Region, Zvornik Region |
| BRCKO_DISTRICT | Brčko (Single administrative unit) |

---

### 4.3 Design Patterns

This section documents the software design patterns employed in the Poslic application. Design patterns are reusable solutions to commonly occurring problems in software design. They represent best practices evolved over time by experienced software developers and provide a shared vocabulary for discussing architectural decisions.

The Poslic application utilizes two fundamental design patterns to ensure code maintainability, resource efficiency, and developer convenience: the **Builder Pattern** for object construction and the **Singleton Pattern** for database connection management.

---

#### 4.3.1 Builder Pattern

##### 4.3.1.1 Pattern Overview

The **Builder Pattern** is a creational design pattern that provides a flexible solution for constructing complex objects. It separates the construction of an object from its representation, allowing the same construction process to create different representations. This pattern is particularly useful when an object requires numerous parameters, some of which may be optional.

##### 4.3.1.2 Pattern Definition

The Builder Pattern belongs to the **Gang of Four (GoF)** creational patterns. It addresses the problem of creating objects that require many constructor parameters, often referred to as the "telescoping constructor" anti-pattern. Instead of using multiple constructors with different parameter combinations, the Builder Pattern provides a step-by-step approach to object construction.

**Key Components:**

| Component | Description |
|-----------|-------------|
| **Product** | The complex object being constructed (e.g., `Job`, `User`, `Message`) |
| **Builder** | An interface or abstract class defining the construction steps |
| **Concrete Builder** | Implements the Builder interface and provides specific implementations for construction steps |
| **Director** | (Optional) Orchestrates the construction process using the Builder interface |

**UML Structure:**

```
┌─────────────────────────────────────────────────────────────────┐
│                        BUILDER PATTERN                          │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│  ┌─────────────┐         ┌─────────────────────────────────┐   │
│  │   Client    │────────►│           Builder               │   │
│  └─────────────┘         │  <<interface>>                  │   │
│                          ├─────────────────────────────────┤   │
│                          │ + setPartA()                    │   │
│                          │ + setPartB()                    │   │
│                          │ + setPartC()                    │   │
│                          │ + build(): Product              │   │
│                          └──────────────┬──────────────────┘   │
│                                         │                       │
│                                         │ implements            │
│                                         ▼                       │
│                          ┌─────────────────────────────────┐   │
│                          │      ConcreteBuilder            │   │
│                          ├─────────────────────────────────┤   │
│                          │ - partA: TypeA                  │   │
│                          │ - partB: TypeB                  │   │
│                          │ - partC: TypeC                  │   │
│                          ├─────────────────────────────────┤   │
│                          │ + setPartA(): Builder           │   │
│                          │ + setPartB(): Builder           │   │
│                          │ + setPartC(): Builder           │   │
│                          │ + build(): Product              │   │
│                          └──────────────┬──────────────────┘   │
│                                         │                       │
│                                         │ creates               │
│                                         ▼                       │
│                          ┌─────────────────────────────────┐   │
│                          │          Product                │   │
│                          ├─────────────────────────────────┤   │
│                          │ - partA: TypeA                  │   │
│                          │ - partB: TypeB                  │   │
│                          │ - partC: TypeC                  │   │
│                          └─────────────────────────────────┘   │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
```

##### 4.3.1.3 Rationale for Use in Poslic

The Builder Pattern is employed in the Poslic application for the following reasons:

**1. Complex Object Construction**

The Poslic application contains several domain objects with numerous attributes, many of which are optional. For example:

| Object | Total Attributes | Required | Optional |
|--------|------------------|----------|----------|
| Job | 20+ | 7 | 13+ |
| User | 25+ | 6 | 19+ |
| Message | 9 | 4 | 5 |
| Review | 10 | 5 | 5 |

Without the Builder Pattern, constructors for these objects would become unwieldy and error-prone.

**2. Improved Code Readability**

The Builder Pattern enables fluent, self-documenting code that clearly expresses which properties are being set:

```
Traditional Constructor (Problematic):
────────────────────────────────────────
Job job = new Job(
    clientId,           // What is this?
    "Title",
    "Description",
    "CLEANING",
    null,               // What is null?
    150,
    null,               // Another null?
    "FEDERATION",
    "Sarajevo",
    "Centar",
    "flexible",
    null,               // More nulls...
    null,
    null,
    null,
    "open",
    null
);

Builder Pattern (Clear and Readable):
────────────────────────────────────────
Job job = Job.Builder()
    .clientId(currentUser.id)
    .title("House Cleaning Needed")
    .description("Deep cleaning for 3-bedroom apartment")
    .category(JobCategory.CLEANING)
    .price(150)
    .locationEntity(BiHEntity.FEDERATION)
    .locationCanton("Sarajevo")
    .locationMunicipality("Centar")
    .timing(JobTiming.FLEXIBLE)
    .build();
```

**3. Immutability Support**

The Builder Pattern facilitates the creation of immutable objects. Once constructed, the object's state cannot be modified, which is particularly important in a multi-threaded Android environment where concurrent access to shared data must be handled safely.

**4. Validation During Construction**

The `build()` method can perform validation to ensure all required fields are set and that the object is in a valid state before creation:

- Verify required fields are not null
- Validate business rules (e.g., end date must be after start date)
- Ensure enum values are valid
- Check referential integrity

**5. Default Values**

The Builder Pattern allows sensible default values to be applied automatically, reducing boilerplate code and potential errors:

| Field | Default Value |
|-------|---------------|
| status | "open" |
| timing | "flexible" |
| is_read | false |
| is_archived | false |
| rating | 0.0 |
| review_count | 0 |

##### 4.3.1.4 Application in Poslic

The Builder Pattern is applied to the following domain objects in the Poslic application:

| Domain Object | Builder Usage | Key Benefits |
|---------------|---------------|--------------|
| **Job** | Job creation form with many optional fields | Handles 20+ attributes with clear syntax |
| **User** | User profile construction during registration | Manages optional profile fields |
| **Message** | Message creation with different types (text, offer, system) | Handles conditional fields based on message type |
| **Conversation** | Conversation initialization between users | Manages participant info and caching |
| **Review** | Review submission after job completion | Validates rating range and required context |
| **Application** | Job application submission | Handles optional proposed price |

---

#### 4.3.2 Singleton Pattern

##### 4.3.2.1 Pattern Overview

The **Singleton Pattern** is a creational design pattern that ensures a class has only one instance and provides a global point of access to that instance. This pattern is particularly useful when exactly one object is needed to coordinate actions across the system, such as managing database connections, configuration settings, or logging services.

##### 4.3.2.2 Pattern Definition

The Singleton Pattern is one of the simplest yet most misused design patterns. When implemented correctly, it provides controlled access to a sole instance while preventing the creation of additional instances. The pattern is especially valuable for managing expensive resources that should be shared across the application.

**Key Components:**

| Component | Description |
|-----------|-------------|
| **Singleton Class** | The class that restricts instantiation and holds the single instance |
| **Private Constructor** | Prevents external instantiation of the class |
| **Static Instance** | Holds the single instance of the class |
| **Static Access Method** | Provides global access to the instance (typically `getInstance()`) |

**UML Structure:**

```
┌─────────────────────────────────────────────────────────────────┐
│                       SINGLETON PATTERN                         │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│  ┌─────────────────────────────────────────────────────────┐   │
│  │                    Singleton                             │   │
│  ├─────────────────────────────────────────────────────────┤   │
│  │ - instance: Singleton          [static, single instance]│   │
│  │ - connection: DatabaseConnection                        │   │
│  │ - connectionPool: List<Connection>                      │   │
│  ├─────────────────────────────────────────────────────────┤   │
│  │ - Singleton()                  [private constructor]    │   │
│  │ + getInstance(): Singleton     [static access method]   │   │
│  │ + getConnection(): Connection                           │   │
│  │ + executeQuery(sql): Result                             │   │
│  │ + closeConnection(): void                               │   │
│  └─────────────────────────────────────────────────────────┘   │
│                              │                                  │
│                              │ uses                             │
│                              ▼                                  │
│  ┌─────────────┐    ┌─────────────┐    ┌─────────────┐        │
│  │   Client A  │    │   Client B  │    │   Client C  │        │
│  └──────┬──────┘    └──────┬──────┘    └──────┬──────┘        │
│         │                  │                  │                 │
│         └──────────────────┼──────────────────┘                 │
│                            │                                    │
│                            ▼                                    │
│              ┌─────────────────────────┐                       │
│              │   Same Instance Used    │                       │
│              │   by All Clients        │                       │
│              └─────────────────────────┘                       │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
```

**Singleton Lifecycle:**

```
┌─────────────────────────────────────────────────────────────────┐
│                    SINGLETON LIFECYCLE                          │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│   ┌──────────────────────────────────────────────────────┐     │
│   │ First Call to getInstance()                          │     │
│   └────────────────────────┬─────────────────────────────┘     │
│                            │                                    │
│                            ▼                                    │
│   ┌──────────────────────────────────────────────────────┐     │
│   │ Check: Is instance == null?                          │     │
│   └────────────────────────┬─────────────────────────────┘     │
│                            │                                    │
│              ┌─────────────┴─────────────┐                     │
│              │                           │                      │
│         YES  ▼                      NO   ▼                      │
│   ┌─────────────────────┐    ┌─────────────────────┐           │
│   │ Create new instance │    │ Return existing     │           │
│   │ (lazy initialization)│    │ instance           │           │
│   └──────────┬──────────┘    └─────────────────────┘           │
│              │                           ▲                      │
│              │                           │                      │
│              ▼                           │                      │
│   ┌─────────────────────┐                │                      │
│   │ Store in static     │                │                      │
│   │ instance variable   ├────────────────┘                      │
│   └─────────────────────┘                                       │
│                                                                 │
│   ┌──────────────────────────────────────────────────────┐     │
│   │ Subsequent Calls: Always return same instance        │     │
│   └──────────────────────────────────────────────────────┘     │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
```

##### 4.3.2.3 Rationale for Use in Poslic

The Singleton Pattern is employed for the database connection in the Poslic application for the following critical reasons:

**1. Resource Efficiency**

Database connections are expensive resources. Each connection requires:

| Resource | Impact |
|----------|--------|
| Network socket | Limited by OS file descriptor limits |
| Memory allocation | Connection buffers, result set caching |
| Authentication overhead | Credential verification, SSL handshake |
| Server-side resources | Connection slot, session memory |

Creating multiple database connections unnecessarily would waste these resources and potentially exhaust connection limits.

**2. Connection Limit Management**

Database servers, including Supabase/PostgreSQL, impose connection limits:

| Supabase Plan | Connection Limit |
|---------------|------------------|
| Free Tier | 50 connections |
| Pro | 100 connections |
| Enterprise | Custom |

A mobile application with many users creating individual connections could quickly exhaust these limits. The Singleton Pattern ensures efficient connection reuse.

**3. Consistency and State Management**

A single database connection instance ensures:

- **Transaction consistency**: All operations within a transaction use the same connection
- **Connection state**: Authentication state, prepared statements, and session variables remain consistent
- **Caching**: Query results and metadata can be cached at the connection level

**4. Thread Safety**

In the Android environment, multiple threads (UI thread, background workers, coroutines) may need database access simultaneously. The Singleton Pattern, when properly implemented with synchronization, ensures thread-safe access to the database connection:

```
┌─────────────────────────────────────────────────────────────────┐
│                THREAD-SAFE DATABASE ACCESS                      │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│   ┌─────────────┐  ┌─────────────┐  ┌─────────────┐            │
│   │  UI Thread  │  │ IO Thread   │  │  Worker     │            │
│   └──────┬──────┘  └──────┬──────┘  └──────┬──────┘            │
│          │                │                │                    │
│          └────────────────┼────────────────┘                    │
│                           │                                     │
│                           ▼                                     │
│          ┌────────────────────────────────┐                    │
│          │     Synchronized Access        │                    │
│          │     (Thread-Safe Singleton)    │                    │
│          └────────────────┬───────────────┘                    │
│                           │                                     │
│                           ▼                                     │
│          ┌────────────────────────────────┐                    │
│          │   Single Database Connection   │                    │
│          │        (Supabase Client)       │                    │
│          └────────────────────────────────┘                    │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
```

**5. Centralized Configuration**

The Singleton Pattern provides a central point for database configuration management:

| Configuration Aspect | Centralized Benefit |
|---------------------|---------------------|
| Connection URL | Single point of configuration |
| API Keys | Secure, single storage location |
| Timeout settings | Consistent across all database operations |
| Retry policies | Uniform error handling |
| Logging | Centralized query logging |

**6. Lifecycle Management**

Android applications have complex lifecycles. The Singleton Pattern ensures proper database connection management:

- **Application startup**: Connection initialized once
- **Activity transitions**: Connection persists across activities
- **Background/foreground**: Connection state maintained
- **Application termination**: Single point for cleanup

##### 4.3.2.4 Application in Poslic

The Singleton Pattern is specifically applied to the database connection layer in the Poslic application:

**Primary Implementation: Supabase Client Singleton**

| Aspect | Implementation |
|--------|----------------|
| **Class** | `SupabaseClientProvider` |
| **Instance Type** | Supabase Client with Postgrest, Auth, Realtime, Storage |
| **Initialization** | Lazy initialization on first access |
| **Thread Safety** | Kotlin `object` declaration (inherently thread-safe) |
| **Scope** | Application-wide singleton |

**Singleton Responsibilities:**

| Responsibility | Description |
|----------------|-------------|
| **Authentication** | Manages Supabase Auth session for all requests |
| **Database Queries** | Provides Postgrest client for CRUD operations |
| **Real-time Subscriptions** | Manages WebSocket connections for live updates |
| **File Storage** | Handles profile photo and attachment uploads |
| **Connection Pooling** | Internally managed by Supabase client |

**Benefits Realized:**

| Benefit | Measurement |
|---------|-------------|
| Reduced connection overhead | Single connection vs. per-operation |
| Memory efficiency | ~60% reduction in database-related memory |
| Consistent authentication | Single auth state across all features |
| Simplified error handling | Centralized connection error management |
| Easier testing | Single mock point for database operations |

---

#### 4.3.3 Design Pattern Summary

| Pattern | Type | Primary Use Case | Key Benefit |
|---------|------|------------------|-------------|
| **Builder** | Creational | Complex object construction (Job, User, Message) | Readable, maintainable object creation with validation |
| **Singleton** | Creational | Database connection management | Resource efficiency and consistent state |

**Pattern Interaction:**

```
┌─────────────────────────────────────────────────────────────────┐
│              DESIGN PATTERN INTERACTION IN POSLIC               │
├─────────────────────────────────────────────────────────────────┤
│                                                                 │
│   User Action                                                   │
│       │                                                         │
│       ▼                                                         │
│   ┌─────────────────────────────────────────┐                  │
│   │         BUILDER PATTERN                  │                  │
│   │   Creates domain objects (Job, User)     │                  │
│   └────────────────────┬────────────────────┘                  │
│                        │                                        │
│                        │ Object ready for persistence           │
│                        ▼                                        │
│   ┌─────────────────────────────────────────┐                  │
│   │        SINGLETON PATTERN                 │                  │
│   │   Database Connection (Supabase Client)  │                  │
│   └────────────────────┬────────────────────┘                  │
│                        │                                        │
│                        │ CRUD operations                        │
│                        ▼                                        │
│   ┌─────────────────────────────────────────┐                  │
│   │           DATABASE                       │                  │
│   │   (Supabase PostgreSQL)                  │                  │
│   └─────────────────────────────────────────┘                  │
│                                                                 │
└─────────────────────────────────────────────────────────────────┘
```

These design patterns work together to provide a robust, maintainable, and efficient architecture for the Poslic application. The Builder Pattern ensures that complex domain objects are constructed correctly and readably, while the Singleton Pattern guarantees efficient and consistent database access across the entire application.

---

### 4.4 Unit Test Cases

This section documents the unit test cases for the Poslic application. Unit tests verify that individual components of the application function correctly in isolation. Each test case is designed to validate a specific behavior or requirement of the system.

#### Test Case Documentation Format

Each test case follows a standardized format:

| Field | Description |
|-------|-------------|
| **Test ID** | Unique identifier for the test case |
| **Test Name** | Descriptive name of the test |
| **Description** | Brief explanation of what the test verifies |
| **Preconditions** | Required state before test execution |
| **Input** | Test data or parameters |
| **Expected Result** | The anticipated outcome of the test |
| **Priority** | Test importance (Critical, High, Medium, Low) |

---

#### 4.4.1 Authentication Test Cases

##### TC-AUTH-001: Successful User Registration

| Field | Value |
|-------|-------|
| **Test ID** | TC-AUTH-001 |
| **Test Name** | Successful User Registration |
| **Description** | Verify that a new user can successfully register with valid credentials |
| **Preconditions** | User is not registered in the system; Email is not already in use |
| **Input** | Email: "test@example.com", Password: "SecurePass123!", First Name: "John", Last Name: "Doe", Phone: "+38761234567" |
| **Expected Result** | User account is created successfully; User receives verification email; User object is returned with correct data |
| **Priority** | Critical |

##### TC-AUTH-002: Registration with Invalid Email Format

| Field | Value |
|-------|-------|
| **Test ID** | TC-AUTH-002 |
| **Test Name** | Registration with Invalid Email Format |
| **Description** | Verify that registration fails when email format is invalid |
| **Preconditions** | None |
| **Input** | Email: "invalid-email", Password: "SecurePass123!", First Name: "John", Last Name: "Doe" |
| **Expected Result** | Registration fails; Error message indicates invalid email format; No user account is created |
| **Priority** | High |

##### TC-AUTH-003: Registration with Weak Password

| Field | Value |
|-------|-------|
| **Test ID** | TC-AUTH-003 |
| **Test Name** | Registration with Weak Password |
| **Description** | Verify that registration fails when password does not meet security requirements |
| **Preconditions** | None |
| **Input** | Email: "test@example.com", Password: "123", First Name: "John", Last Name: "Doe" |
| **Expected Result** | Registration fails; Error message indicates password requirements; No user account is created |
| **Priority** | High |

##### TC-AUTH-004: Registration with Existing Email

| Field | Value |
|-------|-------|
| **Test ID** | TC-AUTH-004 |
| **Test Name** | Registration with Existing Email |
| **Description** | Verify that registration fails when email is already registered |
| **Preconditions** | User with email "existing@example.com" already exists in database |
| **Input** | Email: "existing@example.com", Password: "SecurePass123!", First Name: "Jane", Last Name: "Doe" |
| **Expected Result** | Registration fails; Error message indicates email already in use; No duplicate account is created |
| **Priority** | High |

##### TC-AUTH-005: Successful User Login

| Field | Value |
|-------|-------|
| **Test ID** | TC-AUTH-005 |
| **Test Name** | Successful User Login |
| **Description** | Verify that a registered user can successfully log in with correct credentials |
| **Preconditions** | User account exists with email "test@example.com" and password "SecurePass123!" |
| **Input** | Email: "test@example.com", Password: "SecurePass123!" |
| **Expected Result** | Login succeeds; Authentication token is returned; User session is established |
| **Priority** | Critical |

##### TC-AUTH-006: Login with Incorrect Password

| Field | Value |
|-------|-------|
| **Test ID** | TC-AUTH-006 |
| **Test Name** | Login with Incorrect Password |
| **Description** | Verify that login fails when password is incorrect |
| **Preconditions** | User account exists with email "test@example.com" |
| **Input** | Email: "test@example.com", Password: "WrongPassword123!" |
| **Expected Result** | Login fails; Error message indicates invalid credentials; No session is created |
| **Priority** | Critical |

##### TC-AUTH-007: Login with Non-Existent Account

| Field | Value |
|-------|-------|
| **Test ID** | TC-AUTH-007 |
| **Test Name** | Login with Non-Existent Account |
| **Description** | Verify that login fails when account does not exist |
| **Preconditions** | No user account exists with the provided email |
| **Input** | Email: "nonexistent@example.com", Password: "AnyPassword123!" |
| **Expected Result** | Login fails; Error message indicates account not found; No session is created |
| **Priority** | High |

##### TC-AUTH-008: Successful User Logout

| Field | Value |
|-------|-------|
| **Test ID** | TC-AUTH-008 |
| **Test Name** | Successful User Logout |
| **Description** | Verify that a logged-in user can successfully log out |
| **Preconditions** | User is currently logged in with active session |
| **Input** | Logout action triggered |
| **Expected Result** | Session is terminated; Authentication tokens are cleared; User is redirected to login screen |
| **Priority** | High |

##### TC-AUTH-009: Password Reset Request

| Field | Value |
|-------|-------|
| **Test ID** | TC-AUTH-009 |
| **Test Name** | Password Reset Request |
| **Description** | Verify that a user can request a password reset |
| **Preconditions** | User account exists with email "test@example.com" |
| **Input** | Email: "test@example.com" |
| **Expected Result** | Password reset email is sent; Success message is displayed; Reset token is generated |
| **Priority** | Medium |

##### TC-AUTH-010: Registration with Empty Required Fields

| Field | Value |
|-------|-------|
| **Test ID** | TC-AUTH-010 |
| **Test Name** | Registration with Empty Required Fields |
| **Description** | Verify that registration fails when required fields are empty |
| **Preconditions** | None |
| **Input** | Email: "", Password: "", First Name: "", Last Name: "" |
| **Expected Result** | Registration fails; Validation errors for each empty field; No user account is created |
| **Priority** | High |

---

#### 4.4.2 Job Management Test Cases

##### TC-JOB-001: Successful Job Creation

| Field | Value |
|-------|-------|
| **Test ID** | TC-JOB-001 |
| **Test Name** | Successful Job Creation |
| **Description** | Verify that a user can successfully create a new job posting |
| **Preconditions** | User is logged in and authenticated |
| **Input** | Title: "House Cleaning", Description: "Deep cleaning needed", Category: CLEANING, Price: 100, Municipality: "Centar" |
| **Expected Result** | Job is created successfully; Job appears in user's posted jobs; Job ID is returned |
| **Priority** | Critical |

##### TC-JOB-002: Job Creation with Missing Required Fields

| Field | Value |
|-------|-------|
| **Test ID** | TC-JOB-002 |
| **Test Name** | Job Creation with Missing Required Fields |
| **Description** | Verify that job creation fails when required fields are missing |
| **Preconditions** | User is logged in |
| **Input** | Title: "", Description: "Some description", Category: null, Price: 0 |
| **Expected Result** | Job creation fails; Validation errors indicate missing fields; No job is created |
| **Priority** | High |

##### TC-JOB-003: Job Creation with Invalid Price

| Field | Value |
|-------|-------|
| **Test ID** | TC-JOB-003 |
| **Test Name** | Job Creation with Invalid Price |
| **Description** | Verify that job creation fails when price is negative or zero |
| **Preconditions** | User is logged in |
| **Input** | Title: "Valid Title", Description: "Valid description", Category: CLEANING, Price: -50 |
| **Expected Result** | Job creation fails; Error indicates price must be positive; No job is created |
| **Priority** | High |

##### TC-JOB-004: Successful Job Update

| Field | Value |
|-------|-------|
| **Test ID** | TC-JOB-004 |
| **Test Name** | Successful Job Update |
| **Description** | Verify that job owner can successfully update job details |
| **Preconditions** | User is logged in; User owns job with ID "job123"; Job status is "open" |
| **Input** | Job ID: "job123", Updated Title: "Updated House Cleaning", Updated Price: 120 |
| **Expected Result** | Job is updated successfully; Changes are persisted; Updated job data is returned |
| **Priority** | High |

##### TC-JOB-005: Job Update by Non-Owner

| Field | Value |
|-------|-------|
| **Test ID** | TC-JOB-005 |
| **Test Name** | Job Update by Non-Owner |
| **Description** | Verify that a user cannot update a job they do not own |
| **Preconditions** | User A is logged in; Job "job123" is owned by User B |
| **Input** | Job ID: "job123", Updated Title: "Unauthorized Update" |
| **Expected Result** | Update fails; Authorization error is returned; Job remains unchanged |
| **Priority** | Critical |

##### TC-JOB-006: Successful Job Deletion

| Field | Value |
|-------|-------|
| **Test ID** | TC-JOB-006 |
| **Test Name** | Successful Job Deletion |
| **Description** | Verify that job owner can delete their job posting |
| **Preconditions** | User is logged in; User owns job with ID "job123"; Job status is "open" |
| **Input** | Job ID: "job123" |
| **Expected Result** | Job is deleted successfully; Job no longer appears in listings; Associated applications are removed |
| **Priority** | High |

##### TC-JOB-007: Job Status Transition to Assigned

| Field | Value |
|-------|-------|
| **Test ID** | TC-JOB-007 |
| **Test Name** | Job Status Transition to Assigned |
| **Description** | Verify that job status correctly transitions when tasker is assigned |
| **Preconditions** | Job exists with status "open"; Application from tasker is accepted |
| **Input** | Job ID: "job123", Assigned Tasker ID: "user456" |
| **Expected Result** | Job status changes to "assigned"; assigned_to field is populated; Other applications are rejected |
| **Priority** | Critical |

##### TC-JOB-008: Job Status Transition to Completed

| Field | Value |
|-------|-------|
| **Test ID** | TC-JOB-008 |
| **Test Name** | Job Status Transition to Completed |
| **Description** | Verify that job status correctly transitions to completed |
| **Preconditions** | Job exists with status "in_progress" |
| **Input** | Job ID: "job123", New Status: "completed" |
| **Expected Result** | Job status changes to "completed"; Completion timestamp is recorded; Review prompts are triggered |
| **Priority** | High |

##### TC-JOB-009: Job Creation with Date Range

| Field | Value |
|-------|-------|
| **Test ID** | TC-JOB-009 |
| **Test Name** | Job Creation with Date Range |
| **Description** | Verify that job can be created with valid date range for period timing |
| **Preconditions** | User is logged in |
| **Input** | Title: "Weekly Cleaning", Timing: "period", Start Date: "2026-02-01", End Date: "2026-02-28" |
| **Expected Result** | Job is created with correct date range; Timing is set to "period"; Dates are persisted |
| **Priority** | Medium |

##### TC-JOB-010: Job Creation with Invalid Date Range

| Field | Value |
|-------|-------|
| **Test ID** | TC-JOB-010 |
| **Test Name** | Job Creation with Invalid Date Range |
| **Description** | Verify that job creation fails when end date is before start date |
| **Preconditions** | User is logged in |
| **Input** | Title: "Invalid Dates Job", Timing: "period", Start Date: "2026-02-28", End Date: "2026-02-01" |
| **Expected Result** | Job creation fails; Error indicates end date must be after start date; No job is created |
| **Priority** | Medium |

---

#### 4.4.3 Application Management Test Cases

##### TC-APP-001: Successful Job Application

| Field | Value |
|-------|-------|
| **Test ID** | TC-APP-001 |
| **Test Name** | Successful Job Application |
| **Description** | Verify that a user can successfully apply to an open job |
| **Preconditions** | User is logged in; Job exists with status "open"; User has not already applied |
| **Input** | Job ID: "job123", Applicant ID: "user456" |
| **Expected Result** | Application is created with status "pending"; Application appears in user's applications; Job applicant count increases |
| **Priority** | Critical |

##### TC-APP-002: Duplicate Application Prevention

| Field | Value |
|-------|-------|
| **Test ID** | TC-APP-002 |
| **Test Name** | Duplicate Application Prevention |
| **Description** | Verify that a user cannot apply to the same job twice |
| **Preconditions** | User is logged in; User has already applied to job "job123" |
| **Input** | Job ID: "job123", Applicant ID: "user456" |
| **Expected Result** | Application fails; Error indicates already applied; No duplicate application is created |
| **Priority** | High |

##### TC-APP-003: Application to Own Job Prevention

| Field | Value |
|-------|-------|
| **Test ID** | TC-APP-003 |
| **Test Name** | Application to Own Job Prevention |
| **Description** | Verify that a user cannot apply to their own job posting |
| **Preconditions** | User is logged in; User owns job "job123" |
| **Input** | Job ID: "job123", Applicant ID: (same as job owner) |
| **Expected Result** | Application fails; Error indicates cannot apply to own job; No application is created |
| **Priority** | High |

##### TC-APP-004: Application with Proposed Price

| Field | Value |
|-------|-------|
| **Test ID** | TC-APP-004 |
| **Test Name** | Application with Proposed Price |
| **Description** | Verify that applicant can submit counter-offer price with application |
| **Preconditions** | User is logged in; Job exists with price 100 KM |
| **Input** | Job ID: "job123", Applicant ID: "user456", Proposed Price: 120 |
| **Expected Result** | Application is created with proposed_price = 120; Application status is "pending" |
| **Priority** | Medium |

##### TC-APP-005: Successful Application Acceptance

| Field | Value |
|-------|-------|
| **Test ID** | TC-APP-005 |
| **Test Name** | Successful Application Acceptance |
| **Description** | Verify that job owner can accept an application |
| **Preconditions** | User owns job "job123"; Application "app456" exists with status "pending" |
| **Input** | Application ID: "app456", Action: "accept" |
| **Expected Result** | Application status changes to "accepted"; Job status changes to "assigned"; Conversation is created |
| **Priority** | Critical |

##### TC-APP-006: Successful Application Rejection

| Field | Value |
|-------|-------|
| **Test ID** | TC-APP-006 |
| **Test Name** | Successful Application Rejection |
| **Description** | Verify that job owner can reject an application |
| **Preconditions** | User owns job "job123"; Application "app456" exists with status "pending" |
| **Input** | Application ID: "app456", Action: "reject" |
| **Expected Result** | Application status changes to "rejected"; Job remains "open"; Applicant is notified |
| **Priority** | High |

##### TC-APP-007: Application Withdrawal

| Field | Value |
|-------|-------|
| **Test ID** | TC-APP-007 |
| **Test Name** | Application Withdrawal |
| **Description** | Verify that applicant can withdraw their pending application |
| **Preconditions** | User has application "app456" with status "pending" |
| **Input** | Application ID: "app456", Action: "withdraw" |
| **Expected Result** | Application status changes to "withdrawn"; Job applicant count decreases |
| **Priority** | Medium |

##### TC-APP-008: Application to Closed Job Prevention

| Field | Value |
|-------|-------|
| **Test ID** | TC-APP-008 |
| **Test Name** | Application to Closed Job Prevention |
| **Description** | Verify that users cannot apply to jobs that are not open |
| **Preconditions** | Job "job123" exists with status "assigned" |
| **Input** | Job ID: "job123", Applicant ID: "user456" |
| **Expected Result** | Application fails; Error indicates job is not accepting applications; No application is created |
| **Priority** | High |

##### TC-APP-009: Acceptance by Non-Owner Prevention

| Field | Value |
|-------|-------|
| **Test ID** | TC-APP-009 |
| **Test Name** | Acceptance by Non-Owner Prevention |
| **Description** | Verify that only job owner can accept/reject applications |
| **Preconditions** | User A is logged in; Job is owned by User B; Application exists |
| **Input** | Application ID: "app456", Action: "accept", Actor: User A |
| **Expected Result** | Action fails; Authorization error is returned; Application status unchanged |
| **Priority** | Critical |

##### TC-APP-010: Auto-Rejection on Acceptance

| Field | Value |
|-------|-------|
| **Test ID** | TC-APP-010 |
| **Test Name** | Auto-Rejection on Acceptance |
| **Description** | Verify that other pending applications are rejected when one is accepted |
| **Preconditions** | Job has 3 pending applications: app1, app2, app3 |
| **Input** | Accept application app1 |
| **Expected Result** | app1 status = "accepted"; app2 status = "rejected"; app3 status = "rejected" |
| **Priority** | High |

---

#### 4.4.4 Messaging Test Cases

##### TC-MSG-001: Successful Text Message Send

| Field | Value |
|-------|-------|
| **Test ID** | TC-MSG-001 |
| **Test Name** | Successful Text Message Send |
| **Description** | Verify that a user can send a text message in a conversation |
| **Preconditions** | User is logged in; Conversation exists between user and another participant |
| **Input** | Conversation ID: "conv123", Sender ID: "user456", Content: "Hello, I'm interested in this job", Type: "text" |
| **Expected Result** | Message is created successfully; Message appears in conversation; Recipient is notified |
| **Priority** | Critical |

##### TC-MSG-002: Message with Empty Content Prevention

| Field | Value |
|-------|-------|
| **Test ID** | TC-MSG-002 |
| **Test Name** | Message with Empty Content Prevention |
| **Description** | Verify that empty messages cannot be sent |
| **Preconditions** | User is logged in; Conversation exists |
| **Input** | Conversation ID: "conv123", Content: "", Type: "text" |
| **Expected Result** | Message send fails; Validation error for empty content; No message is created |
| **Priority** | High |

##### TC-MSG-003: Successful Price Offer Send

| Field | Value |
|-------|-------|
| **Test ID** | TC-MSG-003 |
| **Test Name** | Successful Price Offer Send |
| **Description** | Verify that a user can send a price offer message |
| **Preconditions** | User is logged in; Conversation exists; Job is in negotiation phase |
| **Input** | Conversation ID: "conv123", Type: "offer", Offer Amount: 150.00 |
| **Expected Result** | Offer message is created; offer_status = "pending"; Recipient is notified |
| **Priority** | High |

##### TC-MSG-004: Price Offer Acceptance

| Field | Value |
|-------|-------|
| **Test ID** | TC-MSG-004 |
| **Test Name** | Price Offer Acceptance |
| **Description** | Verify that a recipient can accept a price offer |
| **Preconditions** | Offer message exists with status "pending"; User is the offer recipient |
| **Input** | Message ID: "msg789", Action: "accept" |
| **Expected Result** | Offer status changes to "accepted"; Job agreed_price is updated; System message is generated |
| **Priority** | High |

##### TC-MSG-005: Price Offer Decline

| Field | Value |
|-------|-------|
| **Test ID** | TC-MSG-005 |
| **Test Name** | Price Offer Decline |
| **Description** | Verify that a recipient can decline a price offer |
| **Preconditions** | Offer message exists with status "pending"; User is the offer recipient |
| **Input** | Message ID: "msg789", Action: "decline" |
| **Expected Result** | Offer status changes to "declined"; System message is generated |
| **Priority** | High |

##### TC-MSG-006: Conversation Creation on Application Accept

| Field | Value |
|-------|-------|
| **Test ID** | TC-MSG-006 |
| **Test Name** | Conversation Creation on Application Accept |
| **Description** | Verify that a conversation is automatically created when application is accepted |
| **Preconditions** | Application is accepted; No conversation exists between client and tasker for this job |
| **Input** | Application acceptance action |
| **Expected Result** | New conversation is created; participant_ids includes both users; job_id is set correctly |
| **Priority** | Critical |

##### TC-MSG-007: Message Read Status Update

| Field | Value |
|-------|-------|
| **Test ID** | TC-MSG-007 |
| **Test Name** | Message Read Status Update |
| **Description** | Verify that message read status is updated when recipient views message |
| **Preconditions** | Unread message exists in conversation |
| **Input** | User opens conversation containing unread message |
| **Expected Result** | Message is_read changes to true; Unread count decreases |
| **Priority** | Medium |

##### TC-MSG-008: Conversation Last Message Update

| Field | Value |
|-------|-------|
| **Test ID** | TC-MSG-008 |
| **Test Name** | Conversation Last Message Update |
| **Description** | Verify that conversation's last_message is updated when new message is sent |
| **Preconditions** | Conversation exists with previous messages |
| **Input** | New message: "This is the latest message" |
| **Expected Result** | Conversation last_message = "This is the latest message"; last_message_at is updated |
| **Priority** | Medium |

##### TC-MSG-009: Unauthorized Conversation Access Prevention

| Field | Value |
|-------|-------|
| **Test ID** | TC-MSG-009 |
| **Test Name** | Unauthorized Conversation Access Prevention |
| **Description** | Verify that users cannot access conversations they are not part of |
| **Preconditions** | Conversation exists between User A and User B; User C attempts access |
| **Input** | Conversation ID: "conv123", Requesting User: User C |
| **Expected Result** | Access denied; Authorization error returned; No messages are returned |
| **Priority** | Critical |

##### TC-MSG-010: Invalid Offer Amount Prevention

| Field | Value |
|-------|-------|
| **Test ID** | TC-MSG-010 |
| **Test Name** | Invalid Offer Amount Prevention |
| **Description** | Verify that price offers with invalid amounts are rejected |
| **Preconditions** | Conversation exists |
| **Input** | Type: "offer", Offer Amount: -100.00 |
| **Expected Result** | Offer creation fails; Validation error for negative amount; No message is created |
| **Priority** | High |

---

#### 4.4.5 Review and Rating Test Cases

##### TC-REV-001: Successful Review Submission

| Field | Value |
|-------|-------|
| **Test ID** | TC-REV-001 |
| **Test Name** | Successful Review Submission |
| **Description** | Verify that a user can submit a review after job completion |
| **Preconditions** | Job is completed; User participated in the job (as client or tasker) |
| **Input** | Reviewee ID: "user456", Job ID: "job123", Rating: 5, Comment: "Excellent work!", Role: "tasker" |
| **Expected Result** | Review is created successfully; Reviewee's rating is recalculated; Review count is incremented |
| **Priority** | Critical |

##### TC-REV-002: Rating Range Validation (Lower Bound)

| Field | Value |
|-------|-------|
| **Test ID** | TC-REV-002 |
| **Test Name** | Rating Range Validation (Lower Bound) |
| **Description** | Verify that ratings below 1 are rejected |
| **Preconditions** | Job is completed; User can submit review |
| **Input** | Rating: 0 |
| **Expected Result** | Review submission fails; Error indicates rating must be 1-5; No review is created |
| **Priority** | High |

##### TC-REV-003: Rating Range Validation (Upper Bound)

| Field | Value |
|-------|-------|
| **Test ID** | TC-REV-003 |
| **Test Name** | Rating Range Validation (Upper Bound) |
| **Description** | Verify that ratings above 5 are rejected |
| **Preconditions** | Job is completed; User can submit review |
| **Input** | Rating: 6 |
| **Expected Result** | Review submission fails; Error indicates rating must be 1-5; No review is created |
| **Priority** | High |

##### TC-REV-004: Duplicate Review Prevention

| Field | Value |
|-------|-------|
| **Test ID** | TC-REV-004 |
| **Test Name** | Duplicate Review Prevention |
| **Description** | Verify that a user cannot submit multiple reviews for the same job |
| **Preconditions** | User has already submitted review for job "job123" |
| **Input** | Job ID: "job123", Attempt to submit second review |
| **Expected Result** | Review submission fails; Error indicates already reviewed; No duplicate review is created |
| **Priority** | High |

##### TC-REV-005: Client Rating Calculation

| Field | Value |
|-------|-------|
| **Test ID** | TC-REV-005 |
| **Test Name** | Client Rating Calculation |
| **Description** | Verify that client rating is correctly calculated as average of all client reviews |
| **Preconditions** | User has 3 client reviews with ratings: 5, 4, 3 |
| **Input** | Query user's client_rating |
| **Expected Result** | client_rating = 4.0 (average of 5, 4, 3); client_review_count = 3 |
| **Priority** | High |

##### TC-REV-006: Tasker Rating Calculation

| Field | Value |
|-------|-------|
| **Test ID** | TC-REV-006 |
| **Test Name** | Tasker Rating Calculation |
| **Description** | Verify that tasker rating is correctly calculated as average of all tasker reviews |
| **Preconditions** | User has 2 tasker reviews with ratings: 5, 5 |
| **Input** | Query user's tasker_rating |
| **Expected Result** | tasker_rating = 5.0 (average of 5, 5); tasker_review_count = 2 |
| **Priority** | High |

##### TC-REV-007: Review Without Comment

| Field | Value |
|-------|-------|
| **Test ID** | TC-REV-007 |
| **Test Name** | Review Without Comment |
| **Description** | Verify that a review can be submitted with rating only (no comment) |
| **Preconditions** | Job is completed; User can submit review |
| **Input** | Rating: 4, Comment: null |
| **Expected Result** | Review is created successfully; Comment field is null; Rating is recorded |
| **Priority** | Medium |

##### TC-REV-008: Review for Non-Completed Job Prevention

| Field | Value |
|-------|-------|
| **Test ID** | TC-REV-008 |
| **Test Name** | Review for Non-Completed Job Prevention |
| **Description** | Verify that reviews cannot be submitted for jobs that are not completed |
| **Preconditions** | Job exists with status "in_progress" |
| **Input** | Attempt to submit review for job |
| **Expected Result** | Review submission fails; Error indicates job not completed; No review is created |
| **Priority** | High |

##### TC-REV-009: Self-Review Prevention

| Field | Value |
|-------|-------|
| **Test ID** | TC-REV-009 |
| **Test Name** | Self-Review Prevention |
| **Description** | Verify that a user cannot review themselves |
| **Preconditions** | User is logged in |
| **Input** | Reviewer ID = Reviewee ID |
| **Expected Result** | Review submission fails; Error indicates cannot review self; No review is created |
| **Priority** | High |

##### TC-REV-010: Review Role Assignment

| Field | Value |
|-------|-------|
| **Test ID** | TC-REV-010 |
| **Test Name** | Review Role Assignment |
| **Description** | Verify that review role is correctly assigned based on user's role in job |
| **Preconditions** | Job completed; Client reviews tasker |
| **Input** | Client submits review for tasker |
| **Expected Result** | Review role = "tasker" (because tasker is being reviewed in tasker capacity) |
| **Priority** | High |

---

#### 4.4.6 User Profile Test Cases

##### TC-PRO-001: Successful Profile Update

| Field | Value |
|-------|-------|
| **Test ID** | TC-PRO-001 |
| **Test Name** | Successful Profile Update |
| **Description** | Verify that a user can successfully update their profile information |
| **Preconditions** | User is logged in |
| **Input** | Display Name: "John Updated", Bio: "Experienced cleaner", Phone: "+38761999888" |
| **Expected Result** | Profile is updated successfully; Changes are persisted; Updated user object is returned |
| **Priority** | High |

##### TC-PRO-002: Profile Update with Invalid Phone

| Field | Value |
|-------|-------|
| **Test ID** | TC-PRO-002 |
| **Test Name** | Profile Update with Invalid Phone |
| **Description** | Verify that profile update fails with invalid phone number format |
| **Preconditions** | User is logged in |
| **Input** | Phone: "invalid-phone" |
| **Expected Result** | Update fails; Validation error for phone format; Profile unchanged |
| **Priority** | Medium |

##### TC-PRO-003: Profile Photo Upload

| Field | Value |
|-------|-------|
| **Test ID** | TC-PRO-003 |
| **Test Name** | Profile Photo Upload |
| **Description** | Verify that a user can upload a profile photo |
| **Preconditions** | User is logged in; Valid image file available |
| **Input** | Image file: "profile.jpg" (valid JPEG, < 5MB) |
| **Expected Result** | Photo is uploaded to storage; photo_url is updated in user profile |
| **Priority** | Medium |

##### TC-PRO-004: Profile Photo Size Limit

| Field | Value |
|-------|-------|
| **Test ID** | TC-PRO-004 |
| **Test Name** | Profile Photo Size Limit |
| **Description** | Verify that oversized profile photos are rejected |
| **Preconditions** | User is logged in |
| **Input** | Image file: "large_photo.jpg" (> 10MB) |
| **Expected Result** | Upload fails; Error indicates file too large; No photo is uploaded |
| **Priority** | Medium |

##### TC-PRO-005: Favorite Categories Update

| Field | Value |
|-------|-------|
| **Test ID** | TC-PRO-005 |
| **Test Name** | Favorite Categories Update |
| **Description** | Verify that user can update their favorite job categories |
| **Preconditions** | User is logged in |
| **Input** | Favorite Categories: ["CLEANING", "GARDENING", "REPAIRS"] |
| **Expected Result** | Favorite categories are updated; Categories are persisted as JSON array |
| **Priority** | Medium |

##### TC-PRO-006: User Location Update

| Field | Value |
|-------|-------|
| **Test ID** | TC-PRO-006 |
| **Test Name** | User Location Update |
| **Description** | Verify that user can update their location information |
| **Preconditions** | User is logged in |
| **Input** | Address: "Ferhadija 10", City: "Sarajevo", Region: "Sarajevo Canton" |
| **Expected Result** | Location is updated; All location fields are persisted |
| **Priority** | Medium |

##### TC-PRO-007: Push Token Update

| Field | Value |
|-------|-------|
| **Test ID** | TC-PRO-007 |
| **Test Name** | Push Token Update |
| **Description** | Verify that FCM push token is correctly updated |
| **Preconditions** | User is logged in; New FCM token is generated |
| **Input** | Push Token: "new_fcm_token_abc123" |
| **Expected Result** | Push token is updated in user profile; Notifications can be sent to new token |
| **Priority** | High |

##### TC-PRO-008: Get User Profile by ID

| Field | Value |
|-------|-------|
| **Test ID** | TC-PRO-008 |
| **Test Name** | Get User Profile by ID |
| **Description** | Verify that user profile can be retrieved by user ID |
| **Preconditions** | User exists with ID "user123" |
| **Input** | User ID: "user123" |
| **Expected Result** | User profile is returned with all public fields; Sensitive data is excluded |
| **Priority** | High |

##### TC-PRO-009: Non-Existent User Profile Request

| Field | Value |
|-------|-------|
| **Test ID** | TC-PRO-009 |
| **Test Name** | Non-Existent User Profile Request |
| **Description** | Verify proper handling when requesting non-existent user profile |
| **Preconditions** | No user exists with ID "nonexistent" |
| **Input** | User ID: "nonexistent" |
| **Expected Result** | Error returned indicating user not found; Null or empty result |
| **Priority** | Medium |

##### TC-PRO-010: Job Statistics Update

| Field | Value |
|-------|-------|
| **Test ID** | TC-PRO-010 |
| **Test Name** | Job Statistics Update |
| **Description** | Verify that job statistics (jobs_created, completed_jobs) are updated correctly |
| **Preconditions** | User creates a job; User completes a job as tasker |
| **Input** | Create job action; Complete job action |
| **Expected Result** | jobs_created increments by 1; completed_jobs increments by 1 |
| **Priority** | High |

---

#### 4.4.7 Job Discovery Test Cases

##### TC-DIS-001: Successful Right Swipe

| Field | Value |
|-------|-------|
| **Test ID** | TC-DIS-001 |
| **Test Name** | Successful Right Swipe |
| **Description** | Verify that right swipe (interested) is recorded correctly |
| **Preconditions** | User is logged in; Job card is displayed |
| **Input** | Job ID: "job123", User ID: "user456", Direction: "right" |
| **Expected Result** | Swipe is recorded with direction "right"; Job is marked as seen by user |
| **Priority** | High |

##### TC-DIS-002: Successful Left Swipe

| Field | Value |
|-------|-------|
| **Test ID** | TC-DIS-002 |
| **Test Name** | Successful Left Swipe |
| **Description** | Verify that left swipe (skip) is recorded correctly |
| **Preconditions** | User is logged in; Job card is displayed |
| **Input** | Job ID: "job123", User ID: "user456", Direction: "left" |
| **Expected Result** | Swipe is recorded with direction "left"; Job is marked as seen by user |
| **Priority** | High |

##### TC-DIS-003: Duplicate Swipe Prevention

| Field | Value |
|-------|-------|
| **Test ID** | TC-DIS-003 |
| **Test Name** | Duplicate Swipe Prevention |
| **Description** | Verify that user cannot swipe on the same job twice |
| **Preconditions** | User has already swiped on job "job123" |
| **Input** | Job ID: "job123", User ID: "user456", Direction: "right" |
| **Expected Result** | Duplicate swipe is prevented; Original swipe record unchanged |
| **Priority** | High |

##### TC-DIS-004: Swiped Jobs Exclusion

| Field | Value |
|-------|-------|
| **Test ID** | TC-DIS-004 |
| **Test Name** | Swiped Jobs Exclusion |
| **Description** | Verify that already-swiped jobs are excluded from feed |
| **Preconditions** | User has swiped on jobs: job1, job2, job3 |
| **Input** | Request job feed for user |
| **Expected Result** | Returned jobs do not include job1, job2, job3 |
| **Priority** | Critical |

##### TC-DIS-005: Own Jobs Exclusion

| Field | Value |
|-------|-------|
| **Test ID** | TC-DIS-005 |
| **Test Name** | Own Jobs Exclusion |
| **Description** | Verify that user's own job postings are excluded from their feed |
| **Preconditions** | User has posted jobs: myJob1, myJob2 |
| **Input** | Request job feed for user |
| **Expected Result** | Returned jobs do not include myJob1, myJob2 |
| **Priority** | High |

##### TC-DIS-006: Job Filter by Category

| Field | Value |
|-------|-------|
| **Test ID** | TC-DIS-006 |
| **Test Name** | Job Filter by Category |
| **Description** | Verify that jobs can be filtered by category |
| **Preconditions** | Jobs exist in multiple categories |
| **Input** | Category Filter: "CLEANING" |
| **Expected Result** | Only jobs with category "CLEANING" are returned |
| **Priority** | High |

##### TC-DIS-007: Job Filter by Location

| Field | Value |
|-------|-------|
| **Test ID** | TC-DIS-007 |
| **Test Name** | Job Filter by Location |
| **Description** | Verify that jobs can be filtered by municipality |
| **Preconditions** | Jobs exist in multiple municipalities |
| **Input** | Municipality Filter: "Centar" |
| **Expected Result** | Only jobs in municipality "Centar" are returned |
| **Priority** | High |

##### TC-DIS-008: Job Feed Pagination

| Field | Value |
|-------|-------|
| **Test ID** | TC-DIS-008 |
| **Test Name** | Job Feed Pagination |
| **Description** | Verify that job feed supports pagination |
| **Preconditions** | More than 20 jobs exist in database |
| **Input** | Page: 1, Limit: 10 |
| **Expected Result** | First 10 jobs returned; Pagination info indicates more pages available |
| **Priority** | Medium |

##### TC-DIS-009: Job Feed Sorting by Date

| Field | Value |
|-------|-------|
| **Test ID** | TC-DIS-009 |
| **Test Name** | Job Feed Sorting by Date |
| **Description** | Verify that job feed is sorted by creation date (newest first) |
| **Preconditions** | Multiple jobs exist with different creation dates |
| **Input** | Request job feed with default sorting |
| **Expected Result** | Jobs are returned in descending order by created_at |
| **Priority** | Medium |

##### TC-DIS-010: Closed Jobs Exclusion

| Field | Value |
|-------|-------|
| **Test ID** | TC-DIS-010 |
| **Test Name** | Closed Jobs Exclusion |
| **Description** | Verify that non-open jobs are excluded from discovery feed |
| **Preconditions** | Jobs exist with statuses: open, assigned, completed |
| **Input** | Request job feed |
| **Expected Result** | Only jobs with status "open" are returned |
| **Priority** | Critical |

---

#### 4.4.8 Test Case Summary

##### Test Coverage by Module

| Module | Total Tests | Critical | High | Medium |
|--------|-------------|----------|------|--------|
| Authentication | 10 | 3 | 6 | 1 |
| Job Management | 10 | 2 | 6 | 2 |
| Application Management | 10 | 3 | 6 | 1 |
| Messaging | 10 | 3 | 5 | 2 |
| Review and Rating | 10 | 1 | 7 | 2 |
| User Profile | 10 | 0 | 5 | 5 |
| Job Discovery | 10 | 2 | 5 | 3 |
| **Total** | **70** | **14** | **40** | **16** |

##### Test Priority Distribution

| Priority | Count | Percentage |
|----------|-------|------------|
| Critical | 14 | 20% |
| High | 40 | 57% |
| Medium | 16 | 23% |
| **Total** | **70** | **100%** |

##### Test Types Coverage

| Test Type | Description | Modules Covered |
|-----------|-------------|-----------------|
| **Positive Tests** | Verify expected behavior with valid inputs | All modules |
| **Negative Tests** | Verify proper error handling with invalid inputs | All modules |
| **Boundary Tests** | Verify behavior at boundary conditions | Reviews (rating range), Jobs (price) |
| **Security Tests** | Verify authorization and access control | Auth, Applications, Messaging |
| **State Transition Tests** | Verify correct state changes | Jobs, Applications |

---

*End of Chapter 4 - Appendices*

<!--
Future additions:
- A. Use Case Diagrams
- B. Data Flow Diagrams
- C. Wireframes and UI Mockups
- D. API Documentation
-->
