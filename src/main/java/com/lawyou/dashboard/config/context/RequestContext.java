package com.lawyou.dashboard.config.context;

import lombok.*;

@Builder
@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class RequestContext {

    private static final ThreadLocal<RequestContext> CONTEXT = ThreadLocal.withInitial(RequestContext::new);

    private String email;

    public static RequestContext getCurrentContext() {
        return CONTEXT.get();
    }

}
