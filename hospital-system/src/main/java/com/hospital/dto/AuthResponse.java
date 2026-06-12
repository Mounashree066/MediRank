package com.hospital.dto;

public class AuthResponse {
    private String token;
    private String email;
    private String name;
    private String role;

    public AuthResponse() {}

    public AuthResponse(String token, String email,
                        String name, String role) {
        this.token = token;
        this.email = email;
        this.name = name;
        this.role = role;
    }

    public String getToken() { return token; }
    public String getEmail() { return email; }
    public String getName() { return name; }
    public String getRole() { return role; }

    public void setToken(String token) { this.token = token; }
    public void setEmail(String email) { this.email = email; }
    public void setName(String name) { this.name = name; }
    public void setRole(String role) { this.role = role; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String token;
        private String email;
        private String name;
        private String role;

        public Builder token(String t) { this.token = t; return this; }
        public Builder email(String e) { this.email = e; return this; }
        public Builder name(String n) { this.name = n; return this; }
        public Builder role(String r) { this.role = r; return this; }

        public AuthResponse build() {
            return new AuthResponse(token, email, name, role);
        }
    }
}