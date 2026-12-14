package controller;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

import annotation.Controller;
import annotation.UrlMap;
import dao.GenericDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Genre;
import model.Patient;
import view.ViewModel;

@Controller
public class PatientController {

    @UrlMap(value = "/patient/form")
    public ViewModel formPatient() 
    throws Exception {
        ViewModel vm = new ViewModel("patient/form");

        List<Patient> patients = GenericDao.findAll(Patient.class);
        List<Genre> genres = GenericDao.findAll(Genre.class);

        vm.setAttribute("patients", patients);
        vm.setAttribute("genres", genres);

        return  vm;
    }
    
    @UrlMap(value = "/patient/add", method = "POST")
    public void addPatient(HttpServletRequest request, HttpServletResponse response) 
    throws IOException, Exception {
        Patient patient = getPatientSaisie(request, response);
        GenericDao.save(patient);
        response.sendRedirect(request.getContextPath() + "/patient/form");
    }

    @UrlMap(value = "/patient/delete", method = "POST")
    public void supprimerPatient(HttpServletRequest request, HttpServletResponse response) 
    throws Exception {
        String patient_id_envoyer = request.getParameter("patient_id");
        verifierValeur(patient_id_envoyer, response);
        int patient_id = Integer.parseInt(patient_id_envoyer);

        Patient patient = GenericDao.findById(Patient.class, patient_id);
        if(patient == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Patient introuvable.");
            return;
        }

        GenericDao.delete(Patient.class, patient_id);
        response.sendRedirect(request.getContextPath() + "/patient/form");
    }

    private Patient getPatientSaisie(HttpServletRequest request, HttpServletResponse response) 
    throws Exception {
        String patient_nom = request.getParameter("nom");
        String patient_prenom = request.getParameter("prenom");
        String patient_naissance_saisie = request.getParameter("naissance");
        String patient_genre_selectionner = request.getParameter("genre");
        String patient_adresse = request.getParameter("adresse");
        String patient_telephone = request.getParameter("telephone");
        String patient_email = request.getParameter("email");
        String patient_profession = request.getParameter("profession");
        
        verifierValeur(patient_nom, response);
        verifierValeur(patient_prenom, response);
        verifierValeur(patient_adresse, response);
        verifierValeur(patient_telephone, response);
        verifierValeur(patient_email, response);
        verifierValeur(patient_profession, response);

        verifierValeur(patient_genre_selectionner, response);
        verifierValeur(patient_naissance_saisie, response);

        Date patient_naissance = Date.valueOf(patient_naissance_saisie);
        int patient_genre = Integer.parseInt(patient_genre_selectionner);

        Patient patient = new Patient(0,patient_nom, patient_prenom, patient_naissance, 
                                    patient_genre, patient_adresse, patient_telephone,
                                    patient_email, patient_profession);

        return patient;
    }

    private void verifierValeur(String val,HttpServletResponse response) 
    throws Exception {
        if(val == null || val.isBlank()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST);
            throw new Exception("Paremetre obligation oublier");
        }
    }

}
