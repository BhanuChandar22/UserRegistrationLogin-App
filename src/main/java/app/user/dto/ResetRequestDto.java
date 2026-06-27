package app.user.dto;

import lombok.Data;

@Data
public class ResetRequestDto {
	private String email;
	private String oldPassword;
	private String newPassword;
	private String confirmPassword;
}
