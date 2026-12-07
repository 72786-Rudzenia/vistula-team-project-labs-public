package labs;
import java.util.*;
public class MemoryRepository<K,V> implements Repository<K,V> {
    public void put(K key,V value){ /* TODO */ }
    public Optional<V> get(K key){return Optional.empty();}
    public boolean remove(K key){return false;}
    public int size(){return 0;}
}
