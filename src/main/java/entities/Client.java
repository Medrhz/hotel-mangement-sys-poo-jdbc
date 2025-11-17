package entities;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class Client {
   private int idClt;
   private String nom;
   private String prenom;
   private String email;
   private String cin;
   private String ville;

   // Relation 1,N avec Reservation
   private List<Reservation> reservations;

   // Getters & Setters
}
