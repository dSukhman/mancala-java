package mancala;

import java.io.FileInputStream; 
import java.io.FileOutputStream; 
import java.io.IOException;
import java.io.ObjectInputStream; 
import java.io.ObjectOutputStream;
import java.io.Serializable;


public class Saver {
    public static void saveObject(final Serializable toSave, final String filename) throws IOException {
        try (ObjectOutputStream objectOut = new ObjectOutputStream(new FileOutputStream("assets/" + filename))) {
            objectOut.writeObject(toSave);
            System.out.println("Serialized: "+ filename);
        } catch (IOException e){
            e.printStackTrace();
        }
    }

    public static Serializable loadObject(final String filename) throws IOException, ClassNotFoundException {
        Serializable loadedObject;
        try (ObjectInputStream objectIn = new ObjectInputStream(new FileInputStream("assets/" + filename))) {
            loadedObject = (Serializable) objectIn.readObject();
            System.out.println("Object loaded from: "+ filename);
            return loadedObject;
        } catch (IOException | ClassNotFoundException e){
            e.printStackTrace();
        }
        return null;
    }
}