create table autor (
	id uuid primary key,
	nome varchar(100) not null,
	data_nascimento date not null,
	nacionalidade varchar(50) not null
);

create table livro (
	id uuid primary key,
	isbn varchar(20) not null unique,
	titulo varchar(150) not null,
	data_publicacao date not null,
	genero varchar(30) not null,
	preco numeric(18,2),
	id_autor uuid not null references autor(id),
	constraint chk_genero check(genero in('FICCAO','FANTASIA','MISTERIO','ROMANCE','BIOGRAFIA','CIENCIA'))
);

alter table autor
	add data_criacao timestamp,
	add data_alteracao timestamp,
	add id_user uuid; -- binary(16)

alter table livro
	add data_criacao timestamp,
	add data_alteracao timestamp,
	add id_user uuid; -- binary(16)