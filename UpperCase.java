import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class UpperCase {
    public static void main(String[] args) {
        List<String> employeeNames = Arrays.asList("Vikram", "Pavithra", "Arjun", "Satheesh");
        List<String> upperCaseNames = new ArrayList<>();

        for(String name : employeeNames) {
            upperCaseNames.add(name.toUpperCase());
        }

        System.out.println("Uppercase List: " + upperCaseNames);
    }
}