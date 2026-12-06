import java.awt.*;

public class Phone {
    private final String communicationInterface;
    private final Color color;

    public Phone(String communicationInterface, Color color) {
        this.communicationInterface = communicationInterface;
        this.color = color;
    }

    public void call(String number) throws InvalidPhoneNumberException {
        if (number == null || number.length() != 11) {
            throw new InvalidPhoneNumberException("Numer musi miec 11 znakow");
        }

        if (number.charAt(3) != '-' || number.charAt(7) != '-') {
            throw new InvalidPhoneNumberException("Brak myslnikow");
        }

        for (int i = 0; i < number.length(); i++) {
            if (i == 3 || i == 7) {
                continue;
            }

            char digit = number.charAt(i);
            if (digit < '0' || digit > '9') {
                throw new InvalidPhoneNumberException("Numer powinien mieć cyfry i myślniki");
            }

        }
        System.out.println("Dzwonię na numer: " + number);
    }

    public void displayCallHistory(){
        System.out.println("Brak historii");
    }
}

