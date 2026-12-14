<%@ page import="java.util.List, model.Genre, model.Patient" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Formulaire patient</title>
</head>
<body>
    <main>
        <section id="formulaire-patient">
            <form action="<%= request.getContextPath() %>/patient/add" method="post">
                <fieldset>
                    <legend>Information</legend>
                    <p>
                        <label for="nom">Nom:</label><br>
                        <input type="text" name="nom" id="nom" required>
                    </p>
                    <p>
                        <label for="prenom">Prenom:</label><br>
                        <input type="text" name="prenom" id="prenom" required>
                    </p>
                    <p>
                        <label for="naissance">Date de naissance:</label><br>
                        <input type="date" name="naissance" id="naissance" required>
                    </p>
                    <p>
                        <label for="genre">Genre (identifiant):</label><br>
                        <select name="genre" id="genre">
                            <% 
                                Object genres = request.getAttribute("genres");
                                if(genres instanceof List<?> && !((List<?>)genres).isEmpty()) {
                                    for(Object g : (List<?>) genres) {
                                        Genre genre = (Genre) g;
                            %>
                            <option value="<%= genre.getGenre_id() %>"><%= genre.getGenre_val() %></option>
                            <% 
                                   }
                                } else {
                            %>
                            <option value="0">Aucun genre detecter</option>
                            <%  } %>
                        </select>
                    </p>
                    <p>
                        <label for="adresse">Adresse:</label><br>
                        <textarea name="adresse" id="adresse" required></textarea>
                    </p>
                    <p>
                        <label for="telephone">Telephone:</label><br>
                        <input type="tel" name="telephone" id="telephone">
                    </p>
                    <p>
                        <label for="email">E-mail:</label><br>
                        <input type="email" name="email" id="email" required>
                    </p>
                    <p>
                        <label for="profession">Profession:</label><br>
                        <input type="text" name="profession" id="profession">
                    </p>
                    <button type="submit">Enregistrer</button>
                </fieldset>
            </form>
        </section>

        <section id="list-patient">
            <h2>Liste des patients</h2>
            <table>
                <thead>
                    <tr>
                        <th scope="col">ID</th>
                        <th scope="col">Nom</th>
                        <th scope="col">Prenom</th>
                        <th scope="col">Date de naissance</th>
                        <th scope="col">Genre</th>
                        <th scope="col">Adresse</th>
                        <th scope="col">Telephone</th>
                        <th scope="col">E-mail</th>
                        <th scope="col">Profession</th>
                        <th scope="col">Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <% 
                        Object patients = request.getAttribute("patients");
                        if(patients instanceof List<?> && !((List<?>)patients).isEmpty()) {
                            for(Object p : (List<?>)patients) {
                                Patient patient = (Patient) p;
                    %>
                    <tr>
                        <td><%= patient.getPatient_id() %></td>
                        <td><%= patient.getPatient_nom() %></td>
                        <td><%= patient.getPatient_prenom() %></td>
                        <td><%= patient.getPatient_naissance() %></td>
                        <td><%= patient.getPatient_genre() %></td>
                        <td><%= patient.getPatient_adresse() %></td>
                        <td><%= patient.getPatient_telephone() %></td>
                        <td><%= patient.getPatient_email() %></td>
                        <td><%= patient.getPatient_profession() %></td>
                        <td>   
                            <form action="<%= request.getContextPath() %>/patient/update" method="get">
                                <input type="hidden" name="patient_id" value="<%= patient.getPatient_id() %>">
                                <button type="submit">Modifier</button>
                            </form>
                            <form action="<%= request.getContextPath() %>/patient/delete" method="post">
                                <input type="hidden" name="patient_id" value="<%= patient.getPatient_id() %>">
                                <button type="submit"
                                        onclick="return confirm('Voulez-vous vraiment supprimer ce patient ?');">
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
                        <td colspan="3">Aucun patient a afficher.</td>
                    </tr>
                    <%  } %>
                </tbody>
            </table>
        </section>
    </main>
</body>
</html>