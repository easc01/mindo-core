package com.mindolabs.mindo.core.common.security.handler;

import com.mindolabs.mindo.core.common.constant.Messages;
import com.mindolabs.mindo.core.common.dto.JsonResponse;
import com.mindolabs.mindo.core.common.filter.RequestIdFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.time.Instant;

@Component
public class JwtAuthEntryPoint implements AuthenticationEntryPoint {
    private final ObjectMapper objectMapper;

    public JwtAuthEntryPoint(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @Override
    public void commence(
            HttpServletRequest request,
            HttpServletResponse response,
            AuthenticationException authException
    ) throws IOException {
        JsonResponse<Void> body = JsonResponse.<Void>builder()
                .requestId((String) request.getAttribute(RequestIdFilter.REQUEST_ID_KEY))
                .message(Messages.AUTHENTICATION_REQUIRED)
                .timestamp(Instant.now())
                .build();

        response.setContentType("application/json");
        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.getWriter().write(objectMapper.writeValueAsString(body));
    }
}

