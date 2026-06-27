package app.user.dto;

import lombok.Data;

@Data
public class RegisterRequestDto {
	private String name;
	private String email;
	private Long phoneNo;
	private String country;
	private String state;
	private String city;
}
