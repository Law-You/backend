package com.lawyou.dashboard.config.context;

import lombok.*;

@Builder
@Getter
@Setter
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
        RequestContext context = getCurrentContext();
        return context.geoLocation;
    }

    public static String getEmail() {
        RequestContext context = getCurrentContext();
        return context.email;
    }

    public static void setGeoLocation(String geoLocation) {
        RequestContext context = getCurrentContext();
        context.geoLocation = geoLocation;
    }

    public static void setEmail(String email) {
        RequestContext context = getCurrentContext();
        context.email = email;
    }

}
