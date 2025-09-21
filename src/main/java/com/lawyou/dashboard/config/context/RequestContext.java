package com.lawyou.dashboard.config.context;

import lombok.*;

@Builder
@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class RequestContext {

    private static final ThreadLocal<RequestContext> CONTEXT = ThreadLocal.withInitial(RequestContext::new);

    private String geoLocation;
    private String email;

    public static RequestContext getCurrentContext() {
        return CONTEXT.get();
    }

    public static void clear(){
        CONTEXT.remove();
    }

    public static String getGeoLocation() {
        return getCurrentContext().getGeoLocation();
    }

    public static String getEmail() {
        return getCurrentContext().getEmail();
    }

    public static void setGeoLocation(String geoLocation) {
        getCurrentContext().setGeoLocation(geoLocation);
    }

    public static void setEmail(String email) {
        getCurrentContext().setEmail(email);
    }

}
