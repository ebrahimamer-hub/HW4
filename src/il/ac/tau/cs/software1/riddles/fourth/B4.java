package il.ac.tau.cs.software1.riddles.fourth;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class B4 implements Iterator<String>{
    private final String[] strings;
    private final long total;
    private long position = 0;
    
	public B4(String[] strings,int k) {
        this.strings = strings;
        this.total = (long) strings.length * k ;
    }
    @Override
    public boolean hasNext() {
        return position < total;
    }
    @Override
    public String next(){
        if(!hasNext()){
            throw new NoSuchElementException();
        }
        int index = (int) (position % strings.length);
        position++;
        return strings[index];
    }
}
