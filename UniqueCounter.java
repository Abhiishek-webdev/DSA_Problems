import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class UniqueCounter {
    public static int countUnique(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) return 0;
        Set<Integer> uniqueSet = new HashSet<>(numbers);
        return uniqueSet.size();
    }

    public static void main(String[] args) {
        System.out.println("Unique Count: " + countUnique(List.of(1, 2, 2, 3, 4, 4)));
    }
}