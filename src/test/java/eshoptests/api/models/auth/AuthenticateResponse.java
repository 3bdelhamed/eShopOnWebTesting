package eshoptests.api.models.auth;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class AuthenticateResponse {

    @JsonProperty("result")
    private boolean result;

    @JsonProperty("isLockedOut")
    private boolean isLockedOut;

    @JsonProperty("isNotAllowed")
    private boolean isNotAllowed;

    @JsonProperty("requiresTwoFactor")
    private boolean requiresTwoFactor;

    @JsonProperty("username")
    private String username;

    @JsonProperty("token")
    private String token;

    @JsonProperty("correlationId")
    private String correlationId;

    public boolean isResult() { return result; }
    public void setResult(boolean result) { this.result = result; }

    public boolean isLockedOut() { return isLockedOut; }
    public void setLockedOut(boolean lockedOut) { isLockedOut = lockedOut; }

    public boolean isNotAllowed() { return isNotAllowed; }
    public void setNotAllowed(boolean notAllowed) { isNotAllowed = notAllowed; }

    public boolean isRequiresTwoFactor() { return requiresTwoFactor; }
    public void setRequiresTwoFactor(boolean requiresTwoFactor) { this.requiresTwoFactor = requiresTwoFactor; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public String getCorrelationId() { return correlationId; }
    public void setCorrelationId(String correlationId) { this.correlationId = correlationId; }
}