package app.user;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
@EntityScan("app.user.entity")
public class UserManagementApp1Application  implements CommandLineRunner{
//	@Autowired
//	private ICountryRepo contdb;
//	@Autowired
//	private IStateRepo statedb;
//	@Autowired
//	private ICityRepo citydb;
	
    public static void main(String[] args) {
        ConfigurableApplicationContext run = SpringApplication.run(UserManagementApp1Application.class, args);
//        UserServiceImpl bean = run.getBean(UserServiceImpl.class);
//        bean.getCountries().forEach(System.out::println);
//        
//        List<State> states = bean.getStates(1);
//        System.out.println(states);
//        List<City> cities = bean.getCities(1);
//        System.out.println(cities);
    }

	@Override
	public void run(String... args) throws Exception {
		
//		List<Country> countries = List.of(new Country("India"), new Country("USA"), new Country("Russia"), new Country("China"));
//		Iterable<Country> savedCountries = contdb.saveAll(countries);
//		System.out.println(savedCountries);
//		
//		Optional<Country> contry = contdb.findById(1);
//		Country india = contry.get();
//		System.out.println(india);
//		List<State> states = List.of(new State("Telangana", india) ,new State("Maharashtra",india),
//		        new State("UP",india),
//		        new State("Hariyana",india),
//		        new State("Tamilnadu",india),
//		        new State("Bihar",india));
//		statedb.saveAll(states);
//		
//		State telangana = statedb.findById(1).get();
//		System.out.println(telangana.getStateName());
//		
//		List<City> cities = List.of(new City("Hyderabad"), new City("Warngal"), new City("Nizamabad"), new City("Sidipet"));
//		for(City city : cities) {
//			city.setCountry(india);
//			city.setState(telangana);
//		}
//		citydb.saveAll(cities);
	}
}