package com.Tasks.TaskManager.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="Users_Table")
public class Users {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;

	@NotBlank(message=  "The userName should not be Blank")
	@NotNull(message = "The userName should not be null")
	@Size(min=3, max=10, message="Invalid Size")
	private String userName;
	@NotNull(message = "The password should not be null")
	@NotBlank(message = "The password should not be Blank")
	@Size(min=3, message="Invalid Size")
	private String password;
	@Email(message = "The email should be valid")
	@Pattern(regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$",
    		message = "Invalid email format")
	@NotNull(message = "The email should not be null")
	private String email;
	public Users() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Users(long id, @NotBlank @NotNull @Size(min = 3, max = 10) String userName,
			@NotNull @NotBlank @Size(min = 3, max = 10) String password,
			@Email @Pattern(regexp = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$\r\n") @NotNull String email) {
		super();
		this.id = id;
		this.userName = userName;
		this.password = password;
		this.email = email;
	}
	@Override
	public String toString() {
		return "Users [id=" + id + ", userName=" + userName + ", password=" + password + ", email=" + email + "]";
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	
}
