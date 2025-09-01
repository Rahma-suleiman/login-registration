package hmyproject.example.registration.security.config;

// import org.springframework.context.annotation.Configuration;
// import org.springframework.context.annotation.Bean;
// import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
// import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
// import org.springframework.security.config.annotation.web.builders.HttpSecurity;
// import org.springframework.security.core.userdetails.UserDetailsService;
// import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
// import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.security.web.SecurityFilterChain;

// import com.registration.auth_user.service.AppUserService;

// import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
// import org.springframework.security.config.annotation.web.configuration.WebSecurityConfiguration;

// import static org.springframework.security.config.Customizer.withDefaults;

// import lombok.AllArgsConstructor;

// @Configuration
// @AllArgsConstructor  //automaticall inject constructor for the 2(appUserService n bCrptPasswordEncorder)
// @EnableWebSecurity
// public class WebSecurityConfig extends WebSecurityConfigurerAdapter {

//     // inside AppUserService we implemented UserDetailsService,meaning we can use AppUserService in
//     // the WebSecurityConfig class inside our provider wea we passed setUserDetailsService
//     private final AppUserService appUserService; 

//     // we'll use BCryptPasswordEncoder in WebSecurityConfig class inside provide ie setPasswordEncoder(BCryptPasswordEncoder)
//     private final BCryptPasswordEncoder bCryptPasswordEncoder;

//     @Override
//     protected void configure(HttpSecurity http) throws Exception {
//         http
//         // if u r going to use form authentication ,u shld enable the csrf
//             .csrf().disable()   // this is so u can send POST request coutbeing rejected, we r disabling it jst temporaril,but if u r going form authentication as we r going to use u shld enable it
//             .authorizeRequests()
//                 .antMatchers("/api/v*/registration/**") //the pattern, i need 2 permit everthing under registration, an request that goes throu this end point we want to allow it
//                 .permitAll();
//             .anyRequest()
//             .authenticated().and()
//             .formLogin();
//     }

//     @Override
//     protected void configure(AuthenticationManagerBuilder auth) throws Exception {
//         // authenticationProvider(daoAuthenticationProvider) comes from the method below
//         auth.authenticationProvider(daoAuthenticationProvider());
//     }

//     @Bean
//     public DaoAuthenticationProvider daoAuthenticationProvider(){
//         DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
//         provider.setPasswordEncoder(bCryptPasswordEncoder);
//         provider.setUserDetailsService(appUserService);
//         return provider;
//     }

// import org.springframework.context.annotation.Bean;
// import org.springframework.context.annotation.Configuration;
// import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
// import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
// import org.springframework.security.config.annotation.web.builders.HttpSecurity;
// // import org.springframework.security.core.userdetails.UserDetailsService;
// import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
// // import org.springframework.security.crypto.password.PasswordEncoder;
// import org.springframework.security.web.SecurityFilterChain;

// import hmyproject.example.registration.appUser.AppUserService;

// import static org.springframework.security.config.Customizer.withDefaults;

// import lombok.AllArgsConstructor;

// @Configuration
// @AllArgsConstructor
// public class WebSecurityConfig {

//     // inside AppUserService we implemented UserDetailsService,meaning we can use
//     // AppUserService in
//     // the WebSecurityConfig class inside our provider wea we passed
//     // setUserDetailsService
//     private final AppUserService appUserService;

//     // we'll use BCryptPasswordEncoder in WebSecurityConfig class inside provide ie
//     // setPasswordEncoder(BCryptPasswordEncoder)
//     private final BCryptPasswordEncoder bCryptPasswordEncoder;

//     // @Bean
//     // @Override
//     public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
//         http
//                 // When to Disable: For pure stateless APIs, especially when using token-based
//                 // authentication (e.g., JWT).
//                 // .csrf(csrf -> csrf.disable()) // Updated to use a lambda, this avoids
//                 // deprecation issues in some versions
//                 // When to Enable=> 1.If you are using sessions, cookies, and form-based
//                 // login.2.For web applications where user interaction happens through forms.
//                 // .csrf(csrf -> csrf) // Enable CSRF protection (the default behavior)

//                 .csrf(withDefaults()) // CSRF enabled with default configuration
//                 .authorizeHttpRequests(authorize -> authorize
//                         .requestMatchers("/api/v*/registration/**").permitAll()
//                         .anyRequest().authenticated())
//                 .formLogin(form -> form.permitAll()); // Use form login

//         return http.build();
//     }

//     // @Bean
//     // @Override
//     public AuthenticationManagerBuilder configureAuthenticationManager(AuthenticationManagerBuilder auth)
//             throws Exception {
//         auth.authenticationProvider(daoAuthenticationProvider());
//         return auth;
//     }

//     @Bean
//     public DaoAuthenticationProvider daoAuthenticationProvider() {
//         DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
//         provider.setPasswordEncoder(bCryptPasswordEncoder); // comes from the class PasswordEncorder(so inject/pass it
//                                                             // in here)
//         provider.setUserDetailsService(appUserService); // since we implemented UserDetailsService in our AppUserService
//                                                         // class, so we can use the class inour provider
//         return provider;
//     }

// }



import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import hmyproject.example.registration.appUser.AppUserService;
import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class WebSecurityConfig {

    private final AppUserService appUserService;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    /**
     * Security filter chain - replaces configure(HttpSecurity)
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // CSRF enabled (default). Disable if using REST APIs only
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/v*/registration/**").permitAll()
                .anyRequest().authenticated()
            )
            .formLogin(form -> form.permitAll());

        return http.build();
    }

    /**
     * Authentication provider - replaces configure(AuthenticationManagerBuilder)
     */
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setPasswordEncoder(bCryptPasswordEncoder);
        provider.setUserDetailsService(appUserService);
        return provider;
    }

    /**
     * Authentication manager bean (needed for login, etc.)
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
