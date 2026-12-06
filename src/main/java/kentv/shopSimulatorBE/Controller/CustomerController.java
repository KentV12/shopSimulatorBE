package kentv.shopSimulatorBE.Controller;

import kentv.shopSimulatorBE.Model.AuthRequest;
import kentv.shopSimulatorBE.Model.Customer;
import kentv.shopSimulatorBE.Service.CustomerService;
import kentv.shopSimulatorBE.Service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody Customer customer) {
        if (customer.getUsername() == null || customer.getUsername().isBlank()
                || customer.getPassword() == null || customer.getPassword().isBlank()) {
            return ResponseEntity.badRequest().body("Username and password are required.");
        }

        String trimmedUsername = customer.getUsername().trim();
        if (customerService.existsByUsername(trimmedUsername)) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Username is already taken.");
        }

        customer.setUsername(trimmedUsername);
        customer.setRoles("ROLE_USER");
        customerService.addCustomer(customer);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    // Receives username and password and returns a signed JWT token
    @PostMapping("/authenticate")
    public ResponseEntity<String> authenticate(@RequestBody AuthRequest authRequest) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
            );

            if (authentication.isAuthenticated()) {
                return ResponseEntity.ok(jwtService.generateToken(authRequest.getUsername()));
            }
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password.");
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password.");
    }

    @PostMapping("/account")
    public ResponseEntity<Void> accountInfo() {
        return ResponseEntity.ok().build();
    }
}
