# Team : Wednesday_Group_18_FinalProject

# Space Debris Tracking and Management System

## Overview

The **Space Debris Tracking and Management System** (SDTMS) is designed to address the growing problem of space debris in Earth's orbit. With thousands of defunct satellites and rocket fragments endangering active space missions, the system offers a comprehensive, role-based platform to monitor and mitigate space debris. By promoting global collaboration and real-time data sharing, SDTMS aims to protect satellites, space stations, and future missions from collision risks, contributing to the sustainable use of space.

---

## Problem Statement

The exponential growth of space exploration has led to a significant challenge: the accumulation of space debris. Space debris, including defunct satellites, rocket fragments, and smaller objects, poses a growing risk to active satellites and missions. With over **36,500** pieces of debris larger than 10 cm, and countless smaller fragments, the risk of collisions continues to rise, threatening billions of dollars in investments and advancements in space exploration. Current systems for tracking and managing debris are fragmented, making timely intervention difficult.

---

## Proposed Solution

The **Space Debris Tracking and Management System (SDTMS)** is a comprehensive, role-based platform designed to track, analyze, and manage space debris effectively. Built using **Java Swing** for the user interface, it features:

- Real-time debris tracking and predictive analytics.
- Role-specific dashboards for stakeholders like space agencies, private companies, and environmental organizations.
- Integrated collaboration tools to foster global efforts to mitigate space debris and ensure the long-term sustainability of space activities.

### Features

- **Role-Based Dashboards**: Custom interfaces for roles such as System Admin, Space Mission Control, and Environmental Scientists.
- **Visualization**: Interactive maps using JXMapViewer to track debris trajectories and assess collision risks.
- **Integrated Communication Tools**: Real-time communication via JavaMail API for updates, approvals, and reports.
- **Collaborative Workflows**: Real-time data sharing for cross-role collaboration on research, debris tracking, and policy creation.

---

## Technical Details

- **User Interface**: Built using **Java Swing**, the system offers modular design elements like tables, forms, and interactive panels tailored for each role.
- **Data Visualization**: Utilizes **JXMapViewer** for dynamic visualization of space debris, with filters for size, velocity, and proximity.
- **Backend Architecture**: Implemented with **RESTful APIs** for robust data handling and interaction. **SQLite** is used to store debris data, user roles, and mission logs.
- **Communication Integration**: JavaMail API for email notifications and system alerts.
- **Access Control**: Role-based permissions to ensure data visibility aligns with user responsibilities.

---

## Impact

- **Enhanced Orbital Safety**: Early detection of collision risks minimizes threats to satellites and space stations.
- **Global Collaboration**: A unified platform fosters cooperation among space agencies, private enterprises, and international organizations.
- **Cost Reduction**: Proactive management of debris reduces financial losses due to satellite damage and mission delays.
- **Sustainable Space Operations**: Promotes long-term usability of Earth's orbits by addressing space debris.
- **Accelerated Decision-Making**: Real-time tracking and integrated communication tools allow for faster responses to space debris threats.

---

## Ecosystem Hierarchy

### Enterprises

- **NASA**: Space agency responsible for space missions and debris research.
- **SpaceX**: Private company involved in satellite launches and space transportation.
- **ESA**: European Space Agency coordinating European space missions.
- **Astroscale**: Company specializing in debris removal technologies.

### Organizations

- **Space Security Organization**: Monitors space debris threats and recommends mitigation strategies.
- **ITU**: Coordinates orbital slots and satellite frequencies.
- **EPA**: Focuses on the environmental impact of space debris.
- **UNOOSA**: Sets international space law standards.
- **Satellite Manufacturers & Operators**: Provide data on satellites and debris.
- **Debris Removal Consortium**: Public-private collaboration for debris removal technologies.

---

## Roles

### 1. System Admin
- **Dashboard**: Overview of system health, active requests, and user statistics.
- **User Management**: Manage user accounts and assign roles.
- **System Configuration**: Configure system settings and data management parameters.
- **Reporting**: View logs, performance metrics, and error reports.

### 2. Space Mission Control
- **Dashboard**: Real-time debris tracking with collision risk analysis.
- **Tracking Map**: Interactive map for debris trajectories.
- **Work Requests**: Manage satellite deorbiting and debris collection requests.
- **Alerts**: Notifications of impending collisions.

### 3. Debris Tracker
- **Debris Data**: View and analyze debris data (size, trajectory, status).
- **Tracking Alerts**: Real-time alerts for critical satellites.
- **Report Generation**: Generate reports for debris tracking.

### 4. Space Technician
- **Maintenance Logs**: Log satellite and debris removal equipment status.
- **Equipment Status**: Monitor operational tools and sensors.
- **Request Assistance**: Submit requests for technical support.

### 5. Environmental Scientist
- **Impact Assessment**: View environmental impacts of space debris.
- **Collaboration**: Work with other entities to analyze debris' environmental effects.
- **Research Data**: Access and submit research on debris prevention.

### 6. Policy Maker
- **Policy Documents**: Create, review, and manage space debris-related policies.
- **Collaboration Tools**: Coordinate on policy changes and international agreements.
- **Reports**: Review policy performance and emerging challenges.

### 7. Legal Expert
- **Legal Guidelines**: View and update international space law documents.
- **Collaboration**: Work with space agencies to draft and revise legal standards.
- **Dispute Resolution**: Handle legal challenges related to debris removal.

### 8. Space Debris Removal Technician
- **Mission Overview**: Track ongoing debris removal missions.
- **Debris Handling**: Monitor debris removal equipment status.
- **Collaboration**: Coordinate with other technicians and organizations for mission success.

---

## User Cases

- **Real-Time Debris Tracking**: Monitors debris position and movement to detect collision risks.
- **Collision Risk Prediction**: Uses AI to predict collisions and suggest preventive actions.
- **Debris Removal Missions**: Coordinates missions to remove high-risk debris.
- **Policy Compliance Monitoring**: Ensures activities follow international regulations.
- **Cross-Organization Collaboration**: Facilitates resource sharing between stakeholders.
- **Environmental Impact Assessment**: Evaluates the effects of debris on Earth's atmosphere.

---

## UI Design

Each role has a dedicated user interface with specific features and tools:

- **System Admin**: Manage users, configure system settings, and view overall system health.
- **Space Mission Control**: View real-time tracking, create work requests, and monitor collision risks.
- **Debris Tracker**: Analyze debris data, generate reports, and manage tracking alerts.
- **Space Technician**: Manage equipment status and submit maintenance requests.
- **Environmental Scientist**: Assess environmental impact and collaborate on research.
- **Policy Maker**: Create policies, collaborate with stakeholders, and manage policy documents.
- **Legal Expert**: Update legal documents and handle dispute resolution.
- **Space Debris Removal Technician**: Track missions, monitor equipment, and ensure mission success.

---

## Technologies Used

- **Java Swing** for the user interface.
- **JXMapViewer** for debris tracking visualization.
- **RESTful APIs** for backend communication.
- **SQLite** for data storage.
- **JavaMail API** for email notifications.