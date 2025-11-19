package pl.kurs.task01.services;

import pl.kurs.task01.models.Wardrobe;

import java.io.*;

public class IO {

    public static void saveToFile(Wardrobe wardrobe, String wardrobeFileName){

        try(
        FileOutputStream fos = new FileOutputStream(wardrobeFileName);
        ObjectOutputStream oos = new ObjectOutputStream(fos);
        ) {
            oos.writeObject(wardrobe);
        } catch (IOException e){
            e.printStackTrace();
        }
    }

    public static Wardrobe loadFromFile(String wardrobeFileNameToLoad){
        try(
        FileInputStream fis =  new FileInputStream(wardrobeFileNameToLoad);
        ObjectInputStream ois = new ObjectInputStream(fis);
                ) {
            Wardrobe wardrobe =(Wardrobe) ois.readObject();
            return wardrobe;
        } catch (IOException | ClassNotFoundException e){
            e.printStackTrace();
            return null;
        }

    }
}
