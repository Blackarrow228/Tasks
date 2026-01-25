package filter;

public class NumberFilter implements Filter<Integer>{

    @Override
    public Integer apply(Integer o) {
        if(o == null) {
            return 0;
        }
        return o + o;
    }
}
