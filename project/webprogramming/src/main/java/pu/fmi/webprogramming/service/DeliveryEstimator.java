package pu.fmi.webprogramming.service;

import org.springframework.stereotype.Component;
import pu.fmi.webprogramming.model.Delivery;
import java.time.LocalDateTime;

@Component
public class DeliveryEstimator {

  public LocalDateTime estimateArrivalTime(Delivery delivery) {
    // Извличане на градовете
    String customerCity = delivery.getCustomer().getCity();
    String warehouseCity = delivery.getWarehouse().getCity();

    // 1. Базово изчисляване според локацията: 1 ден при еднакъв град, 3 дни при различен
    int daysToAdd = customerCity.equals(warehouseCity) ? 1 : 3;

    // 2. Проверка за наличност на куриер: +2 дни закъснение, ако няма такъв
    if (delivery.getCourier() == null) {
      daysToAdd += 2;
    }

    // Връщаме датата на създаване + изчислените дни
    return delivery.getCreatedAt().plusDays(daysToAdd);
  }
}