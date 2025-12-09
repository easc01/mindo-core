package com.mindolabs.mindo.core.common.handler;

import com.mindolabs.mindo.core.common.dto.JsonResponse;
import com.mindolabs.mindo.core.common.exception.ConflictException;
import com.mindolabs.mindo.core.common.exception.NotFoundException;
import com.mindolabs.mindo.core.common.filter.RequestIdFilter;
import com.mindolabs.mindo.core.common.exception.ForbiddenException;
import com.mindolabs.mindo.core.common.exception.UnauthorizedException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import org.springframework.http.converter.HttpMessageNotReadableException;

import java.time.Instant;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalException {

    private final HttpServletRequest request;

    public GlobalException(HttpServletRequest request) {
        this.request = request;
    }

    @ExceptionHandler(ConflictException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public JsonResponse<Void> handleConflict(ConflictException ex) {
        return JsonResponse.<Void>builder()
                .requestId((String) this.request.getAttribute(RequestIdFilter.REQUEST_ID_KEY))
                .message(ex.getMessage())
                .timestamp(Instant.now())
                .build();
    }

    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public JsonResponse<Void> handleNotFound(NotFoundException ex) {
        return JsonResponse.<Void>builder()
                .requestId((String) this.request.getAttribute(RequestIdFilter.REQUEST_ID_KEY))
                .message(ex.getMessage())
                .timestamp(Instant.now())
                .build();
    }

    @ExceptionHandler(ForbiddenException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public JsonResponse<Void> handleForbidden(ForbiddenException ex) {
        return JsonResponse.<Void>builder()
                .requestId((String) this.request.getAttribute(RequestIdFilter.REQUEST_ID_KEY))
                .message(ex.getMessage())
                .timestamp(Instant.now())
                .build();
    }


    @ExceptionHandler(UnauthorizedException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public JsonResponse<Void> handleUnauthorized(UnauthorizedException ex) {
        return JsonResponse.<Void>builder()
                .requestId((String) this.request.getAttribute(RequestIdFilter.REQUEST_ID_KEY))
                .message(ex.getMessage())
                .timestamp(Instant.now())
                .build();
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public JsonResponse<Void> handleUnreadableBody(HttpMessageNotReadableException ex) {
        return JsonResponse.<Void>builder()
                .requestId((String) this.request.getAttribute(RequestIdFilter.REQUEST_ID_KEY))
                .message("Invalid request body")
                .timestamp(Instant.now())
                .build();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public JsonResponse<Void> handleValidationErrors(MethodArgumentNotValidException ex) {
        String errors = ex.getBindingResult().getFieldErrors().stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .collect(Collectors.joining(", ")); // join all errors with comma

        return JsonResponse.<Void>builder()
                .requestId((String) this.request.getAttribute(RequestIdFilter.REQUEST_ID_KEY))
                .message(errors)
                .timestamp(Instant.now())
                .build();
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public JsonResponse<Void> handleAll(Exception ex) {
        return JsonResponse.<Void>builder()
                .requestId((String) this.request.getAttribute(RequestIdFilter.REQUEST_ID_KEY))
                .message(ex.getMessage())
                .timestamp(Instant.now())
                .build();
    }
}
