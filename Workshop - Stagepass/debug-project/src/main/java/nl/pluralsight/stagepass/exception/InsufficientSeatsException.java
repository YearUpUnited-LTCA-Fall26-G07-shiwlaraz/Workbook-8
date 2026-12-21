package nl.pluralsight.stagepass.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// FEAT-01 - Handle insufficient seats
@ResponseStatus(HttpStatus.CONFLICT)
public class InsufficientSeatsException extends RuntimeException {

    public InsufficientSeatsException(String message) {
        super(message);
    }
}