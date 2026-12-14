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
    public ViewModel formPatient() throws Exception {
        return afficherPatients(null);
    }

    @UrlMap(value = "/patient/update")
    public ViewModel chargerPatientPourModification(HttpServletRequest request,
            HttpServletResponse response) throws Exception {
        Integer patientId = lirePatientId(request.getParameter("patient_id"), response);
        if (patientId == null) {
            return null;
        }

        Patient patient = GenericDao.findById(Patient.class, patientId);
        if (patient == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Patient introuvable.");
            return null;
        }

        return afficherPatients(patient);
    }
    
    @UrlMap(value = "/patient/add", method = "POST")
    public void addPatient(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Patient patient = getPatientSaisie(request, response, 0);
        if (patient == null) {
            return;
        }

        GenericDao.save(patient);
        response.sendRedirect(request.getContextPath() + "/patient/form");
    }

    @UrlMap(value = "/patient/update", method = "POST")
    public void mettreAJourPatient(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Integer patientId = lirePatientId(request.getParameter("patient_id"), response);
        if (patientId == null) {
            return;
        }

        Patient patientExistant = GenericDao.findById(Patient.class, patientId);
        if (patientExistant == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Patient introuvable.");
            return;
        }

        Patient patient = getPatientSaisie(request, response, patientId);
        if (patient == null) {
            return;
        }

        GenericDao.update(patient);
        response.sendRedirect(request.getContextPath() + "/patient/form");
    }

    @UrlMap(value = "/patient/delete", method = "POST")
    public void supprimerPatient(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Integer patientId = lirePatientId(request.getParameter("patient_id"), response);
        if (patientId == null) {
            return;
        }

        Patient patient = GenericDao.findById(Patient.class, patientId);
        if (patient == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Patient introuvable.");
            return;
        }

        GenericDao.delete(Patient.class, patientId);
        response.sendRedirect(request.getContextPath() + "/patient/form");
    }

    private Patient getPatientSaisie(HttpServletRequest request, HttpServletResponse response,
            int patientId) throws IOException {
        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String naissanceSaisie = request.getParameter("naissance");
        String genreSelectionne = request.getParameter("genre");
        String adresse = request.getParameter("adresse");
        String telephone = request.getParameter("telephone");
        String email = request.getParameter("email");
        String profession = request.getParameter("profession");

        if (estVide(nom) || estVide(prenom) || estVide(naissanceSaisie)
                || estVide(genreSelectionne) || estVide(adresse) || estVide(email)) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Les champs obligatoires doivent être renseignés.");
            return null;
        }

        Date naissance;
        try {
            naissance = Date.valueOf(naissanceSaisie);
        } catch (IllegalArgumentException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "La date de naissance est invalide.");
            return null;
        }

        int genreId;
        try {
            genreId = Integer.parseInt(genreSelectionne);
            if (genreId <= 0) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Le genre sélectionné est invalide.");
                return null;
            }
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Le genre sélectionné est invalide.");
            return null;
        }

        return new Patient(patientId, nom.trim(), prenom.trim(), naissance, genreId, adresse.trim(),
                valeurOptionnelle(telephone), email.trim(), valeurOptionnelle(profession));
    }

    private ViewModel afficherPatients(Patient patientForm) throws Exception {
        ViewModel vm = new ViewModel("patient/form");
        List<Patient> patients = GenericDao.findAll(Patient.class);
        List<Genre> genres = GenericDao.findAll(Genre.class);
        vm.setAttribute("patients", patients);
        vm.setAttribute("genres", genres);
        if (patientForm != null) {
            vm.setAttribute("patientForm", patientForm);
        }
        return vm;
    }

    private Integer lirePatientId(String valeur, HttpServletResponse response) throws IOException {
        if (estVide(valeur)) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "L'identifiant du patient est obligatoire.");
            return null;
        }

        try {
            int patientId = Integer.parseInt(valeur);
            if (patientId <= 0) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "L'identifiant du patient est invalide.");
                return null;
            }
            return patientId;
        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "L'identifiant du patient est invalide.");
            return null;
        }
    }

    private boolean estVide(String valeur) {
        return valeur == null || valeur.isBlank();
    }

    private String valeurOptionnelle(String valeur) {
        return estVide(valeur) ? null : valeur.trim();
    }

}
