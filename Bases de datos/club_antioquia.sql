create database club_antioquia
use club_antioquia

create table Acud
(	Id_Acud varchar (10) primary key not null,
	P_Nom_Acud varchar (10) not null,
	S_Nom_Acud varchar (10),
	P_Ape_Acud varchar (10) not null,
	S_Ape_Acud varchar (10),
	Dir_Acud varchar (30) not null,
	Tel_Acud varchar (10) not null,
)

create table entr
(	Id_entr varchar (10) primary key not null,
	P_Nom_entr varchar (10) not null,
	S_Nom_entr varchar (10),
	P_Ape_entr varchar (10) not null,
	S_Ape_entr varchar (10),
	Dir_entr varchar (30) not null,
	Tel_entr varchar (10) not null,
)

create table cat
(	Id_cat varchar (4) primary key not null,
	Nom_cat varchar (15) not null,
	Desc_cat varchar (30) not null,
)

create table deportista
(	Id_dep varchar (10) primary key not null,
	P_Nom_dep varchar (10) not null,
	S_Nom_dep varchar (10),
	P_Ape_dep varchar (10) not null,
	S_Ape_dep varchar (10),
	Dir_dep varchar (30) not null,
	Tel_dep varchar (10) not null,
	Id_Acud varchar (10) not null,
	constraint PK_Aacud foreign key (Id_Acud) references acudiente (Id_Acud),
	Id_entr varchar (10) not null,
	constraint PK_Entr foreign key (Id_entr) references entrenador (Id_entr),
	Id_cat varchar (4) not null,
	constraint PK_Cat foreign key (Id_cat) references categoria (Id_cat),
)

create table camp
(	Id_dep varchar (10) not null,
	Fec_camp date not null,
	primary key (Id_dep, Fec_camp),
	Nom_camp varchar (20) not null,
	Pais_camp varchar (20) not null,
	Ciud_camp varchar (20) not null,
	Tip_camp varchar (20) not null,
	puesto int not null,
	constraint PK_dep foreign key (Id_dep) references deportista (Id_dep),
)