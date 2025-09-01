package hmyproject.example.registration.email;

public interface EmailSender { // why interface? bcz we can switch implementation
    void send(String to, String email);
}
