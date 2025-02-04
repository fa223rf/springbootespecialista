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
	
create table utilizador(
	id uuid primary key,
	login varchar(20) not null unique,
	senha varchar(300) not null,
	roles varchar(100),
	email varchar(100) not null
);

create table client(
	id uuid primary key,
	client_id varchar(150) not null,
	client_secret varchar(300) not null,
	redirect_uri varchar(200) not null,
	scope varchar(50)
);

insert into client(id,client_id,client_secret,redirect_uri,scope)
values( UNHEX(REPLACE(uuid(), "-","")),'client-prod', '$2a$12$j1yShDe4c9LiFs1t9bSuaubPsFm0PF0Qh1LarhwJoGxNXhrwio6Vi','http://localhost:8080/authorized','GERENTE')