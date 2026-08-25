# Vidyapeeth (Frontend LMS Demo)

A React + TypeScript frontend demonstration for a modern Learning Management System (LMS) concept. 

## 🎯 Purpose
To showcase a clean, component-driven UI for educational platforms. This repository focuses strictly on the client-side implementation (UI/UX, state management, routing).

## 📸 Architecture & Workflow

```mermaid
flowchart TD
    subgraph Frontend [React + TypeScript App]
        Router["React Router"]
        Dash["Student Dashboard"]
        Course["Course Viewer"]
        Profile["User Profile"]
    end
    
    Router --> Dash
    Router --> Course
    Router --> Profile
    
    style Frontend fill:#f9f,stroke:#333,stroke-width:2px
```

## ✨ Features
*   **Component-Driven UI**: Built entirely with modular React components.
*   **Type Safety**: End-to-end TypeScript implementation.
*   **Fast Build Tooling**: Powered by Vite for lightning-fast HMR and optimized production builds.

> [!NOTE]
> This repository is a **Frontend-Only** demonstration. Any accompanying backend services have been decoupled to focus solely on the client architecture.
> 
> *Code Style Note: You may occasionally notice unconventional or non-English variable naming conventions (e.g., `shob_kichu`, `magaj_pacho`) throughout my repositories. This is an intentional stylistic experiment—a personal signature that adds a layer of character to the underlying robust logic.*

## ⚙️ Setup & Installation

### Prerequisites
*   Node.js (v18+)

### Running Locally
1. **Clone the repository**:
   ```bash
   git clone https://github.com/12345Shahid/Vidyapeeth.git
   cd Vidyapeeth
   ```

2. **Navigate to the UI folder**:
   ```bash
   cd vidyapeeth-ui
   ```

3. **Install dependencies**:
   ```bash
   npm install
   ```

4. **Start the development server**:
   ```bash
   npm run dev
   ```

## 📜 License
MIT License
