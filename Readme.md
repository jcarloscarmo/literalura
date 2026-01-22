# 📚 Literalura - Catálogo de Livros

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3-green)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-DB-blue)

Uma aplicação de **Linha de Comando (CLI)** para gerenciamento de catálogo de livros, que consome a API externa [Gutendex](https://gutendex.com/), persiste dados relacionais (Livro/Autor) e apresenta estatísticas e rankings.

## 🔨 Funcionalidades

- **Busca e Persistência:** Consome a API externa para buscar livros e salva automaticamente no banco de dados.
- **Listagem Inteligente:** Filtros por idioma, Top 10 downloads e autores vivos em determinado ano.
- **Busca de Autores:** Consulta no banco de dados por nome (parcial e case-insensitive).
- **Estatísticas:** Gera métricas (média, máximo, mínimo) dos downloads utilizando `DoubleSummaryStatistics`.
- **Integridade de Dados:** Lógica de negócio que impede a duplicação de autores e livros no banco.

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Java 17
- **Framework:** Spring Boot (Spring Data JPA)
- **Banco de Dados:** PostgreSQL
- **Ferramentas:** Jackson (JSON), Hibernate (ORM).

## 🏁 Como Rodar

1. Clone o repositório.
2. Crie um banco de dados no PostgreSQL (ex: `literalura`).
3. Atualize o arquivo `src/main/resources/application.properties` com suas credenciais do PostgreSQL.
4. Execute a classe `LiteraluraApplication`.
5. O menu interativo aparecerá diretamente no **Terminal/Console** da sua IDE.