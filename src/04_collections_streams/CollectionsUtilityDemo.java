import java.util.*;

public class CollectionsUtilityDemo {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>(List.of(5, 3, 9, 3, 1));
        Collections.sort(nums);       System.out.println(nums);
        Collections.reverse(nums);    System.out.println(nums);
        Collections.shuffle(nums, new Random(1)); System.out.println(nums);
        System.out.println(Collections.max(nums) + " " + Collections.min(nums) + " " + Collections.frequency(nums, 3));
        List<Integer> fixed = List.of(1, 2, 3);
        try { fixed.add(4); } catch (UnsupportedOperationException e) { System.out.println("List.of is immutable"); }
        List<Integer> readOnly = Collections.unmodifiableList(nums);
        System.out.println(readOnly.size());
    }
}
