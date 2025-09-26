# Sistema de Login Seguro com Spring Boot e MongoDB

Um sistema completo de autenticação e autorização, construído com Spring Boot, Spring Security e MongoDB. Projetado para ser uma solução de segurança robusta e reutilizável para qualquer aplicação web moderna.

---

## Funcionalidades

-   **Autenticação Segura**: Login, Registro e Logout com senhas criptografadas (BCrypt)
-   **Autorização Avançada**: Sistema baseado em perfis (`ROLE_USER` e `ROLE_ADMIN`)
-   **Painel Administrativo**: CRUD completo para gerenciamento de usuários
-   **Interface Moderna**: Design responsivo com Thymeleaf e Bootstrap 5
-   **Segurança Aprimorada**: Controle de tentativas de login e bloqueio de contas
-   **Configuração Flexível**: Sistema de variáveis de ambiente para fácil customização
-   **Validação de Senhas**: Políticas de senha configuráveis (maiúsculas, minúsculas, números, especiais)

---

## Tecnologias Utilizadas

-   **Backend:** Java 17, Spring Boot 3, Spring Security 6, Spring Data MongoDB, Maven
-   **Frontend:** Thymeleaf, Bootstrap 5 & Icons, JavaScript
-   **Banco de Dados:** MongoDB Atlas
-   **Utilitários:** Lombok

---

## Estrutura do Projeto
```
src/main/
├── java/com/loginseguro/loginseguro/
│   ├── config/         # Configurações do Spring (Segurança)
│   ├── controller/     # Controladores MVC
│   ├── dto/            # Data Transfer Objects
│   ├── model/          # Entidades do banco de dados
│   ├── repository/     # Repositórios Spring Data
│   └── service/        # Lógica de negócio
│
└── resources/
    ├── static/         # Arquivos estáticos (CSS, JS)
    └── templates/      # Arquivos Thymeleaf (HTML)
```

---

## Configuração do Ambiente

### Pré-requisitos
-   JDK 17 ou superior
-   Apache Maven 3.6+
-   Conta no MongoDB Atlas

### Passos

1.  **Clone o repositório:**
    ```bash
    git clone https://github.com/zeduescobar/loginseguro.git
    cd loginseguro
    ```

2.  **Configure as variáveis de ambiente:**
    -   Copie o arquivo `env.example` para `.env`
    -   Configure suas credenciais do MongoDB Atlas e outras configurações

    ```bash
    cp env.example .env
    ```

3.  **Edite o arquivo `.env`:**
    ```env
    # Configuração do MongoDB Atlas
    MONGODB_URI=mongodb+srv://usuario:senha@cluster.mongodb.net/loginseguro?retryWrites=true&w=majority
    MONGODB_DATABASE=loginseguro
    
    # Outras configurações...
    ```

---

## Executando a Aplicação

Use o Maven Wrapper para iniciar o servidor:

```bash
./mvnw spring-boot:run
```
A aplicação estará disponível em `http://localhost:8080/loginseguro`.

---

## Guia Rápido de Uso

Um usuário `admin` (senha: `admin123`) é criado automaticamente na primeira inicialização.

-   **Teste como Usuário Comum:** Crie uma conta em `/loginseguro/register` e faça login. Tente acessar `/loginseguro/admin/dashboard` (o acesso será negado).
-   **Teste como Admin:** Faça login com o usuário `admin`. O "Painel Admin" estará visível no menu e todas as funcionalidades de CRUD estarão ativas.

## Configurações Avançadas

O sistema suporta diversas configurações através de variáveis de ambiente:

- **Segurança**: Controle de tentativas de login, duração de bloqueio
- **Senhas**: Políticas de complexidade configuráveis
- **Sessões**: Timeout e limite de sessões simultâneas
- **SSL**: Configuração opcional de HTTPS
- **Logging**: Configuração de arquivos de log

---

## Autor

**José Escobar**

-   [![GitHub](https://img.shields.io/badge/GitHub-100000?style=for-the-badge&logo=github&logoColor=white)](https://github.com/zeduescobar)
-   [![LinkedIn](https://img.shields.io/badge/LinkedIn-0077B5?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/jose-escobar/)

## Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.


