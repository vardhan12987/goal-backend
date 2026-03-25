package com.goal.dto;
public class JwtResponse {
    private String token;
    private String type = "Bearer";
    private Long id;
    private String username;
    private String email;
    private String role;
    public JwtResponse() {}
    public String getToken() { return token; }
    public String getType() { return type; }
    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public void setToken(String v) { this.token = v; }
    public void setType(String v) { this.type = v; }
    public void setId(Long v) { this.id = v; }
    public void setUsername(String v) { this.username = v; }
    public void setEmail(String v) { this.email = v; }
    public void setRole(String v) { this.role = v; }
    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private final JwtResponse r = new JwtResponse();
        public Builder token(String v) { r.token = v; return this; }
        public Builder id(Long v) { r.id = v; return this; }
        public Builder username(String v) { r.username = v; return this; }
        public Builder email(String v) { r.email = v; return this; }
        public Builder role(String v) { r.role = v; return this; }
        public JwtResponse build() { return r; }
    }
}
