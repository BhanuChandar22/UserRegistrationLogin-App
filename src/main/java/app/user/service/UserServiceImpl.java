package app.user.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import app.user.dto.LoginRequestDto;
import app.user.dto.RegisterRequestDto;
import app.user.dto.ResetRequestDto;
import app.user.entity.City;
import app.user.entity.Country;
import app.user.entity.State;
import app.user.entity.User;
import app.user.repo.ICityRepo;
import app.user.repo.ICountryRepo;
import app.user.repo.IStateRepo;
import app.user.repo.IUserRepo;
import app.user.util.UserAppUtil;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class UserServiceImpl implements IUserService {

	private ICountryRepo contdb;
	private IStateRepo statedb;
	private ICityRepo citydb;
	private IUserRepo userdb;
	
	@Override
	public List<Country> getCountries() {
		return (List<Country>) contdb.findAll();
	}

	@Override
	public List<State> getStates(int countryId) {
		List<State> states = statedb.getStatesByCountryId(countryId);
		return states;
	}

	@Override
	public List<City> getCities(int stateId) {
		return citydb.getAllCitiesByStateId(stateId);
	}

	@Override
	public String register(RegisterRequestDto registerRequest) {
		User user = new User();
		BeanUtils.copyProperties(registerRequest, user);
		user.setIsPassUpd('N');
		String randomPassword = UserAppUtil.generateRandomPassword();
		user.setPassword(randomPassword);
		System.out.println(user);
		User savedUser = userdb.save(user);
		return savedUser != null ? savedUser.getPassword() : "User faild to register";
	}

	@Override
	public String login(LoginRequestDto loginRequest) {
		Optional<User> user = userdb.findByEmail(loginRequest.getEmail());
		Character isPassUpdated = 'Y';
		if(user.isPresent())
		{
			User dbData = user.get();
			isPassUpdated = dbData.getIsPassUpd();
		}
		if(isPassUpdated == 'N')
			return "You redirected to rest page, please reset your password";
		else
			return "Login page";
	}

	@Override
	public String resetPassword(ResetRequestDto resetRequest) {
		
		Optional<User> user = userdb.findByEmail(resetRequest.getEmail());
		String tempPassword = "";
		User updated = null;
		if(user.isPresent())
		{
			User dbData = user.get();
			tempPassword = dbData.getPassword();
			if(tempPassword.equals(resetRequest.getOldPassword()))
			{
				if(resetRequest.getNewPassword().equals(resetRequest.getConfirmPassword())) {
					dbData.setPassword(resetRequest.getNewPassword());
					dbData.setIsPassUpd('Y');
					updated = userdb.save(dbData);
				}else {
					return "New password and Confirm password must match!";
				}
			}else {
				return "Old password is wrong";
			}
		}else {
			return "please check email!";
		}
		return updated!=null ? "Password reset successful." : "Password reset failed.";
	}
	
	

}
