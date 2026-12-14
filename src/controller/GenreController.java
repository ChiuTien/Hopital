package controller;

import java.io.IOException;
import java.util.List;

import annotation.Controller;
import annotation.UrlMap;
import dao.GenericDao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Genre;
import view.ViewModel;

@Controller
public class GenreController {

    @UrlMap(value = "/genre/form")
    public ViewModel formulaireGenre() throws Exception {
        return afficherGenres(null);
    }

    @UrlMap(value = "/genre/edit")
    public ViewModel modifierGenre(HttpServletRequest req, HttpServletResponse rep) throws Exception {
        Integer genreId = lireGenreId(req.getParameter("genre_id"), rep);
        if (genreId == null) {
            return null;
        }

        Genre genre = GenericDao.findById(Genre.class, genreId);
        if (genre == null) {
            rep.sendError(HttpServletResponse.SC_NOT_FOUND, "Genre introuvable.");
            return null;
        }

        return afficherGenres(genre);
    }

    @UrlMap(value = "/genre/send", method = "POST")
    public void addGenre(HttpServletRequest req, HttpServletResponse rep) throws Exception {
        String genreVal = req.getParameter("genre_val");
        if (genreVal == null || genreVal.isBlank()) {
            rep.sendError(HttpServletResponse.SC_BAD_REQUEST, "Le nom du genre est obligatoire.");
            return;
        }

        Genre genre = new Genre();
        genre.setGenre_val(genreVal.trim());
        GenericDao.save(genre);

        rep.sendRedirect(req.getContextPath() + "/genre/form");
    }

    @UrlMap(value = "/genre/update", method = "POST")
    public void mettreAJourGenre(HttpServletRequest req, HttpServletResponse rep) throws Exception {
        Integer genreId = lireGenreId(req.getParameter("genre_id"), rep);
        if (genreId == null) {
            return;
        }

        String genreVal = req.getParameter("genre_val");
        if (genreVal == null || genreVal.isBlank()) {
            rep.sendError(HttpServletResponse.SC_BAD_REQUEST, "Le nom du genre est obligatoire.");
            return;
        }

        Genre genre = GenericDao.findById(Genre.class, genreId);
        if (genre == null) {
            rep.sendError(HttpServletResponse.SC_NOT_FOUND, "Genre introuvable.");
            return;
        }

        genre.setGenre_val(genreVal.trim());
        GenericDao.update(genre);
        rep.sendRedirect(req.getContextPath() + "/genre/form");
    }

    @UrlMap(value = "/genre/delete", method = "POST")
    public void supprimerGenre(HttpServletRequest req, HttpServletResponse rep) throws Exception {
        Integer genreId = lireGenreId(req.getParameter("genre_id"), rep);
        if (genreId == null) {
            return;
        }

        Genre genre = GenericDao.findById(Genre.class, genreId);
        if (genre == null) {
            rep.sendError(HttpServletResponse.SC_NOT_FOUND, "Genre introuvable.");
            return;
        }

        GenericDao.delete(Genre.class, genreId);
        rep.sendRedirect(req.getContextPath() + "/genre/form");
    }

    private ViewModel afficherGenres(Genre genreForm) throws Exception {
        ViewModel vm = new ViewModel("genre/form");
        List<Genre> genres = GenericDao.findAll(Genre.class);
        vm.setAttribute("genres", genres);
        if (genreForm != null) {
            vm.setAttribute("genreForm", genreForm);
        }
        return vm;
    }

    private Integer lireGenreId(String valeur, HttpServletResponse rep) throws IOException {
        if (valeur == null || valeur.isBlank()) {
            rep.sendError(HttpServletResponse.SC_BAD_REQUEST, "L'identifiant du genre est obligatoire.");
            return null;
        }

        try {
            int genreId = Integer.parseInt(valeur);
            if (genreId <= 0) {
                rep.sendError(HttpServletResponse.SC_BAD_REQUEST, "L'identifiant du genre doit être positif.");
                return null;
            }
            return genreId;
        } catch (NumberFormatException e) {
            rep.sendError(HttpServletResponse.SC_BAD_REQUEST, "L'identifiant du genre est invalide.");
            return null;
        }
    }
}
