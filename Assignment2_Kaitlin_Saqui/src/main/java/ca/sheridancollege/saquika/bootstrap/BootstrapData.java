package ca.sheridancollege.saquika.bootstrap;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import ca.sheridancollege.saquika.domain.Farmer;
import ca.sheridancollege.saquika.domain.VideoGame;
import ca.sheridancollege.saquika.repositories.FarmerRepository;
import ca.sheridancollege.saquika.repositories.VideoGameRepository;
import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class BootstrapData implements CommandLineRunner{
	
	private FarmerRepository fRepo;
	private VideoGameRepository vRepo;
	
	@Override
	public void run(String... args) throws Exception {
		// Part 2: Create 3 Farmers
		Farmer f1 = Farmer.builder().name("Kaitlin Saqui").build();
		Farmer f2 = Farmer.builder().name("Tomo Yuki").build();
		Farmer f3 = Farmer.builder().name("Lexa Mae").build();
		
		fRepo.save(f1);
		fRepo.save(f2);
		fRepo.save(f3);
		
		//Part 3: Create 10 VideoGames
		VideoGame v1 = VideoGame.builder().name("Elden Ring").price(49.99).quantity(50).farmer(f1).employeeName("Kaitlin Saqui").build();
		VideoGame v2 = VideoGame.builder().name("The Last of Us Part II").price(39.99).quantity(15).farmer(f1).employeeName("Kaitlin Saqui").build();
		VideoGame v3 = VideoGame.builder().name("Ghost of Tsushima").price(39.99).quantity(100).farmer(f1).employeeName("Kaitlin Saqui").build();
		VideoGame v4 = VideoGame.builder().name("Red Dead Redemption 2").price(29.99).quantity(30).farmer(f2).employeeName("Tomo Yuki").build();
		VideoGame v5 = VideoGame.builder().name("Harvest Moon").price(9.99).quantity(30).farmer(f2).employeeName("Tomo Yuki").build();
		VideoGame v6 = VideoGame.builder().name("Metal Gear Solid Peace Walker").price(19.99).quantity(20).farmer(f2).employeeName("Tomo Yuki").build();
		VideoGame v7 = VideoGame.builder().name("Monster Hunter Wilds").price(89.99).quantity(10).farmer(f2).employeeName("Tomo Yuki").build();
		VideoGame v8 = VideoGame.builder().name("Halo Combat Edition").price(29.99).quantity(20).farmer(f3).employeeName("Lexa Mae").build();
		VideoGame v9 = VideoGame.builder().name("Pikmin 4").price(79.99).quantity(40).farmer(f3).employeeName("Lexa Mae").build();
		VideoGame v10 = VideoGame.builder().name("Persona 5").price(59.99).quantity(80).farmer(f3).employeeName("Lexa Mae").build();
		
		vRepo.save(v1);
		vRepo.save(v2);
		vRepo.save(v3);
		vRepo.save(v4);
		vRepo.save(v5);
		vRepo.save(v6);
		vRepo.save(v7);
		vRepo.save(v8);
		vRepo.save(v9);
		vRepo.save(v10);
	}

}
