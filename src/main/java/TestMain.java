import dao.*;

public class TestMain {
   public static void main (String[] args) {

      // ======== DAO INSTANCES ========
      ClientDao clientDAO = new ClientDao();
      ChamberDao chambreDAO = new ChamberDao();
      ReservationDAO reservationDAO = new ReservationDAO();
      PaiementDAO paiementDAO = new PaiementDAO();
      HistoriqueDAO historiqueDAO = new HistoriqueDAO();

      System.out.println("\n========== TEST CLIENT ==========");
      clientDAO.addClient("Rhziza", "Mohamed", "mohamed@gmail.com", "X12345", "Oujda");
      clientDAO.addClient("Benali", "Sara", "sara@gmail.com", "Y99887", "Rabat");
      clientDAO.getAllClients();

      System.out.println("\n========== TEST CHAMBRE ==========");
      chambreDAO.addChambre("Single", 200.0, true);
      chambreDAO.addChambre("Double", 350.0, true);
      chambreDAO.getAllChambres();

      System.out.println("\n========== TEST RESERVATION ==========");
      reservationDAO.addReservation(1,   // id_client
          1,   // id_chambre
          "2025-01-10", "2025-01-12");
      reservationDAO.getAllReservations();

      System.out.println("\n========== TEST PAIEMENT ==========");
      paiementDAO.addPaiement(1,     // id_reservation
          350.50, "cash");
      paiementDAO.getAllPaiements();

      System.out.println("\n========== TEST HISTORIQUE ==========");
      historiqueDAO.getAllHistorique();
      System.out.println("\nHistorique de la réservation 1:");
      historiqueDAO.getHistoriqueByReservation(1);
   }
}

