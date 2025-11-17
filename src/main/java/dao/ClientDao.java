package dao;

import utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ClientDao {

   /* CREATE */
   public void addClient (String nom, String prenom, String email, String cin, String ville) {
      String sql = "INSERT INTO client(nom, prenom, email, cin, ville) VALUES (?, ?, ?, ?, ?)";

      try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

         ps.setString(1, nom);
         ps.setString(2, prenom);
         ps.setString(3, email);
         ps.setString(4, cin);
         ps.setString(5, ville);

         ps.executeUpdate();
         System.out.println("Client ajouté !");
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   /* READ ALL */
   public void getAllClients () {
      String sql = "SELECT * FROM client";

      try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

         while (rs.next()) {
            System.out.println(rs.getInt("id_clt") + " | " + rs.getString("nom") + " | " + rs.getString("prenom") + " | " + rs.getString(
                "email") + " | " + rs.getString("ville"));
         }
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   /* UPDATE */
   public void updateClient (int id, String nom, String prenom, String email, String cin, String ville) {
      String sql = "UPDATE client SET nom=?, prenom=?, email=?, cin=?, ville=? WHERE id_clt=?";

      try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

         ps.setString(1, nom);
         ps.setString(2, prenom);
         ps.setString(3, email);
         ps.setString(4, cin);
         ps.setString(5, ville);
         ps.setInt(6, id);

         ps.executeUpdate();
         System.out.println("Client mis à jour !");
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   /* DELETE */
   public void deleteClient (int id) {
      String sql = "DELETE FROM client WHERE id_clt=?";

      try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

         ps.setInt(1, id);
         ps.executeUpdate();
         System.out.println("Client supprimé !");
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

}
