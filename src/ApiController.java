public class ApiController { private final BackendService service = new BackendService(); public String registerUser(String name) { service.addUser(name); return "200 OK: " + name; } }
