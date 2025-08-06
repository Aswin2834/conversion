
package User.Conversion;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController 
{
	
	 private final UserService userService;

	    // Constructor injection
	    public UserController(UserService userService) {
	        this.userService = userService;
	    }

	    @GetMapping(value = "/user/{id}", produces = { "application/json", "application/xml" })
	    public User getUser(@PathVariable Long id) {
	        return userService.getUserById(id);
	    }
	    @PostMapping(value = "/users", produces = { "application/json", "application/xml" })
	    public User getAllUsers() {
	        List<User> userList = userService.getAllUsers();
	        return new User(userList);
	    }
}
