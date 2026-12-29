package il.ac.tau.cs.software1.riddles.first;

public class B1 extends A1{
    @Override
    protected String foo() {
        String value = new C1().foo();
        return value.substring(0,value.length()-1);
    }
	
}
