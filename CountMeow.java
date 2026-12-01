public class CountMeow implements Meow_int{
    private final Cat original;
    private  int count=0;

    public CountMeow(Cat original) {
        this.original = original;
    }

    @Override
    public void meow() {
        original.meow();
        count++;
    }

    public int getCount() {
        return count;
    }


}
