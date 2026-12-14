<%@ page import="java.util.List, model.Genre" %>
<%!
    private String escapeHtml(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
%>
<%
    Genre genreForm = (Genre) request.getAttribute("genreForm");
    boolean modification = genreForm != null;
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gestion des genres</title>
</head>
<body>
    <main>
        <section id="formulaire-genre">
            <h1>Gestion des genres</h1>
            <form action="<%= request.getContextPath() %><%= modification ? "/genre/update" : "/genre/send" %>" method="post">
                <fieldset>
                    <legend>Ajouter ou modifier un genre</legend>
                    <% if (modification) { %>
                    <input type="hidden" name="genre_id" value="<%= genreForm.getGenre_id() %>">
                    <% } %>
                    <p>
                        <label for="genre-val">Nom du genre:</label><br>
                        <input type="text" name="genre_val" id="genre-val"
                               value="<%= modification ? escapeHtml(genreForm.getGenre_val()) : "" %>" required>
                    </p>
                    <button type="submit"><%= modification ? "Mettre à jour" : "Enregistrer" %></button>
                    <% if (modification) { %>
                    <a href="<%= request.getContextPath() %>/genre/form">Annuler</a>
                    <% } else { %>
                    <button type="reset">Effacer</button>
                    <% } %>
                </fieldset>
            </form>
        </section>

        <section id="liste-genres">
            <h2>Liste des genres</h2>
            <table>
                <thead>
                    <tr>
                        <th scope="col">Identifiant</th>
                        <th scope="col">Genre</th>
                        <th scope="col">Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        Object genresAttribute = request.getAttribute("genres");
                        if (genresAttribute instanceof List<?> && !((List<?>) genresAttribute).isEmpty()) {
                            for (Object item : (List<?>) genresAttribute) {
                                Genre genre = (Genre) item;
                    %>
                    <tr>
                        <td><%= genre.getGenre_id() %></td>
                        <td><%= escapeHtml(genre.getGenre_val()) %></td>
                        <td>
                            <form action="<%= request.getContextPath() %>/genre/edit" method="get">
                                <input type="hidden" name="genre_id" value="<%= genre.getGenre_id() %>">
                                <button type="submit">Modifier</button>
                            </form>
                            <form action="<%= request.getContextPath() %>/genre/delete" method="post">
                                <input type="hidden" name="genre_id" value="<%= genre.getGenre_id() %>">
                                <button type="submit"
                                        onclick="return confirm('Voulez-vous vraiment supprimer ce genre ?');">
                                    Supprimer
                                </button>
                            </form>
                        </td>
                    </tr>
                    <%
                            }
                        } else {
                    %>
                    <tr>
                        <td colspan="3">Aucun genre à afficher.</td>
                    </tr>
                    <%
                        }
                    %>
                </tbody>
            </table>
        </section>
    </main>
</body>
</html>