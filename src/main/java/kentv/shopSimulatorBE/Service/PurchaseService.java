package kentv.shopSimulatorBE.Service;

import kentv.shopSimulatorBE.Model.Purchase;
import kentv.shopSimulatorBE.Repository.PurchaseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PurchaseService {

    @Autowired
    private PurchaseRepository purchaseRepository;

    public Purchase addPurchase(Purchase purchase) {
        return purchaseRepository.save(purchase);
    }

    public List<Purchase> purchaseHistory(String username) {
        return purchaseRepository.findByUsername(username);
    }

}
