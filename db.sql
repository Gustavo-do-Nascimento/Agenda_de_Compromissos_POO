create table tb_contatos(
  id serial primary key,
  nome varchar(30),
  email varchar(100),
  celular varchar(15)
);

create table tb_locais(
  id serial primary key,
  nome varchar(50),
  endereco varchar(150),
  nome_responsavel varchar(50),
  celular_responsavel varchar(15),
  email_responsavel varchar(100)
);

create table tb_compromissos(
  id serial primary key,
  id_contato int not null,
  id_local int not null,
  data varchar(15),
  hora varchar(10),
  observacao varchar(255),
  constraint fk_compromisso_contato foreign key (id_contato) references tb_contatos(id),
  constraint fk_compromisso_local foreign key (id_local) references tb_locais(id)
);
