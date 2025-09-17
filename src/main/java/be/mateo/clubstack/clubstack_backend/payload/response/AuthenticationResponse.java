package be.mateo.clubstack.clubstack_backend.payload.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AuthenticationResponse {
    private String email;

    @JsonProperty("access_token")
    private String accessToken;
    @JsonProperty("token_type")
    private String tokenType;

    public AuthenticationResponse(String email, String accessToken) {
        this.email = email;
        this.accessToken = accessToken;
        this.tokenType = "BEARER";
    }

    public String getEmail() {
        return email;
    }


    public String getAccessToken() {
        return accessToken;
    }

    public String getTokenType() {
        return tokenType;
    }
}