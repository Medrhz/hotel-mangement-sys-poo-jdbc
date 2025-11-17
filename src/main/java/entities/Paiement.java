package entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Paiement {
   private int idPmt;
   private double montant;
   private String modePmt;

   // Relation 1,1 avec Reservation
   private Reservation reservation;

   // Getters & Setters
}

