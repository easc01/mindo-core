package com.mindolabs.mindo.core.common.handler;

import com.mindolabs.mindo.core.common.dto.JsonResponse;
import com.mindolabs.mindo.core.common.filter.RequestIdFilter;
import jakarta.servlet.http.HttpServletRequest;
import org.jspecify.annotations.Nullable;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import java.time.Instant;

@ControllerAdvice
public class GlobalResponseBody implements ResponseBodyAdvice<Object> {

    private final HttpServletRequest request;

    public GlobalResponseBody(HttpServletRequest request) {
        this.request = request;
    }

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        return true;
    }

    @Override
    public @Nullable Object beforeBodyWrite(
            @Nullable Object body,
            MethodParameter returnType,
            MediaType selectedContentType,
            Class<? extends HttpMessageConverter<?>> selectedConverterType,
            ServerHttpRequest request,
            ServerHttpResponse response
    ) {
        if (body instanceof JsonResponse<?>) {
            return body;
        }

        return JsonResponse.builder()
                .requestId((String) this.request.getAttribute(RequestIdFilter.REQUEST_ID_KEY))
                .data(body)
                .timestamp(Instant.now())
                .build();
    }
}
