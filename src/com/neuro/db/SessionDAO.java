package com.neuro.db;

import java.sql.*;
import com.neuro.db.DBConnection;

public class SessionDAO {

    public static int getNextSessionNumber(int patientId) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
                "SELECT COALESCE(MAX(session_number),0)+1 FROM NeurotherapySessions WHERE patient_id=?"
        );
        ps.setInt(1, patientId);
        ResultSet rs = ps.executeQuery();
        rs.next();
        return rs.getInt(1);
    }

    public static void addSession(
            int patientId, String treatment,
            String painBefore, String painAfter,
            String progress, Date followup
    ) throws Exception {

        int sessionNo = getNextSessionNumber(patientId);

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement("""
            INSERT INTO NeurotherapySessions
            (patient_id, session_number, treatment_given,
             pain_level_before, pain_level_after,
             progress_notes, next_followup_date)
            VALUES (?,?,?,?,?,?,?)
        """);

        ps.setInt(1, patientId);
        ps.setInt(2, sessionNo);
        ps.setString(3, treatment);
        ps.setString(4, painBefore);
        ps.setString(5, painAfter);
        ps.setString(6, progress);
        ps.setDate(7, followup);

        ps.executeUpdate();
    }
}