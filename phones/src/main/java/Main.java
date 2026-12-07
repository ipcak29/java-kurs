import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws InvalidPhoneNumberException, CallHistoryException {
        List<Phone> phones = new ArrayList<>();

        List<Person> contacts = new ArrayList<>();
        contacts.add(new Person("Jan", "Kowalski", "123-456-789"));

        phones.add(new Phone("jeden", Color.BLACK));
        phones.add(new CellPhone("dwa", Color.WHITE));
        phones.add(new Smartphone("trzy", Color.GRAY, contacts));

        List<String> numbersToCall = new ArrayList<>();
        numbersToCall.add("111-222-333");
        numbersToCall.add("123-456-789");
        numbersToCall.add("534-111-333");
        numbersToCall.add("123-456-789");
        numbersToCall.add("543-126-739");
        numbersToCall.add("123-456-789");
        numbersToCall.add("765-123-657");
        numbersToCall.add("123-456-789");
        numbersToCall.add("234-675-876");
        numbersToCall.add("123-456-789");

        for (Phone phone : phones){
            for (String number : numbersToCall){
                phone.call(number);
            }
        }

        phones.forEach(Phone::displayCallHistory);

        try{
            phones.get(0).call("123456");
        }catch (InvalidPhoneNumberException e){
            System.out.println(e.getMessage());
        }

        try{
            phones.get(1).call("111-222-333");
        }catch (CallHistoryException e){
            System.out.println(e.getMessage());
        }
    }
}
