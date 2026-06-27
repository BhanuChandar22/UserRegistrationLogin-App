package app.user.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import app.user.entity.User;

public interface IUserRepo extends JpaRepository<User, Integer>  {
	Optional<User> findByEmail(String emailId);
}
