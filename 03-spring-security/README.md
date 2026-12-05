# 03 - Spring Security App

Spring Boot application demonstrating Spring Security core architecture, `SecurityFilterChain` configuration, and JWT authentication.

## Topics Covered

### Part 1: Core Spring Security & Web Security Config
- Internal working of Spring Security & core components (`UserDetails`, `UserDetailsService`, `PasswordEncoder`, `AuthenticationManager`)
- Configuring `SecurityFilterChain` in `WebSecurityConfig` with stateless session management and route-level authorization

### Part 2: JWT Authentication & Request Filtering
- Creating and verifying JWT access tokens in `JwtService` using HMAC-SHA keys (`jjwt`)
- Implementing `/auth/signup` and `/auth/login` endpoints (`AuthController`, `AuthService`, `LoginResponseDto`)
- Authenticating incoming requests via `JwtAuthFilter` (`OncePerRequestFilter`) registered before `UsernamePasswordAuthenticationFilter`
