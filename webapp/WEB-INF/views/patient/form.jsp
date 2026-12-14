<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Formulaire patient</title>
</head>
<body>
    <main>
        <section id="list-patient">            
        </section>
        <section id="formulaire-patient">
            <form action="#" method="post">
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
                        <input type="number" name="genre" id="genre" min="1" required>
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
    </main>
</body>
</html>