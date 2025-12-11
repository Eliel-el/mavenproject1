package com.jakarta.udb.mavenproject1.controllers;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named("navigationController")
@RequestScoped
public class NavigationController {

    public String lieux() {
        return "pages/lieu";   // renvoie vers ajouter.xhtml
    }

    public String home() {
        return "home";   // renvoie vers visiter.xhtml
    }

    public String voirApropos() {
        return "pages/a_propos";  // renvoie vers a_propos.xhtml
    }
    
}
