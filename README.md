# Sistema_Clinica
O Sistema Clínica é um sistema simples desenvolvido em Java para o gerenciamento de pacientes.

Cada paciente possui:

- Nome
- Idade
- CPF (identificador único)
- Telefone

O sistema permite:

- cadastrar pacientes;
- pesquisar pacientes pelo CPF;
- remover pacientes;
- listar todos os pacientes;
- salvar os dados em arquivo;
- recuperar os dados salvos.

Os pacientes são armazenados em um Map<String, Paciente>, utilizando o CPF como chave.

A persistência é realizada através de serialização de objetos utilizando ObjectOutputStream e ObjectInputStream.