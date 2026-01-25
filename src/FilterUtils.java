import filter.Filter;

import java.util.Arrays;

public class FilterUtils {
    public static <T> T[] filter(T[] array, Filter<T> filter) {
        if (array == null || filter == null) {
            throw new IllegalArgumentException("в аргументы метода не должно быть передано null");
        }
        return Arrays.stream(array)
                .map(filter::apply)
                .toArray(size -> Arrays.copyOf(array, size));
    }
}
