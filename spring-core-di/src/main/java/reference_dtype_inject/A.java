package reference_dtype_inject;

public class A
{
    private int a;
    private B ob;//A is dependent on B
    //B=dependencies
    //A=dependent

    public int getA() {
        return a;
    }

    public void setA(int a) {
        this.a = a;
    }

    public B getOb() {
        return ob;
    }

    public void setOb(B ob) {
        this.ob = ob;
    }

    public A() {
        super();
        this.a = a;
        this.ob = ob;
    }

    @Override
    public String toString() {
        return "A{" +
                "a=" + a +
                ", ob=" + ob +
                '}';
    }
}
