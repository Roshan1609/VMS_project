package com.vms.config;

import com.vms.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@AllArgsConstructor
@EnableWebSecurity
@Configuration
public class SecurityConfig {
    private final JwtFilter jwtFilter;
//    @Bean
//    public UserDetailsService users() {
//        UserDetails user = User.builder()
//                .username("john")
//                .password("{bcrypt}password123")
//                .roles("OFFICER")
//                .build();
//        UserDetails admin = User.builder()
//                .username("admin")
//                .password("{bcrypt}213")
//                .roles("CUSTOMER")
//                .build();
//        return new InMemoryUserDetailsManager(user, admin);
//    }
@Bean
public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http
            .csrf(AbstractHttpConfigurer::disable)
            .authorizeHttpRequests(authorize -> authorize

                    //AUTH API
                    .requestMatchers(HttpMethod.OPTIONS,"/**").permitAll()
                    .requestMatchers(HttpMethod.GET,"/api/auth/login").authenticated()
                    .requestMatchers(HttpMethod.GET,"/api/auth/get-details").permitAll()
                    .requestMatchers(HttpMethod.POST,"/api/officer/add").permitAll() //Officer Sign-up
                    .requestMatchers(HttpMethod.POST,"/api/customer/customer-signup").permitAll() //Customer Sign-up

                    .requestMatchers(HttpMethod.GET,"/api/policy/getbyusername").permitAll() //Find policies belonging to a customer
                    .requestMatchers(HttpMethod.GET,"/api/policy/all").hasAnyAuthority("CUSTOMER","OFFICER") //View all available insurance policies
                    .requestMatchers(HttpMethod.GET,"/api/policy/all/v2").hasAuthority("ADMIN") //Alternative version of VIEW policies
                    .requestMatchers(HttpMethod.GET,"/api/policy/getbyid").permitAll()// View a particular policy

                    //Stat APi
                    .requestMatchers(HttpMethod.GET,"/api/policy/stat-officer").hasAuthority("OFFICER")
                    .requestMatchers(HttpMethod.GET,"/api/customer/stat-customer").hasAuthority("CUSTOMER")
                    //OFFICER API
                    .requestMatchers(HttpMethod.POST,"/api/policy/add").hasAuthority("OFFICER")//Officer creates a new insurance policy
                    .requestMatchers(HttpMethod.DELETE,"/api/policy/delete").hasAuthority("OFFICER") //Remove an insurance policy
                    .requestMatchers(HttpMethod.PUT,"/api/policy/update").hasAuthority("OFFICER") //Modify policy details
                    .requestMatchers(HttpMethod.GET,"/api/policy/gettype").hasAuthority("OFFICER") //Get policy by categories
                    .requestMatchers(HttpMethod.POST,"/api/policy/add/v2/{officerId}").hasAuthority("OFFICER") // Create policy and record which officer created it
                    .requestMatchers(HttpMethod.GET,"/api/policy/get/officername").hasAuthority("OFFICER") //View policies created/managed by an officer
                    .requestMatchers(HttpMethod.POST,"/api/policy/addon/add-id").hasAnyAuthority("CUSTOMER","OFFICER")
                    .requestMatchers(HttpMethod.GET,"/api/policy/addon/get-policyId").hasAuthority("OFFICER")//Display add-ons with that  policy ID
                    .requestMatchers(HttpMethod.GET,"/api/policy/policy-officerId/").hasAuthority("OFFICER")
                    .requestMatchers(HttpMethod.GET,"/api/vehicle/insurance").hasAuthority("OFFICER")
                    //Admin API
                    .requestMatchers(HttpMethod.GET,"/api/officer/admin-stat").permitAll()
                    //Customer API
                    .requestMatchers(HttpMethod.GET,"/api/customer/all-details").hasAuthority("CUSTOMER")  //***
                    .requestMatchers(HttpMethod.GET,"/api/customer/dashboard").hasAuthority("CUSTOMER") //Customer Dashboard
                    .requestMatchers(HttpMethod.POST,"/api/payment/add").hasAuthority("CUSTOMER") //Pay after Quote generated
                    .requestMatchers(HttpMethod.GET,"/api/payment/get-policyId").hasAnyAuthority("OFFICER","CUSTOMER") // To see the payment status

                    //Vehicle API
                    .requestMatchers(HttpMethod.POST,"/api/vehicle/add").hasAuthority("CUSTOMER")
                    .requestMatchers(HttpMethod.GET,"/api/vehicle/all").hasAuthority("CUSTOMER")

                    //Proposal API
                    .requestMatchers(HttpMethod.POST,"/api/proposal/add").hasAuthority("CUSTOMER")
                    .requestMatchers(HttpMethod.GET,"/api/proposal/get-customer").hasAuthority("CUSTOMER")
                    .requestMatchers(HttpMethod.GET,"/api/proposal/get-pending").hasAuthority("OFFICER") //!!!
                    .requestMatchers(HttpMethod.PUT,"/api/proposal/status/approved").hasAuthority("OFFICER")
                    .requestMatchers(HttpMethod.PUT,"/api/proposal/status/rejected").hasAuthority("OFFICER")
                    .requestMatchers(HttpMethod.PUT,"/api/proposal/activate/").hasAuthority("CUSTOMER") // tells that the policy insurance is active
                    .requestMatchers(HttpMethod.GET,"/api/proposal/all/policy").hasAuthority("OFFICER") // gets all the active policies
                    .requestMatchers(HttpMethod.DELETE,"/api/proposal/soft-delete/").hasAuthority("ADMIN")
                    //Claim API
                    .requestMatchers(HttpMethod.POST,"/api/claim/add").hasAuthority("CUSTOMER") //Customer raises an insurance claim
                    .requestMatchers(HttpMethod.GET,"/api/claim/get-claims").hasAuthority("CUSTOMER") //View claims submitted by customer
                    .requestMatchers(HttpMethod.GET,"/api/claim/full/").hasAnyAuthority("CUSTOMER","OFFICER") //View complete claim info
                    .requestMatchers(HttpMethod.GET,"/api/claim/get-pending").hasAuthority("OFFICER")  // !!!!
                    .requestMatchers(HttpMethod.PUT,"/api/claim//update/approved").hasAuthority("OFFICER")

                    //Payment Verify
                    .requestMatchers(HttpMethod.PUT,"/api/payment/verify").hasAuthority("OFFICER") // Approves the Payment
                    .requestMatchers(HttpMethod.GET,"/api/proposal/get-approved").hasAuthority("CUSTOMER")

                    //stat-api
                    .requestMatchers(HttpMethod.GET,"/api/officer/policy/stat").hasAuthority("OFFICER") //OFFICER dashboard Stats...
                    .requestMatchers(HttpMethod.GET,"/api/policy/type-status").hasAuthority("ADMIN")

                    //file
                    .requestMatchers(HttpMethod.POST,"/api/file/claim/upload").hasAuthority("CUSTOMER")
                    .requestMatchers(HttpMethod.POST,"/api/file/officer/upload").hasAuthority("CUSTOMER") //OFFICER file uploads

                    //addon
                    .requestMatchers(HttpMethod.GET,"/api/addon/all").permitAll()
                    .requestMatchers(HttpMethod.POST,"/api/proposal/quote").permitAll()

                    .anyRequest().permitAll()
            );
    http.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
    http.httpBasic(Customizer.withDefaults());

    return http.build();
}
@Bean
    public DaoAuthenticationProvider authenticationProvider(UserService userService)
{
    DaoAuthenticationProvider dto=new DaoAuthenticationProvider(userService);
    dto.setPasswordEncoder(passwordEncoder());
    return dto;
}
    @Bean
    public PasswordEncoder passwordEncoder()
    {

        return new BCryptPasswordEncoder();
    }

}

