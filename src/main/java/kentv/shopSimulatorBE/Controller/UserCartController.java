package kentv.shopSimulatorBE.Controller;

import kentv.shopSimulatorBE.Model.UserCart;
import kentv.shopSimulatorBE.Service.UserCartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserCartController {

    @Autowired
    private UserCartService userCartService;

    @PostMapping("/addCart")
    public ResponseEntity<Void> addCart(@RequestBody UserCart userCart, Authentication authentication) {
        if (userCart.getItem() == null || userCart.getItem().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        userCart.setUsername(authentication.getName());
        userCartService.addCart(userCart);
        return ResponseEntity.ok().build();
    }

}
