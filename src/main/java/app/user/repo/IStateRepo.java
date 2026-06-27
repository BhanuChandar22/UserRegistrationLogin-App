package app.user.repo;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import app.user.entity.State;

public interface IStateRepo extends CrudRepository<State, Integer> {
	
	@Query("select s from State s where s.country.cId = :countryId")
	public List<State> getStatesByCountryId(@Param("countryId") int countryId);
}
