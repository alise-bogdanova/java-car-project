public class CacheTest {
    public static void main(String[] args) {
        System.out.println("=== Тестирование Cache<Integer> ===");
        Cache<Integer> cache = new Cache<>(3);
        
        cache.add(1);
        cache.add(2);
        cache.add(3);
        System.out.println("Кэш: " + cache);
        
        cache.add(4);
        System.out.println("После добавления 4: " + cache);
        
        System.out.println("getFirst(): " + cache.getFirst());
        System.out.println("getLast(): " + cache.getLast());
        System.out.println("exists(2): " + cache.exists(2));
        System.out.println("getItemByIndex(1): " + cache.getItemByIndex(1));
    }
}
