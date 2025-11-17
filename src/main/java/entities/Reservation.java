package entities;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@Getter
@Setter

public class Reservation {
   private int idRes;
   private Date dateDebut;
   private Date dateDepart;
   private String status;

   // Relation avec Client : N → 1
   private Client client;

   // Relation avec Chamber : N → 1
   private Chamber chamber;

   // Relation avec Paiement : 0,1 → 1
   private Paiement paiement;

   // Nouvelle relation modifiée avec Historique : 1 → N
   private List<Historique> historiques;

   // Getters & Setters
}

