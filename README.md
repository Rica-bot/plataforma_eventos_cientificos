Plataforma de Gestão de Eventos Científicos

Aplicação web em Java com Spring Boot para registar participantes e eventos científicos. Projeto em desenvolvimento, feito para fins académicos.

Funcionalidades

• Registar e listar participantes
• Registar e listar eventos

Tecnologias

• Java 27
• Spring Boot 4.2.1
• Spring Data JPA (com SQL escrito à mão)
• Base de dados H2 (em memória)
• Maven
• HTML

Como executar

1. Ter o JDK 27 instalado.
2. Na pasta do projeto, correr no Windows:
.\mvnw spring-boot:run
3. Abrir o navegador em http://localhost:8080.

Endereços

Endereço 	O que faz
/registo.html 	Formulário de registo de participantes
/participantes 	Lista os participantes
/registo-evento.html 	Formulário de registo de eventos
/eventos 	Lista os eventos
/h2-console 	Consola da base de dados

Para entrar na consola H2: JDBC URL jdbc:h2:mem:eventos, utilizador sa, sem palavra-passe.

Nota: os dados ficam em memória e apagam-se quando a aplicação reinicia.

Próximos passos

• Inscrever participantes em eventos
• Tratar o registo de emails repetidos
• Guardar os dados de forma permanente