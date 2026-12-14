create table genre(
    genre_id    serial PRIMARY KEY,
    genre_val   text not null
);

create table patient (
    patient_id          serial PRIMARY KEY,
    patient_nom         text not null,
    patient_prenom      text not null,
    patient_naissance   date not null,
    patient_genre       int not null,
    patient_adresse     text not null,
    patient_telephone   text,
    patient_email       text not null,
    patient_profession  text,

    Foreign Key (patient_genre) REFERENCES genre(genre_id)
);