package ru.yandex.practicum.delivery;

import java.util.ArrayList;
import java.util.List;

public class ParcelBox<T extends Parcel> {
    private List<T> parcels;
    private int maxWeight;
    private int currentWeight;

    public ParcelBox(int maxWeight) {
        this.maxWeight = maxWeight;
        this.parcels = new ArrayList<>();
        this.currentWeight = 0;
    }

    public boolean addParcel(T parcel) {
        if (currentWeight + parcel.weight > maxWeight) {
            System.out.println("Предупреждение: не удалось добавить посылку '" +
                    parcel.description + "' — превышен максимальный вес коробки");
            return false;
        }
        parcels.add(parcel);
        currentWeight += parcel.weight;
        return true;
    }

    public List<T> getAllParcels() {
        return new ArrayList<>(parcels);
    }
}
