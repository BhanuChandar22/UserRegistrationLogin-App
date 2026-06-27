package app.user.service;

import java.util.List;

import app.user.dto.LoginRequestDto;
import app.user.dto.RegisterRequestDto;
import app.user.dto.ResetRequestDto;
import app.user.entity.City;
import app.user.entity.Country;
import app.user.entity.State;

public interface IUserService {
	public List<Country> getCountries();
	public List<State> getStates(int countryId);
	public List<City> getCities(int stateId);
	public String register(RegisterRequestDto registerRequest);
	public String login(LoginRequestDto loginRequest);
	public String resetPassword(ResetRequestDto resetRequest);
}
