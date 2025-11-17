package dao;

import utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class HistoriqueDAO {
   /* READ ALL */
   public void getAllHistorique () {

      String sql = """
              SELECT h.id_his, h.action, h.date_action,
                     c.nom, r.id_res
              FROM historique h
              JOIN reservation r ON h.id_res = r.id_res
              JOIN client c ON r.id_clt = c.id_clt
              ORDER BY h.date_action DESC
          """;

      try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

         while (rs.next()) {
            System.out.println(rs.getInt("id_his") + " | " + "Reservation: " + rs.getInt("id_res") + " | " + "Client: " + rs.getString(
                "nom") + " | " + rs.getString("action") + " | " + rs.getTimestamp("date_action"));
         }
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   /* READ BY RESERVATION */
   public void getHistoriqueByReservation (int idRes) {

      String sql = """
              SELECT h.id_his, h.action, h.date_action
              FROM historique h
              WHERE h.id_res = ?
              ORDER BY h.date_action DESC
          """;

      try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

         ps.setInt(1, idRes);
         ResultSet rs = ps.executeQuery();

         while (rs.next()) {
            System.out.println(rs.getInt("id_his") + " | " + rs.getString("action") + " | " + rs.getTimestamp(
                "date_action"));
         }
      } catch (Exception e) {
         e.printStackTrace();
      }
   }
}
