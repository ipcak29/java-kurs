import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class CellPhone extends Phone {

    public CellPhone(String communicationInterface, Color color) {
        super(communicationInterface, color);
    }

    private final List<String> callHistory = new ArrayList<>();

    @Override
    public void call(String number) throws InvalidPhoneNumberException {
        if (callHistory.size() == 10){
            throw new CallHistoryException("Historia połączeń jest pełna");
        }
        super.call(number);
        callHistory.add(number);
        }

    @Override
    public void displayCallHistory() {
        callHistory.stream().forEach(System.out::println);
    }

    protected List<String> getCallHistory(){
        return List.copyOf(callHistory);
    }
}
