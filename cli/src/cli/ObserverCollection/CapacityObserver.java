package cli.ObserverCollection;

import domainLogic.Kuchenoperation;

import EventSystem.Observer;

public class CapacityObserver implements Observer {
    private final Kuchenoperation kuchenoperation;
    private boolean notified = false;
    private final int capacity;

    public CapacityObserver (Kuchenoperation kuchenoperation) {
        this.kuchenoperation = kuchenoperation;
        this.capacity = kuchenoperation.getCapacity();
    }


    public void update() {

        int usedCapacity = kuchenoperation.auflisten2().length;

        if (!notified && ((double) usedCapacity / capacity) >= 0.9) {
            System.out.println("More than 90% capacity has been used");
            notified = true;
        }


    }

}
