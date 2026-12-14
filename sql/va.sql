insert into patient (etat_civile) values ('Harena') ;
insert int ADDo patient (etat_civile) values ('Dino') ;

alter table patient drop column etat_civile ;
ALTER TABLE patient ADD COLUMN nom VARCHAR(100);
ALTER TABLE patient ADD COLUMN prenom VARCHAR(100);
ALTER TABLE patient ADD COLUMN date_naissance DATE;
ALTER TABLE patient ADD COLUMN sexe VARCHAR(10);
ALTER TABLE patient ADD COLUMN adresse TEXT;
ALTER TABLE patient ADD COLUMN telephone VARCHAR(20);
ALTER TABLE patient ADD COLUMN email VARCHAR(150);
ALTER TABLE patient ADD COLUMN profession VARCHAR(100);


INSERT INTO patient (nom, prenom, date_naissance, sexe, adresse, telephone, email, profession)
VALUES
('Rakoto', 'Harena', '2000-05-12', 'Femme', 'Antananarivo', '0341234567', 'harena@gmail.com', 'Enseignante'),

('Randria', 'Dino', '1998-11-23', 'Homme', 'Toamasina', '0321234567', 'dino@gmail.com', 'Informaticien'),

('Razanamasy', 'Mialy', '2002-03-15', 'Femme', 'Antsirabe', '0331234567', 'mialy@gmail.com', 'Étudiante'),

('Andriamihaja', 'Toky', '1995-08-30', 'Homme', 'Fianarantsoa', '0347654321', 'toky@gmail.com', 'Commerçant');

delete from patient where id = 1 ; 


create table role (
    id int AUTO_INCREMENT PRIMARY key , 
    libelle VARCHAR(100) 
)

INSERT INTO role (libelle) VALUES
('medecin'),
('patient');

create table Login (
    id int AUTO_INCREMENT PRIMARY KEY , 
    login VARCHAR(100) , 
    Mdp VARCHAR(100) , 
    idRole int , 
    Foreign Key (idRole) REFERENCES role (id)
);

INSERT INTO Login (login, Mdp, idRole)
VALUES ('admin', 'login123', 2);