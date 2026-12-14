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
            <form action="#" method="post">
                <fieldset>
                    <legend>Ajouter ou modifier un genre</legend>
                    <p>
                        <label for="genre-val">Nom du genre:</label><br>
                        <input type="text" name="genre_val" id="genre-val" required>
                    </p>
                    <button type="submit">Enregistrer</button>
                    <button type="reset">Effacer</button>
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
                    <tr>
                        <td>1</td>
                        <td>Masculin</td>
                        <td>
                            <button type="button">Modifier</button>
                            <button type="button">Supprimer</button>
                        </td>
                    </tr>
                    <tr>
                        <td>2</td>
                        <td>Féminin</td>
                        <td>
                            <button type="button">Modifier</button>
                            <button type="button">Supprimer</button>
                        </td>
                    </tr>
                </tbody>
            </table>
        </section>
    </main>
</body>
</html>