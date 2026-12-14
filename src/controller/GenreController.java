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
        ViewModel vm = new ViewModel("genre/form");
        List<Genre> genres = GenericDao.findAll(Genre.class);
        vm.setAttribute("genres", genres);
        return vm;
    }   

    @UrlMap(value = "/genre/send", method = "POST")
    public void addGenre(HttpServletRequest req, HttpServletResponse rep)
    throws Exception, IOException {
        String genre_val = req.getParameter("genre_val");
        if(genre_val == null || genre_val.isBlank()) {
            rep.sendError(HttpServletResponse.SC_BAD_REQUEST);
            return;
        }

        Genre genre = new Genre();
        genre.setGenre_val(genre_val);

        GenericDao.save(genre);

        rep.sendRedirect(req.getContextPath()+"/genre/form");
    }
}
