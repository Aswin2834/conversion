package User.Conversion;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name="user_xml")
public class User 
{
	Long id;
	String name;
	String email;
	private List<User> users;
	 @XmlElement(name = "user")
	 @JsonProperty
	 public List<User> getUsers() {
		return users;
	}
	public void setUsers(List<User> users) {
		this.users = users;
	}
	public User(List<User> users) {
        this.users = users;
    }
	
	public User() {}
	@XmlElement(name="id")
	@JsonProperty
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	@XmlElement(name="Name")
	@JsonProperty
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public User(Long id, String name, String email) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
	}
	@XmlElement(name="email")
	@JsonProperty
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String toString() {
		return "UserService [id=" + id + ", name=" + name + ", email=" + email + "]";
	}
	
}
