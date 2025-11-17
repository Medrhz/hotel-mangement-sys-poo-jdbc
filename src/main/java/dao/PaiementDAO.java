package dao;

import utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PaiementDAO {
   /* CREATE */
   public void addPaiement (int idReservation, double montant, String mode) {

      String sql = "INSERT INTO paiement(id_res, montant, mode, date_paiement) " + "VALUES (?, ?, ?, CURDATE())";

      try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

         ps.setInt(1, idReservation);
         ps.setDouble(2, montant);
         ps.setString(3, mode);

         ps.executeUpdate();
         System.out.println("Paiement ajouté !");
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   /* READ ALL */
   public void getAllPaiements () {

      String sql = """
              SELECT p.id_pmt, c.nom, r.id_res, p.montant, p.mode, p.date_paiement
              FROM paiement p
              JOIN reservation r ON p.id_res = r.id_res
              JOIN client c ON r.id_clt = c.id_clt
          """;

      try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

         while (rs.next()) {
            System.out.println(rs.getInt("id_pmt") + " | " + rs.getString("nom") + " | " + rs.getInt("id_res") + " | " + rs.getDouble(
                "montant") + " DH | " + rs.getString("mode") + " | " + rs.getDate("date_paiement"));
         }
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   /* UPDATE (OPTIONNEL) */
   public void updatePaiement (int id, double montant, String mode) {

      String sql = "UPDATE paiement SET montant=?, mode=? WHERE id_pmt=?";

      try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

         ps.setDouble(1, montant);
         ps.setString(2, mode);
         ps.setInt(3, id);

         ps.executeUpdate();
         System.out.println("Paiement modifié !");
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   /* DELETE */
   public void deletePaiement (int id) {
      String sql = "DELETE FROM paiement WHERE id_pmt=?";

      try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

         ps.setInt(1, id);
         ps.executeUpdate();

         System.out.println("Paiement supprimé !");
      } catch (Exception e) {
         e.printStackTrace();
      }
   }
}
