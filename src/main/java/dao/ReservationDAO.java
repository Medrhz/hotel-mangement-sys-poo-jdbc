package dao;

import utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ReservationDAO {
   /* CREATE */
   public void addReservation (int idClient, int idChambre, String dateDebut, String dateFin) {

      String sql = "INSERT INTO reservation(id_clt, id_cmr, date_debut, date_fin, statut) " + "VALUES (?, ?, ?, ?, 'confirmée')";

      try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

         ps.setInt(1, idClient);
         ps.setInt(2, idChambre);
         ps.setString(3, dateDebut);
         ps.setString(4, dateFin);

         ps.executeUpdate();
         System.out.println("Réservation ajoutée !");
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   /* READ ALL */
   public void getAllReservations () {

      String sql = """
              SELECT r.id_res, c.nom, ch.type, ch.tarif,
                     r.date_debut, r.date_fin, r.statut
              FROM reservation r
              JOIN client c ON r.id_clt = c.id_clt
              JOIN chambre ch ON r.id_cmr = ch.id_cmr
          """;

      try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

         while (rs.next()) {
            System.out.println(rs.getInt("id_res") + " | " + rs.getString("nom") + " | Chambre: " + rs.getString("type") + " | Tarif: " + rs.getDouble(
                "tarif") + " DH | " + rs.getDate("date_debut") + " → " + rs.getDate("date_fin") + " | " + rs.getString(
                "statut"));
         }
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   /* UPDATE STATUT */
   public void updateReservationStatut (int id, String statut) {

      String sql = "UPDATE reservation SET statut=? WHERE id_res=?";

      try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

         ps.setString(1, statut);
         ps.setInt(2, id);

         ps.executeUpdate();
         System.out.println("Statut mis à jour !");
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   /* DELETE */
   public void deleteReservation (int id) {
      String sql = "DELETE FROM reservation WHERE id_res=?";

      try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

         ps.setInt(1, id);
         ps.executeUpdate();
         System.out.println("Réservation supprimée !");
      } catch (Exception e) {
         e.printStackTrace();
      }
   }
}
