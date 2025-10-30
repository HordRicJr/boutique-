/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.boutique;

import java.time.LocalDate;
import tg.univlome.epl.dad.boutique.entitie.Employe;
import tg.univlome.epl.dad.boutique.service.EmployeService;

/**
 *
 * @author Hordric
 */
public class Boutique {

    public static void main(String[] args) {
        
      
        Employe employe1 = new Employe(1, "ASSOUN", "Rodrigue", LocalDate.of(2004, 6, 6));
        Employe employe2 = new Employe(2, "WOROU", "Jude", LocalDate.of(2006, 12, 20));
        Employe employe3 = new Employe(1, "KOUMONDJI", "Timothée", LocalDate.of(2007, 07, 14));

        EmployeService service = EmployeService.getInstance();

       
        service.ajouter(employe1);
        service.ajouter(employe2);

        for (Employe emp : service.lister()) {
            System.out.println(emp);
        }
        

        service.modifier(employe3);

        for (Employe emp : service.lister()) {
            System.out.println(emp);
        }


        Employe trouve = service.trouver(1);
        if (trouve != null) {
            System.out.println("Employé trouvé : " + trouve);
        }

        System.out.println("Nombre d'employés : " + service.compter());

        service.supprimer(2); 

        for (Employe emp : service.lister()) {
            System.out.println(emp);
        }
        System.out.println("Nombre d'employés : " + service.compter());
    }
}
