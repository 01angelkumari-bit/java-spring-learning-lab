package reference_dtype_inject;

public class B
{
    private int y;


    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }
    public B()
    {
        super();
        this.y=y;
    }

    @Override
    public String toString() {
        return "B{" +
                "y=" + y +
                '}';
    }
}
