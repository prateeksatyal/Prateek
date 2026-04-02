package skillbridge.util;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Initializes the required normalized database tables if they do not exist.
 */
public class DatabaseInitializer {

    public static void initializeDatabase() {
        String usersTable = "CREATE TABLE IF NOT EXISTS users ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "name TEXT NOT NULL,"
                + "email TEXT UNIQUE NOT NULL,"
                + "password TEXT NOT NULL,"
                + "role TEXT DEFAULT 'Student'"
                + ");";

        String skillsTable = "CREATE TABLE IF NOT EXISTS skills ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "skill_name TEXT UNIQUE NOT NULL"
                + ");";

        String userSkillsTable = "CREATE TABLE IF NOT EXISTS user_skills ("
                + "user_id INTEGER,"
                + "skill_id INTEGER,"
                + "proficiency_level TEXT DEFAULT 'Beginner'," // e.g., Beginner, Intermediate, Expert
                + "PRIMARY KEY (user_id, skill_id),"
                + "FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,"
                + "FOREIGN KEY (skill_id) REFERENCES skills(id) ON DELETE CASCADE"
                + ");";

        String opportunitiesTable = "CREATE TABLE IF NOT EXISTS opportunities ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "title TEXT NOT NULL,"
                + "description TEXT"
                + ");";

        String opportunitySkillsTable = "CREATE TABLE IF NOT EXISTS opportunity_skills ("
                + "opportunity_id INTEGER,"
                + "skill_id INTEGER,"
                + "PRIMARY KEY (opportunity_id, skill_id),"
                + "FOREIGN KEY (opportunity_id) REFERENCES opportunities(id) ON DELETE CASCADE,"
                + "FOREIGN KEY (skill_id) REFERENCES skills(id) ON DELETE CASCADE"
                + ");";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {
             
            // Enable Foreign Keys in SQLite
            stmt.execute("PRAGMA foreign_keys = ON;");
             
            stmt.execute(usersTable);
            stmt.execute(skillsTable);
            stmt.execute(userSkillsTable);
            stmt.execute(opportunitiesTable);
            stmt.execute(opportunitySkillsTable);
            
            System.out.println("Database initialized successfully.");
        } catch (SQLException e) {
            System.err.println("Failed to initialize database: " + e.getMessage());
        }
    }
}
