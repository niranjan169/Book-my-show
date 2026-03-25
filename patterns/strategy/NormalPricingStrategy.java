package patterns.strategy;

import model.ShowSeat;
import service.PricingService;
import java.util.List;

public class NormalPricingStrategy implements PricingService {
    @Override
    public double calculatePrice(List<ShowSeat> seats) {
        return seats.stream().mapToDouble(ShowSeat::getPrice).sum();
    }
}
