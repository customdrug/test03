package pl.kurs.task01.app;


import pl.kurs.task01.models.Clothing;
import pl.kurs.task01.models.Size;
import pl.kurs.task01.models.SortingCriterion;
import pl.kurs.task01.models.Wardrobe;
import pl.kurs.task01.models.clothes.Shirt;
import pl.kurs.task01.models.clothes.Socks;
import pl.kurs.task01.models.clothes.Underwear;

import java.util.Collections;

public class TaskRunner {

    public static void main(String[] args) {

        Wardrobe wardrobe = new Wardrobe();

        Clothing koszula = new Shirt("koszula", Size.XL, 500);
        Clothing koszula2 = new Shirt("koszula", Size.XL, 500);
        Clothing koszula3 = new Shirt("koszula", Size.XL, 500);
        Clothing exGfUnderwear = new Underwear("Gacie byłej", Size.XXXXXXXXXXXL, 2);
        Clothing socks = new Socks("Skarpety adidas", Size.XL, 50);

        wardrobe.addClothing(socks);
        wardrobe.addClothing(koszula,koszula2,koszula3, exGfUnderwear);

        for (Clothing c : wardrobe){
            System.out.println(c);
        }

        Clothing biggest = Collections.max(wardrobe.getClothes());
        System.out.println("biggest " + biggest);
        Clothing.setSortingCriterion(SortingCriterion.VALUE);
        Clothing mostExpensive = Collections.max(wardrobe.getClothes());
        System.out.println("mostExpensive " + mostExpensive);





        




    }
}
