package kentv.shopSimulatorBE.Controller;

import kentv.shopSimulatorBE.Model.Customer;
import kentv.shopSimulatorBE.Model.Purchase;
import kentv.shopSimulatorBE.Service.PurchaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class PurchaseController {

    @Autowired
    private PurchaseService purchaseService;

    @PostMapping("/purchase/add")
    public ResponseEntity<Purchase> purchase(@RequestBody Purchase purchase, Authentication authentication) {
        if (purchase.getPrice() <= 0) {
            return ResponseEntity.badRequest().build();
        }
        purchase.setUsername(authentication.getName());
        Purchase saved = purchaseService.addPurchase(purchase);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PostMapping("/purchase/history")
    public List<Purchase> history(@RequestBody(required = false) Customer customer, Authentication authentication) {
        return purchaseService.purchaseHistory(authentication.getName());
    }

}
