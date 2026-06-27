package app.user.rest;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import app.user.dto.CityResponseDto;
import app.user.dto.CountryResponseDto;
import app.user.dto.LoginRequestDto;
import app.user.dto.RegisterRequestDto;
import app.user.dto.ResetRequestDto;
import app.user.dto.StateResponseDto;
import app.user.entity.City;
import app.user.entity.Country;
import app.user.entity.State;
import app.user.service.IUserService;

@RestController
@RequestMapping("/users/api")
public class UserRestController {
	@Autowired
	private IUserService ser;
	
	@PostMapping("/register")
	public String register(@RequestBody RegisterRequestDto userData) {
		return ser.register(userData);
	}
	@PostMapping("/login")
	public String register(@RequestBody LoginRequestDto userData) {
		return ser.login(userData);
	}
	@PostMapping("/reset")
	public String resetPass(@RequestBody ResetRequestDto userData) {
		return ser.resetPassword(userData);
	}
	
	@GetMapping("/countries")
	public List<CountryResponseDto> showCountries(){
		List<Country> countries = ser.getCountries();
//		System.err.print  ("COUNTRIES : "+countries);
		
		List<CountryResponseDto> countriesResponse = countries.stream().map(country -> {
			CountryResponseDto dto = new CountryResponseDto();
			BeanUtils.copyProperties(country,dto);
			return dto;
		}).toList();
		System.err.print  ("COUNTRIES : "+countriesResponse);
//		BeanUtils.copyProperties(countries, countries)
		return countriesResponse;
	}
	
	@GetMapping("/states/{countryId}")
	public List<StateResponseDto> showStates(@PathVariable int countryId){
		List<State> states = ser.getStates(countryId);
//		System.err.print  ("STATES : "+states);
		List<StateResponseDto> stateReponse = states.stream().map(state -> {
			StateResponseDto dto = new StateResponseDto();
			BeanUtils.copyProperties(state, dto);
			return dto;
		}).toList();
		System.err.print  ("STATES : "+stateReponse);
		return stateReponse;
	}
	
	@GetMapping("/cities/{stateId}")
	public List<CityResponseDto> showCities(@PathVariable int stateId){
		List<City> cities = ser.getCities(stateId);
//		System.err.print  ("CITIES : "+cities);
		List<CityResponseDto> cityReponse = cities.stream().map(city -> {
			CityResponseDto dto = new CityResponseDto();
			BeanUtils.copyProperties(city, dto);
			return dto;
		}).toList();
		System.err.print  ("CITIES : "+cityReponse);
		return cityReponse;
	}
	

	
}
