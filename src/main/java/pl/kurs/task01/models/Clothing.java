package pl.kurs.task01.models;

import java.io.Serializable;
import java.util.Objects;

public abstract class Clothing implements Comparable<Clothing>, Serializable {

    ///tutaj jest SIZE jako bazowy sposób porównywania
    private static SortingCriterion SORTING_CRITERION = SortingCriterion.SIZE;


    private final String name;
    private final Size size;
    private final double price;


    public static void setSortingCriterion(SortingCriterion sc){
        SORTING_CRITERION = sc;
    }

    @Override
    public int compareTo(Clothing o) {
        return switch (SORTING_CRITERION){
            case NAME -> this.name.compareTo(o.name);
            case VALUE -> Double.compare(this.price, o.price);
            case SIZE -> size.compareTo(o.size);
        };
    }


    public Clothing(String name, Size size, double price) {
        this.name = name;
        this.size = size;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public Size getSize() {
        return size;
    }

    public double getPrice() {
        return price;
    }






    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Clothing clothing = (Clothing) o;
        return Double.compare(price, clothing.price) == 0 && Objects.equals(name, clothing.name) && size == clothing.size;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, size, price);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" +
                "name='" + name + '\'' +
                ", size=" + size +
                ", price=" + price +
                '}';
    }
}
