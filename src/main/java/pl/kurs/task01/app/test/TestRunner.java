package pl.kurs.task01.app.test;

import pl.kurs.task01.models.Clothing;
import pl.kurs.task01.models.Size;
import pl.kurs.task01.models.Wardrobe;
import pl.kurs.task01.models.clothes.Pants;
import pl.kurs.task01.models.clothes.Shirt;
import pl.kurs.task01.models.clothes.Socks;
import pl.kurs.task01.models.clothes.Underwear;
import pl.kurs.task01.services.IO;

import java.util.List;

public class TestRunner {
    public static void main(String[] args) {


        System.out.println();
        System.out.println("Sprawdzanie czy metoda getClothes() działa poprawnie na szafie bez ubrań");
        Wardrobe wardrobe = new Wardrobe();
        List<Clothing> clothes = wardrobe.getClothes();
        System.out.println(clothes);
        System.out.println();
        System.out.println("sprawdzenie czy poprawnie działa metoda addClothing()");


        Pants jeans = new Pants("Jeansy Calvin Klein", Size.XL, 300.99);
        Underwear exsUnderwear = new Underwear("Gacie byłej", Size.XXXXXXXXXXXL, 30);
        Pants pants = new Pants("Spodnie", Size.XL, 350);
        Pants pants2 = new Pants("Spodnie", Size.XXXXXXXXXXXL, 200);
        Pants pants3 = new Pants("Spodnie", Size.XXXL, 400);
        Shirt shirt = new Shirt("Koszula", Size.S, 5600);
        Shirt shirt2 = new Shirt("Koszula", Size.M, 56300);
        Shirt shirt3 = new Shirt("Koszula", Size.XL, 55600);
        Socks socks = new Socks("Skarpety", Size.XL, 55400);
        Socks socks2 = new Socks("Skarpety", Size.S, 554300);
        Socks socks3 = new Socks("Skarpety", Size.M, 554300);

        System.out.println("Najpierw kilka elementów do nowej szafy");
        System.out.println();
        System.out.println("pierwsze dodanie czterech elementów (Storage4)");
        Wardrobe wardrobe2 = new Wardrobe();
        wardrobe2.addClothing(pants, pants2, pants3,shirt);


        for (Clothing c : wardrobe2){
            System.out.println(c);
        }
        System.out.println();
        System.out.println("metoda getClothes()");
        List<Clothing> clothes2 = wardrobe2.getClothes();
        System.out.println(clothes2);
        System.out.println();
        System.out.println("powtórne dodania już na node'ach");
        wardrobe2.addClothing(shirt2);
        wardrobe2.addClothing(shirt3);
        wardrobe2.addClothing(socks);
        wardrobe2.addClothing(socks2);
        wardrobe2.addClothing(socks3);

        for (Clothing c : wardrobe2){
            System.out.println(c);
        }

        System.out.println();
        System.out.println("metoda getClothes() na szafie z dodanymi itemami na node'ach");

        List<Clothing> clothes3 = wardrobe2.getClothes();
        System.out.println(clothes3);
        System.out.println();
        System.out.println("dodawanie od razu ponad 5 elementów");

        Wardrobe wardrobe3 = new Wardrobe();

        wardrobe3.addClothing(jeans, pants, pants3, pants2, exsUnderwear, shirt2,shirt3);
        for (Clothing c : wardrobe2){
            System.out.println(c);
        }

        System.out.println();
        System.out.println("zapis i odczyt");

        IO.saveToFile(wardrobe3, "wardrobe3.wardrobe");
        Wardrobe wardrobeFromFile = IO.loadFromFile("wardrobe3.wardrobe");

        System.out.println();
        System.out.println("sprawdzenie czy po zaladowaniu pliku wszystko działa");

        if (wardrobeFromFile != null) {
            for (Clothing c : wardrobeFromFile){
                System.out.println(c);
            }
        }


    }
}
