package dao;

import utility.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ChamberDao {
   /* CREATE */
   public void addChambre (String type, double tarif, boolean disponible) {
      String sql = "INSERT INTO chambre(type, tarif, disponible) VALUES (?, ?, ?)";

      try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
         try {

         } catch (Exception e) {
            System.out.println(e.getMessage());
         }
         ps.setString(1, type);
         ps.setDouble(2, tarif);
         ps.setBoolean(3, disponible);

         ps.executeUpdate();
         System.out.println("Chambre ajoutée !");
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   /* READ ALL */
   public void getAllChambres () {
      String sql = "SELECT * FROM chambre";

      try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

         while (rs.next()) {
            System.out.println(rs.getInt("id_cmr") + " | " + rs.getString("type") + " | " + rs.getDouble("tarif") + " | " + ( rs.getBoolean(
                "disponible") ? "Disponible" : "Occupée" ));
         }
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   /* UPDATE */
   public void updateChambre (int id, String type, double tarif, boolean disponible) {
      String sql = "UPDATE chambre SET type=?, tarif=?, disponible=? WHERE id_cmr=?";

      try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

         ps.setString(1, type);
         ps.setDouble(2, tarif);
         ps.setBoolean(3, disponible);
         ps.setInt(4, id);

         ps.executeUpdate();
         System.out.println("Chambre modifiée !");
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

   /* DELETE */
   public void deleteChambre (int id) {
      String sql = "DELETE FROM chambre WHERE id_cmr=?";

      try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

         ps.setInt(1, id);
         ps.executeUpdate();

         System.out.println("Chambre supprimée !");
      } catch (Exception e) {
         e.printStackTrace();
      }
   }

}
