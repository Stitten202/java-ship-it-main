package ru.yandex.practicum;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
// классы
import ru.yandex.practicum.delivery.FragileParcel;
import ru.yandex.practicum.delivery.PerishableParcel;
import ru.yandex.practicum.delivery.StandardParcel;

public class DeliveryCostTest {
    @Test
    void testStandardParcelCostCalculation() {
        StandardParcel parcel = new StandardParcel("Книга", 5, "ул. Ленина, 10", 15);
        double cost = parcel.calculateDeliveryCost();
        Assertions.assertEquals((double)10.0F, cost, 0.001, "Стоимость стандартной посылки должна быть вес × 2");
    }

    @Test
    void testFragileParcelCostCalculation() {
        FragileParcel parcel = new FragileParcel("Ваза", 3, "пр. Мира, 25", 20);
        double cost = parcel.calculateDeliveryCost();
        Assertions.assertEquals((double)12.0F, cost, 0.001, "Стоимость хрупкой посылки должна быть вес × 4");
    }

    @Test
    void testPerishableParcelCostCalculation() {
        PerishableParcel parcel = new PerishableParcel("Фрукты", 8, "ул. Садовая, 15", 10, 5);
        double cost = parcel.calculateDeliveryCost();
        Assertions.assertEquals((double)24.0F, cost, 0.001, "Стоимость скоропортящейся посылки должна быть вес × 3");
    }
}

