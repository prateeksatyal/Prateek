# SkillBridge – Student Skill Gap Analysis & Opportunity Management System

A 2nd-Semester Bachelor Computing Project using Java Swing, MVC Architecture, and SQLite Database.

## Features
- **MVC Architecture**: Code is split strictly between `view`, `controller`, `service`, `dao`, and `model`.
- **Database Normalization**: Utilizes junction tables for many-to-many relationships (`user_skills`, `opportunity_skills`).
- **Skill Gap Analysis**: Uses Java Collections (Set Theory) in `AnalysisService` to filter missing requirements.
- **Java Swing UI**: Implements `CardLayout` for seamless single-window navigation.

## How to Run

Since this is a standard Java project (without build tools like Maven/Gradle to keep it simple for 2nd semester), follow these steps to compile and run:

1. **Download SQLite JDBC Connector**:
   Download the `sqlite-jdbc.jar` from Maven Central (e.g., `sqlite-jdbc-3.36.0.3.jar` or later) and place it in a `lib` folder (or your classpath).
   
2. **Compile the Project**:
   Open a terminal in the `src` folder (where the `skillbridge` folder is) and run:
   ```bash
   javac -cp ".;../lib/sqlite-jdbc.jar" skillbridge/**/*.java
   ```

3. **Run the Application**:
   ```bash
   java -cp ".;../lib/sqlite-jdbc.jar" skillbridge.main.Main
   ```
   *(Note: Change `.;` to `.:` if you are on Mac/Linux)*

## Setup
When you run the application for the first time, the `DatabaseInitializer` will automatically parse and create the local `skillbridge.db` SQLite file. It will also insert some sample Job Opportunities and Master Skills for you to test out the Skill Gap Analysis!

Good luck with your submission!
