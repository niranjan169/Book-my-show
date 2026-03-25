package service;

import model.ShowSeat;
import java.util.List;

public interface PricingService {
    double calculatePrice(List<ShowSeat> seats);
}
