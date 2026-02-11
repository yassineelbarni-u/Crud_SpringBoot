package Spring.Crud.simple_app_spring;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import Spring.Crud.simple_app_spring.Error.ApiError;

@ControllerAdvice
public class CustomExceptionHandler {

    @ExceptionHandler(PersonNotFoundException.class)

    public ResponseEntity<ApiError> HandlePersonNotFoundException(PersonNotFoundException ex) {
        ApiError apiError = new ApiError();
        apiError.setMessage(ex.getMessage());
        apiError.setCode(HttpStatus.NOT_FOUND.value());
        apiError.setTimestamp(java.time.LocalDateTime.now());


        return new ResponseEntity<>(apiError, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(RuntimeException.class)

    public ResponseEntity<ApiError> HandleRuntimeException(RuntimeException ex) {
        ApiError apiError = new ApiError();
        apiError.setMessage(ex.getMessage());
        apiError.setCode(HttpStatus.INTERNAL_SERVER_ERROR.value());
        apiError.setTimestamp(java.time.LocalDateTime.now());

        return new ResponseEntity<>(apiError, HttpStatus.INTERNAL_SERVER_ERROR);
    }
     
}
