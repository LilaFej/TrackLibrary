package fi.haagahelia.project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	CommandLineRunner demoData(SongRepository songRepository, PlaylistRepository playlistRepository) {
		return args -> {
			Playlist roadTrip = playlistRepository.save(new Playlist("Road Trip"));
			Playlist classics = playlistRepository.save(new Playlist("Classics"));
			Playlist chillMix = playlistRepository.save(new Playlist("Chill Mix"));

			Song dreams = new Song("Dreams", "Fleetwood Mac", "Rumours", 1977, "Rock");
			dreams.setPlaylist(chillMix);
			songRepository.save(dreams);

			Song billieJean = new Song("Billie Jean", "Michael Jackson", "Thriller", 1982, "Pop");
			billieJean.setPlaylist(roadTrip);
			songRepository.save(billieJean);

			Song takeFive = new Song("Take Five", "The Dave Brubeck Quartet", "Time Out", 1959, "Jazz");
			takeFive.setPlaylist(classics);
			songRepository.save(takeFive);

			Song teenSpirit = new Song("Smells Like Teen Spirit", "Nirvana", "Nevermind", 1991, "Grunge");
			teenSpirit.setPlaylist(roadTrip);
			songRepository.save(teenSpirit);
		};
	}

}
