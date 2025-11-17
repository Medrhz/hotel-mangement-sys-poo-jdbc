package entities;

import lombok.Getter;
import lombok.Setter;

// Getters & Setters
@Getter
@Setter

public class Historique {
   private int idHis;
   private String type;
   private String motif;
   // Relation N → 1 avec Reservation
   private Reservation reservation;

}

