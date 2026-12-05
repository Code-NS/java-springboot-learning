# SecurityApp — Spring Security, JWT & OAuth2

A Spring Boot REST API demonstrating end-to-end authentication, authorization, and session management using **Spring Security 6**, **JWT (Access & Refresh Tokens)**, **Google/GitHub/Facebook OAuth2**, and **Role-Based Access Control (RBAC)**.

## Key Features & Architecture

1. **Core Spring Security & Filter Chain (`WebSecurityConfig`)**
   - Stateless session management (`SessionCreationPolicy.STATELESS`)
   - Custom `UserDetails` & `UserDetailsService` backed by JPA (`User`, `UserRepository`)
   - BCrypt password encoding (`PasswordEncoder`) and `AuthenticationManager` configuration

2. **JWT Authentication (`JwtService`, `JwtAuthFilter`)**
   - HMAC-SHA key signing & verification with `jjwt`
   - Access token & long-lived refresh token generation
   - Custom `OncePerRequestFilter` (`JwtAuthFilter`) extracting `Bearer` tokens and populating `SecurityContextHolder`

3. **Signup, Login & Refresh Endpoints (`AuthController`, `AuthService`)**
   - `POST /auth/signup` — Registers a new user with encrypted password and roles
   - `POST /auth/login` — Authenticates credentials, issues access & refresh tokens, and stores refresh token in an `HttpOnly` cookie
   - `POST /auth/refresh` — Validates cookie refresh token against active sessions and issues a fresh access token

4. **Security Exception Handling (`GlobalExceptionHandler`)**
   - Delegates filter-chain exceptions via `HandlerExceptionResolver`
   - Unified `ApiError` responses for `AuthenticationException`, `JwtException`, and `ResourceNotFoundException`

5. **OAuth2 Login (`OAuth2SuccessHandler`)**
   - Supports external OAuth2 login providers (Google, GitHub, Facebook)
   - Automatically provisions new users and issues JWT access/refresh tokens upon OAuth2 success

6. **Session Management (`SessionService`, `Session`)**
   - Tracks active user sessions in the database
   - Enforces a concurrent session limit (evicting the least recently used session)

7. **Role-Based Authorization (`Role`)**
   - Supports `USER`, `CREATOR`, and `ADMIN` roles
   - Public `GET /posts/**` endpoints; `POST /posts/**` restricted to `ADMIN` and `CREATOR` roles

## Configuration

Set the following environment variables (or configure defaults in `application.properties` / `application.yml`):

```bash
export DB_PASSWORD=your_mysql_password
export JWT_SECRET_KEY=your_256_bit_secret_key
export GOOGLE_CLIENT_ID=your_google_client_id
export GOOGLE_CLIENT_SECRET=your_google_client_secret
```

## Running Tests

```bash
mvn test
```
