/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.univlome.epl.dad.boutique.service;

import tg.univlome.epl.dad.boutique.entitie.Achat;

/**
 *
 * @author Hordric
 */
public class AchatService extends GenericService<Achat>{
    private static AchatService instance;
    
    private AchatService() {
        
    }
    
    public static AchatService getInstance(){
        if (instance == null){
            instance = new AchatService();
        }
        return instance;
    }

    @Override
    public void supprimer(Integer id) {
        elements.removeIf(achat -> achat.getId() == id);
    }

    @Override
    public Achat trouver(Integer id) {
        for (Achat achat : elements) {
            if (achat.getId() == id) {
                return achat;
            }
        }
        return null;
    }
    
}
    
