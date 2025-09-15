package ca.sheridancollege.saquika.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class VideoGame {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String name;
	private double price;
	private int quantity;
	private String employeeName;
	
	
	// Foreign keys modification
	@ManyToOne
	@JsonIgnore
    @JoinColumn(name = "farmer_id") // this will be the foreign key in the Poster table
    private Farmer farmer;
	
	
	public String getEmployeeName() {
	    if (farmer != null) {
	        return farmer.getName(); // return the Lawyers name if it's set (like in bootstrap)
	    } else
	    return employeeName; // return the JSON value or passed value from WEB
	}
}
