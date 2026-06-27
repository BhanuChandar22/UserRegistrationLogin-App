package app.user.repo;

import org.springframework.data.repository.CrudRepository;

import app.user.entity.Country;

public interface ICountryRepo extends CrudRepository<Country, Integer> {

}
