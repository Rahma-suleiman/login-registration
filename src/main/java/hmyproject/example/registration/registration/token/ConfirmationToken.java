package hmyproject.example.registration.registration.token;

import java.time.LocalDateTime;

import hmyproject.example.registration.appUser.AppUser;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor
@Entity
public class ConfirmationToken {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String token; //the actual token
    
    @Column(nullable = false)
    private LocalDateTime createdAt; //know wen the token was created n whether its been more than 15minutes or not
    
    @Column(nullable = false)
    private LocalDateTime expiresAt;
    
    private LocalDateTime confirmedAt; // know wen user confirmed email/token
     
    @ManyToOne
    @JoinColumn( nullable = false, name = "app_user_id")
    private AppUser appUser;


    public ConfirmationToken(String token, 
                            LocalDateTime createdAt, 
                            LocalDateTime expiresAt,
                            // LocalDateTime confirmedAt,
                            AppUser appUser) {
        this.token = token;
        this.createdAt = createdAt;
        this.expiresAt = expiresAt;
        // this.confirmedAt = confirmedAt;
        this.appUser = appUser;
    }
    
}
