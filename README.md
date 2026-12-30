# Game Catalog API

API REST em Spring Boot para gerir um catálogo de videojogos e organizá-los em listas ordenáveis.

## Tecnologias
Java, Spring Boot 4, Spring Data JPA, Bean Validation, H2, PostgreSQL, JUnit, Mockito, Swagger

## O que acrescentei
- CRUD completo de jogos, incluindo a remoção das ligações às listas antes de apagar
- Erros padronizados: 404 para recurso inexistente e 400 com a mensagem de cada campo inválido
- Injecção de dependências por construtor
- Testes com JUnit e Mockito (service) e MockMvc (controller)
- Documentação interactiva com Swagger

## Origem do projecto
A base (modelo de domínio, dados iniciais, consultas, reordenação e CORS) vem do **Intensivão Java Spring**, do professor **Nélio Alves** (DevSuperior).

## Como correr
```bash
git clone https://github.com/Ferson-Mula/game-catalog.git
cd game-catalog
./mvnw spring-boot:run
```
No Windows, usa `.\mvnw spring-boot:run`.

Por omissão usa o perfil `test`, com base de dados H2 em memória.

Documentação: http://localhost:8080/swagger-ui/index.html

## Endpoints
| Método | Caminho | Descrição |
|---|---|---|
| GET | /games | Lista os jogos |
| GET | /games/{id} | Detalhes de um jogo |
| POST | /games | Cria um jogo |
| PUT | /games/{id} | Actualiza um jogo |
| DELETE | /games/{id} | Apaga um jogo |
| GET | /lists | Lista as listas |
| GET | /lists/{listId}/games | Jogos de uma lista |
| POST | /lists/{listId}/replacement | Reordena uma lista |

## Testes
```bash
./mvnw test
```