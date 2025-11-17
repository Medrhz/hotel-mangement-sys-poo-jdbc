package entities;

import java.util.ArrayList;
import java.util.Date;

public class Main {
   public static void main (String[] args) {


      // 1) CREATION CLIENT
      Client client = new Client();
      client.setIdClt(1);
      client.setNom("Rhziza");
      client.setPrenom("Mohamed");
      client.setEmail("test@gmail.com");
      client.setCin("EE12345");
      client.setVille("Gorrama");
      client.setReservations(new ArrayList<>());


      // 2) CREATION CHAMBER
      Chamber chamber = new Chamber();
      chamber.setIdCmr(10);
      chamber.setType("Suite");
      chamber.setDisponible(true);
      chamber.setReservations(new ArrayList<>());


      // 3) CREATION RESERVATION
      Reservation reservation = new Reservation();
      reservation.setIdRes(100);
      reservation.setDateDebut(new Date());
      reservation.setDateDepart(new Date());
      reservation.setStatus("Confirmée");

      // Relations
      reservation.setClient(client);
      reservation.setChamber(chamber);
      reservation.setHistoriques(new ArrayList<>());

      // Ajouter reservation à Client et Chamber
      client.getReservations().add(reservation);
      chamber.getReservations().add(reservation);


      // 4) CREATION PAIEMENT (1-1)

      Paiement paiement = new Paiement();
      paiement.setIdPmt(500);
      paiement.setMontant(1200.50);
      paiement.setModePmt("Carte bancaire");

      // Relation
      paiement.setReservation(reservation);
      reservation.setPaiement(paiement);


      // 5) CREATION HISTORIQUES (1-N)
      Historique h1 = new Historique();
      h1.setIdHis(1);
      h1.setType("Création");
      h1.setMotif("Réservation créée");
      h1.setReservation(reservation);

      Historique h2 = new Historique();
      h2.setIdHis(2);
      h2.setType("Modification");
      h2.setMotif("Changement de date");
      h2.setReservation(reservation);

      // Ajouter historique à Reservation
      reservation.getHistoriques().add(h1);
      reservation.getHistoriques().add(h2);


      // 6) AFFICHAGE TEST
      System.out.println("Client: " + client.getNom() + " " + client.getPrenom());
      System.out.println("Chambre: " + chamber.getType());
      System.out.println("Réservation Status: " + reservation.getStatus());
      System.out.println("Paiement: " + paiement.getMontant() + " MAD");
      System.out.println("Historiques:");

      for (Historique hist : reservation.getHistoriques()) {
         System.out.println(" - " + hist.getType() + " | " + hist.getMotif());
      }
   }
}
