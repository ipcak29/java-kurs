import java.awt.*;
import java.util.List;
import java.util.Optional;

public class Smartphone extends CellPhone {
    private final List<Person> contacts;

    public Smartphone(String communicationInterface, Color color, List<Person> contacts) {
        super(communicationInterface, color);
        this.contacts = contacts;
    }

    @Override
    public void displayCallHistory() {
        getCallHistory().forEach(number -> {
            Optional<Person> matchingContact = contacts.stream()
                    .filter(person -> person.getPhoneNumber().equals(number))
                    .findFirst();

            if (matchingContact.isPresent()) {
                Person contact = matchingContact.get();
                System.out.println(contact.getFirstName() + " "
                        + contact.getLastName() + " "
                        + contact.getPhoneNumber());
            } else {
                System.out.println("Dzwonie z smartfona: ");
                System.out.println("Nie ma takiego kontaktu: " + number);
            }
        });
    }
}