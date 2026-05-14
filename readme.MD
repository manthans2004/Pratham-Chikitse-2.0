# Pratham-Chikitse – AI Powered First Aid Emergency Guide

## Introduction

Pratham-Chikitse is an Android application developed using Kotlin, Firebase, and Generative AI technologies.

The application acts as a fast and offline first-aid emergency guide designed especially for rural communities, villages, remote areas, and users with limited internet access.

The main goal of the application is to provide medically guided emergency instructions during critical situations such as:

- Snake Bite
- Burns
- Choking
- Heart Attack
- Fracture
- Electric Shock
- Bleeding
- Fever
- Accidents

The app focuses on the first few critical minutes of emergency response where immediate guidance can help prevent serious injury or save lives.

The application also supports voice instructions using Text-to-Speech technology and uses AI-powered assistance to simplify emergency guidance for users.

---

# Problem Statement

In emergency situations such as choking, burns, snake bites, fractures, or heart attacks, people often panic or follow incorrect home remedies because they do not have access to medically accurate and step-by-step guidance.

In rural and remote areas, internet access and hospital availability may also be limited.

There is a need for a simple, offline, easy-to-use emergency assistance application that can provide immediate first-aid guidance in a local language and readable format.

---

# Project Objective

The main objective of Pratham-Chikitse is to create an Android application that:

- Provides emergency first-aid guidance
- Works without internet connection
- Uses simple and understandable instructions
- Supports regional language audio guidance
- Helps users during critical medical situations
- Reduces panic during emergencies
- Improves emergency response awareness

The project also demonstrates the integration of Android development with Generative AI technologies.

---

# Key Features

## 1. Emergency Categories

The application provides multiple emergency categories such as:

- Snake Bite
- Burns
- Choking
- Fracture
- Heart Attack
- Electric Shock
- Bleeding
- Fever

Users can quickly select the emergency type from the home screen.

---

## 2. Step-by-Step Emergency Instructions

Each emergency contains detailed instructions including:

- Symptoms
- First aid steps
- Medical precautions
- Emergency response methods
- Do’s and Don’ts

The instructions are displayed in a simple step-by-step format to reduce confusion during stressful situations.

---

## 3. Audio Mode using Text-to-Speech

The application includes an Audio Mode feature using Android Text-to-Speech API.

This feature reads emergency instructions aloud so users can focus on helping the patient instead of reading text continuously.

Example:
- “Keep the patient calm.”
- “Do not move the injured body part.”
- “Call emergency services immediately.”

This feature is especially useful during panic situations.

---

## 4. Offline Functionality

One of the most important features of the application is offline access.

The app stores:
- Emergency instructions
- Images
- Illustrations
- Medical guidance

inside the application resources so users can access information even without internet connection.

This makes the app highly useful in villages and remote areas.

---

## 5. Hospital Finder

The app provides a simulated emergency hospital finder section containing:

- Nearby hospital names
- Emergency contact numbers
- Distance information

This helps users quickly identify nearby emergency care centers.

---

## 6. Large Emergency Tiles UI

The home screen uses large emergency category tiles for easy visibility and quick access.

The interface is designed to:
- Reduce stress during emergencies
- Improve readability
- Allow fast navigation
- Support users of all age groups

---

## 7. AI Integration using Gemini API

The application integrates Generative AI using Google Gemini API.

AI is used for:
- Simplifying medical instructions
- Generating easy-to-understand explanations
- Improving emergency guidance
- Supporting multilingual communication

Example:
Medical instruction:
“Immobilize the affected limb.”

AI Simplified Output:
“Do not move the injured body part.”

---

# Technologies Used

## Programming Language
- Kotlin

## Development Environment
- Android Studio

## User Interface
- XML Layouts
- RecyclerView
- ViewPager2

## Voice Assistance
- Android Text-to-Speech API

## Backend & Database
- Firebase Authentication
- Firebase Firestore

## Artificial Intelligence
- Google Gemini API

## Version Control
- GitHub

---

# Application Workflow

## Step 1
User opens the application.

## Step 2
The home screen displays emergency categories.

## Step 3
User selects an emergency type.

## Step 4
The app displays step-by-step emergency guidance.

## Step 5
User can enable Audio Mode to hear instructions.

## Step 6
User can view nearby emergency hospitals.

## Step 7
The app helps users respond quickly and safely during emergencies.

---

# Project Structure

```plaintext
Pratham-Chikitse/
 ├── app/
 │    ├── src/
 │    ├── java/
 │    ├── res/
 │    ├── drawable/
 │    ├── layout/
 │    ├── AndroidManifest.xml
 │    └── google-services.json
 │
 ├── gradle/
 ├── build.gradle.kts
 ├── settings.gradle.kts
 └── README.md
```

---

# Firebase Setup

## Step 1
Create Firebase Project.

## Step 2
Enable Email/Password Authentication.

## Step 3
Enable Firestore Database.

## Step 4
Download:
google-services.json

## Step 5
Place file inside:

```plaintext
app/google-services.json
```

---

# Gemini API Setup

Open the Gemini service configuration file.

Find:

```kotlin
GeminiService("YOUR_GEMINI_API_KEY_HERE")
```

Replace with your actual Gemini API key.

---

# User Interface Design

The application uses:
- Large emergency buttons
- Minimal UI design
- Red and white emergency color theme
- Large readable fonts
- Visual illustrations

The design is optimized for emergency situations where users need quick and stress-free navigation.

---

# Advantages of the Project

## 1. Helps During Emergencies
Provides immediate first-aid guidance.

## 2. Offline Accessibility
Works even without internet.

## 3. Rural Healthcare Support
Useful for villages and remote communities.

## 4. Audio Guidance
Improves accessibility during panic situations.

## 5. AI-Powered Assistance
Makes medical instructions easier to understand.

## 6. Fast Navigation
Quick emergency selection system.

---

# Real-World Applications

The application can be used in:
- Villages
- Schools
- Homes
- Rural clinics
- Community centers
- Emergency response situations

It can help:
- Parents
- Teachers
- Villagers
- Students
- Local healthcare workers

---

# Future Enhancements

Future improvements can include:

- Real GPS hospital finder
- Live ambulance support
- Video-based first-aid tutorials
- Multi-language support
- AI symptom detection
- Voice-command emergency assistant
- Emergency SOS feature
- Cloud synchronization

---

# Challenges Faced

Some development challenges include:
- Designing offline functionality
- Simplifying medical information
- Implementing Text-to-Speech
- Managing emergency UI design
- Optimizing app speed

---

# Expected Outcome

The expected outcome of the project is a fully functional Android application capable of:

- Providing emergency first-aid assistance
- Reducing panic during emergencies
- Delivering medically guided instructions
- Supporting offline healthcare guidance
- Demonstrating GenAI integration in Android development

---

# Conclusion

Pratham-Chikitse is a socially impactful Android healthcare application that combines mobile technology, offline accessibility, emergency guidance, and Generative AI to provide life-saving first-aid assistance.

The project demonstrates practical implementation of:
- Android Development
- Firebase Integration
- Text-to-Speech Technology
- Offline Data Handling
- AI-powered Assistance

The application aims to improve emergency awareness, public safety, and healthcare accessibility in rural and remote communities.

---

# Developed For

MindMatrix VTU Internship Program

Android App Development using GenAI

---

# Author

Manthan S
