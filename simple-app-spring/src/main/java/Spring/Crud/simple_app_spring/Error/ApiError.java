package Spring.Crud.simple_app_spring.Error;

import java.time.LocalDateTime;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;


@Data @Setter @Getter
public class ApiError {
    private String message;
    private int code;
    private LocalDateTime timestamp;

}