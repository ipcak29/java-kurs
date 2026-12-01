import java.io.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            File obj = new File("E:/Projekty IntelliJ/java-kurs/iofilenote/src/main/resources/note.txt");

            if (obj.createNewFile()) {
                System.out.println("Utworzono plik");
            } else {
                System.out.println("Plik juz istnieje");
            }

            FileWriter writer = new FileWriter(obj, true);
            writer.write("Lorem ipsum dolor sit amet, consectetur adipiscing elit, " +
                    "sed do eiusmod tempor incididunt ut labore et dolore magna aliqua.");

            writer.write("Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut " +
                    "aliquip ex ea commodo consequat.");
            writer.close();

            Scanner reader = new Scanner(obj);

            while(reader.hasNextLine()) {
                String data = reader.nextLine();
                System.out.println(data);
            }
            reader.close();
            if(obj.delete()){
                System.out.println("Usunieto plik");
            }else{
                System.out.println("Nie usunieto pliku");
            }
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}