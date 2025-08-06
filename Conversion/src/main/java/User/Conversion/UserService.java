package User.Conversion;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class UserService 
{
	public User getUserById(Long id) {
        // For example purposes, returning static data
        return new User(id, "john_doe", "john@example.com");
    }
	public List<User> getAllUsers() {
        return Arrays.asList(
                new User(1L, "john_doe", "john@example.com"),
                new User(2L, "alice_smith", "alice@example.com"),
                new User(3L, "bob_jones", "bob@example.com")
        );
    }
}
