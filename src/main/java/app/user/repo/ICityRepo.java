package app.user.repo;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import app.user.entity.City;

public interface ICityRepo extends CrudRepository<City, Integer> {
	
	@Query(nativeQuery = true, value = "select * from city where S_ID = :stateId")
	public List<City> getAllCitiesByStateId(@Param("stateId") int stateId);
}
