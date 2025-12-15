package pe.gad.ecommerce.userservice.infrastructure.adapters.input.model.response;

import lombok.Builder;

@Builder
public record DataResponse<T>(
        int status,
        String message,
        T data,
        String timestamp
) {
}
