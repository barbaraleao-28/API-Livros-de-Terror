# 🕸️ API de Livros de Terror  
**Atividade Spring Boot — Concluída para atividade avaliativa de Java**

> Esta atividade foi desenvolvida após aula de Spring Boot, com intuito de prática e melhor adesão do conhecimento visto.

## 📖 Visão Geral  
API simples desenvolvida em **Spring Boot** para listar livros de terror.  
Os dados são carregados a partir de um arquivo **JSON** localizado no diretório `resources/data` e mantidos **em memória** durante a execução da aplicação.


## ⚙️ Requisitos  
- **Java 21**  
- **Maven 3.9+**  
- **IntelliJ IDEA** (opcional, com SDK configurado para Java 21)


## 🧩 Tecnologias Utilizadas  
- **Spring Boot 3.3.4**  
- **Jackson** (para leitura e mapeamento do arquivo JSON)  
- **Maven** (gerenciamento de dependências e build)  


## 🗂️ Estrutura do Projeto  


API_Livros-de-Terror_Barbara-Leao/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── br/com/fecaf/
        │       ├── App.java
        │       ├── model/
        │       │   └── LivroDeTerror.java
        │       └── controller/
        │           └── LivroDeTerrorController.java
        └── resources/
            ├── application.properties
            └── data/
                └── livros.json


## 🧾 Observações Finais  
- Projeto desenvolvido para fins acadêmicos.  
- Todos os dados são estáticos e armazenados apenas em memória.  
- Ideal como exemplo introdutório de API REST com Spring Boot.
