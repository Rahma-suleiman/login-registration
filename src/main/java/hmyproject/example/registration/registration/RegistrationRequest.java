package hmyproject.example.registration.registration;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Getter
@AllArgsConstructor
@EqualsAndHashCode
@ToString
public class RegistrationRequest {
    // when a client send a request(wen he/she registers in our app using the registration form) we want to capture these few things below
    private final String firstName;
    private final String lastName;
    private final String email;
    private final String password;
    
}
