package app.user.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@RequiredArgsConstructor
public class City {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private Integer cityId;
	@NonNull
	private String cityName;
	@ManyToOne
	@JoinColumn(name = "c_id")
	private Country country;
	@ManyToOne
	@JoinColumn(name = "s_id")
	private State state;
}
