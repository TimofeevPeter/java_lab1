public class Human {
    @Default(String.class)
    private Object name;

    @Default(Integer.class)
    private Object age;

    @ToString(Mode.YES)
    private int age1 = 19;

    @ToString(Mode.YES)
    private String name1 = "Люций";

    @ToString(Mode.NO)
    private String password = "qwerty12345";

    private String email = "qwerty123@mail.ru";



}
