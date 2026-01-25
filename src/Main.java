import filter.NumberFilter;
import filter.StringFilter;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        String[] strings = {"  abs  ", "  fab", "  log  ", null};
        Integer[] numbers = {3, 1, 2, null};

        StringFilter stringFilter = new StringFilter();
        NumberFilter numberFilter = new NumberFilter();

        String[] filteredStrings = FilterUtils.filter(strings, stringFilter);
        Integer[] filteredNumbers = FilterUtils.filter(numbers, numberFilter);

        System.out.println(Arrays.toString(filteredStrings));
        System.out.println(Arrays.toString(filteredNumbers));
    }
}