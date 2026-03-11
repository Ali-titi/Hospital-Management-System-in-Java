package Connectivity;

import java.sql.Connection;
import java.sql.Statement;

public class BdTables {

    public static void createTable() {

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()) {

            String createDoctorsTable = "CREATE TABLE IF NOT EXISTS doctors (" +
                    "id SERIAL PRIMARY KEY," +
                    "first_name VARCHAR(50)," +
                    "last_name VARCHAR(50)," +
                    "specialty VARCHAR(50)," +
                    "phone_number VARCHAR(15)," +
                    "email VARCHAR(50)," +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                    ")";

            String createPatientsTable = "CREATE TABLE IF NOT EXISTS patients (" +
                    "id SERIAL PRIMARY KEY," +
                    "first_name VARCHAR(50)," +
                    "last_name VARCHAR(50)," +
                    "date_of_birth DATE," +
                    "gender VARCHAR(10)," +
                    "phone_number VARCHAR(15)," +
                    "email VARCHAR(50)," +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                    ")";

            String createAppointmentsTable = "CREATE TABLE IF NOT EXISTS appointments (" +
                    "id SERIAL PRIMARY KEY," +
                    "doctor_id INT," +
                    "patient_id INT," +
                    "appointment_date TIMESTAMP," +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    "status VARCHAR(20) CHECK (status IN ('pending','completed','cancelled'))," +
                    "FOREIGN KEY (doctor_id) REFERENCES doctors(id)," +
                    "FOREIGN KEY (patient_id) REFERENCES patients(id)" +
                    ")";

            String createMedicalRecordsTable =
                    "CREATE TABLE IF NOT EXISTS medical_records (" +
                    "id SERIAL PRIMARY KEY," +
                    "patient_id INT," +
                    "doctor_id INT," +
                    "diagnosis TEXT," +
                    "treatment TEXT," +
                    "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    "FOREIGN KEY (doctor_id) REFERENCES doctors(id)," +
                    "FOREIGN KEY (patient_id) REFERENCES patients(id)" +
                    ")";

            String createDoctorPatientTable =
                    "CREATE TABLE IF NOT EXISTS doctor_patient (" +
                            "doctor_id INT," +
                            "patient_id INT," +
                            "PRIMARY KEY (doctor_id, patient_id)," +
                            "FOREIGN KEY (doctor_id) REFERENCES doctors(id)," +
                            "FOREIGN KEY (patient_id) REFERENCES patients(id)" +
                            ")";

            stmt.executeUpdate(createDoctorsTable);
            stmt.executeUpdate(createPatientsTable);
            stmt.executeUpdate(createAppointmentsTable);
            stmt.executeUpdate(createMedicalRecordsTable);
            stmt.executeUpdate(createDoctorPatientTable);

            System.out.println("Tables created successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}