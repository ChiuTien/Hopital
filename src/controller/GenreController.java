package controller;

import annotation.Controller;
import annotation.UrlMap;
import view.ViewModel;

@Controller
public class GenreController {
    @UrlMap(value = "/genre/form")
    public ViewModel formulaireGenre() {
        ViewModel vm = new ViewModel("genre/form");
        return vm;
    }   
}
