package Slip16;

import java.util.ArrayList;
import java.util.List;

public class DecimalNumber implements Subject {
    private List<Observer> observers = new ArrayList<>();
    private int number;

    public void setNumber(int number) {
        this.number = number;
        notifyObservers();
    }

    public int getNumber() {
        return number;
    }

    @Override
    public void attach(Observer o) {
        observers.add(o);
    }

    @Override
    public void detach(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        for (Observer o : observers) {
            o.update(number);
        }
    }
}
