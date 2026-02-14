package com.lawyou.dashboard.constants;

import java.util.List;

public class SecurityConstants {
    public static final List<String> EXCLUDED_URLS = List.of(
            "/api/v1/auth/**",
            "/api/v1/threads/**",
            "/api/lawyers/**",
            "/api/bookings/**",
            "/api/consultations/**",
            "/api/payments/**",
            "/health/**",
            "/actuator/**",
            "/v3/api-docs/**",
            "/swagger-ui/**",
            "/swagger-ui.html");

    public static final String AUTHORIZATION = "Authorization";
    public static final String BEARER = "Bearer";
    public static final String EMAIL = "email";
    public static final String GOOGLE_SIGN_IN = "google";
    public static final String USER_CRED_SIGN_IN = "user-password";
    public static final String EMAIL_ATTRIBUTE = "email";

}
