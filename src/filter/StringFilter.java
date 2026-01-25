package filter;

public class StringFilter implements Filter<String>{

    @Override
    public String apply(String o) {
        if(o == null) {
            return "";
        }
        return o.trim();
    }
}
