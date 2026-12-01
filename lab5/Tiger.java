public class Tiger implements Meow_int {
    private final String name;

    public Tiger(String name) {
        this.name = name;
    }

    @Override
    public void meow() {
        System.out.println(name + "(тигр): мяу!");
    }

    @Override
    public String toString() {
        return "Тигр: " + name;
    }


}
