import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ObjectCounter {

    public static <T> Map<T, Integer> counter(T[] array) {
        if (array == null || array.length == 0) {
            return Collections.emptyMap();
        }

        Map<T, Integer> result = new HashMap<>();

        for (T object : array) {
            result.put(object, result.getOrDefault(object, 0) + 1);
        }

        return result;
    }

    public static Map<Integer, Integer> counter(int[] array) {
        if (array == null || array.length == 0) {
            return Collections.emptyMap();
        }

        Map<Integer, Integer> result = new HashMap<>();

        for (int number : array) {
            result.put(number, result.getOrDefault(number, 0) + 1);
        }

        return result;
    }
}
