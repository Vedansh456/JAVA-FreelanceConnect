package OOPsproject;
import java.io.*;

public class Datamanager {
    // UNIT III: Saves any object (ArrayList) to a file
    public static void save(String file, Object data) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(data);
        } catch (Exception e) { System.out.println("Save Error"); }
    }

    // UNIT III: Loads object from file
    public static Object load(String file) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return ois.readObject();
        } catch (Exception e) { return null; }
    }
}