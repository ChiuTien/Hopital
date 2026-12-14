package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import annotation.Controller;
import annotation.UrlMap;
import utils.UtilDb;
import view.ViewModel;

@Controller 
public class Views {
    @UrlMap(value = "/")
    public ViewModel index() {
        ViewModel vm = new ViewModel("index");
        return  vm;
    }
    @UrlMap(value = "/patient/form")
    public ViewModel formPatient() {
        ViewModel vm = new ViewModel("patient/form");
        return  vm;
    }
    
    @UrlMap (value = "/loader")
    public String loader() throws Exception {
        String sql = "SELECT current_database(), version()";
        try (Connection con = UtilDb.getConnect();
        PreparedStatement ps = con.prepareStatement(sql);ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                String dbName = rs.getString(1);
                String pgVersion = rs.getString(2);
                return "OK - Connecté à : " + dbName + " | " + pgVersion;
            }
        } 
        return "Connexion ouverte mais aucune ligne retournée";
    }
}
