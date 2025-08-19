package hmyproject.example.registration.appUser;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor // with this annotation there is no need 4 generating constructor 4 e appUserReposiroty
public class AppUserService implements UserDetailsService{

    // create a message variable here to use it to despla mesage wen email not found
    private final static String USER_NOT_FOUND_MSG = "user with email %s not found";
    private final AppUserRepository appUserRepository;

// this method is generated b implementing UserDetailsService methods(change it frm username to email)
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return appUserRepository.findByEmail(email)
                // without using the message string variable above
                // .orElseThrow(()-> new UsernameNotFoundException("user with email"+email+"not found"));
                .orElseThrow(()-> new UsernameNotFoundException(String.format(USER_NOT_FOUND_MSG, email)));
    }
    
}
