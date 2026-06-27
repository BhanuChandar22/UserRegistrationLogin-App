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
@RequiredArgsConstructor
@NoArgsConstructor
public class State {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private Integer sId;
	@NonNull
	private String stateName;
	@ManyToOne
	@JoinColumn(name = "c_id")
	@NonNull
	private Country country;
}
