import java.util.*; public class UserRepository { private final Map<Integer, String> db = new HashMap<>(); public void save(int id, String name) { db.put(id, name); } }
