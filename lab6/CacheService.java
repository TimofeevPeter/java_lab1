@Cache({"users", "products", "orders"})
public class CacheService {
    public void getUsers() {
        System.out.println("Получаем пользователей");
    }
}