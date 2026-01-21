package com.neuro.db;

import java.sql.*;
import com.neuro.db.DBConnection;

public class PatientDAO {

    public static int savePatient(
            String name, String mobile, int age, String gender,
            String marital, String address, String occupation,
            String blood, String height, String weight,
            String duration, String disease, String complications,
            String symptoms, String pain, String navel,
            String neuro, String treatment, String medicines,
            String history, String exam, String vitals,
            String reports, String media, String story, String remarks
    ) throws Exception {

        String sql = """
        INSERT INTO PatientHistory (
            patient_name, mobile_number, age, gender, marital_status,
            address, occupation, blood_group, height, weight,
            suffering_duration, main_disease, complications,
            symptoms, pain_points, navel, neurotherapy_required,
            previous_treatment, medicines, medical_history,
            examination, vitals, reports, media, patient_story, remarks
        )
        VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)
        """;

        Connection con = DBConnection.getConnection();
        PreparedStatement ps =
                con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        int i = 1;
        ps.setString(i++, name);
        ps.setString(i++, mobile);
        ps.setInt(i++, age);
        ps.setString(i++, gender);
        ps.setString(i++, marital);
        ps.setString(i++, address);
        ps.setString(i++, occupation);
        ps.setString(i++, blood);
        ps.setString(i++, height);
        ps.setString(i++, weight);
        ps.setString(i++, duration);
        ps.setString(i++, disease);
        ps.setString(i++, complications);
        ps.setString(i++, symptoms);
        ps.setString(i++, pain);
        ps.setString(i++, navel);
        ps.setString(i++, neuro);
        ps.setString(i++, treatment);
        ps.setString(i++, medicines);
        ps.setString(i++, history);
        ps.setString(i++, exam);
        ps.setString(i++, vitals);
        ps.setString(i++, reports);
        ps.setString(i++, media);
        ps.setString(i++, story);
        ps.setString(i++, remarks);

        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        rs.next();
        return rs.getInt(1);
    }
}