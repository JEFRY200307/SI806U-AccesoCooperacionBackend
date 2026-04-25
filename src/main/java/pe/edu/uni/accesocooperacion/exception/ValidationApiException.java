package pe.edu.uni.accesocooperacion.exception;

import java.util.List;
import pe.edu.uni.accesocooperacion.payload.ApiErrorDetail;

public class ValidationApiException extends RuntimeException {

    private final List<ApiErrorDetail> details;

    public ValidationApiException(String message, List<ApiErrorDetail> details) {
        super(message);
        this.details = List.copyOf(details);
    }

    public List<ApiErrorDetail> getDetails() {
        return details;
    }
}