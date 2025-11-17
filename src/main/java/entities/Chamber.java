package entities;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Chamber {
   private int idCmr;
   private String type;
   private boolean disponible;

   // Relation 1,N avec Reservation
   private List<Reservation> reservations;

   // Getters & Setters
}

