import java.util.Map;

public class Main {
    public static void main(String[] args) {
        int[] intArray = new int[]{1, 2, 1, 3, 2, 4, 5, 6};
        Integer[] integers = new Integer[]{1, 2, 1, 3, 2, 4, null, null};
        String[] strings = new String[]{"A", "B", "B", "A", "C", "D"};
        String[] emptyArray = new String[0];

        Map<Integer, Integer> intCounter = ObjectCounter.counter(intArray);
        Map<Integer, Integer> integerCounter = ObjectCounter.counter(integers);
        Map<String, Integer> stringCounter = ObjectCounter.counter(strings);
        Map<String, Integer> nullCounter = ObjectCounter.counter((String[]) null);
        Map<String, Integer> emptyCounter = ObjectCounter.counter(emptyArray);

        System.out.println(intCounter);
        System.out.println(integerCounter);
        System.out.println(stringCounter);
        System.out.println(nullCounter);
        System.out.println(emptyCounter);
    }
}