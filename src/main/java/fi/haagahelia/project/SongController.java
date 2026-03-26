package fi.haagahelia.project;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SongController {

	private final SongRepository songRepository;
	private final PlaylistRepository playlistRepository;

	public SongController(SongRepository songRepository, PlaylistRepository playlistRepository) {
		this.songRepository = songRepository;
		this.playlistRepository = playlistRepository;
	}

	@GetMapping("/songlist")
	public String songList(Model model) {
		model.addAttribute("songs", songRepository.findAll());
		return "songlist";
	}

	@GetMapping("/addsong")
	public String addSong(Model model) {
		model.addAttribute("song", new Song());
		model.addAttribute("playlists", playlistRepository.findAll());
		return "addsong";
	}

	@GetMapping("/editsong/{id}")
	public String editSong(@PathVariable("id") Long id, Model model) {
		Song song = songRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid song id: " + id));
		model.addAttribute("song", song);
		model.addAttribute("playlists", playlistRepository.findAll());
		return "editsong";
	}

	@PostMapping("/savesong")
	public String saveSong(@ModelAttribute Song song, @RequestParam(value = "playlistId", required = false) Long playlistId) {
		song.setPlaylist(resolvePlaylist(playlistId));
		songRepository.save(song);
		return "redirect:/songlist";
	}

	@PostMapping("/updatesong")
	public String updateSong(@ModelAttribute Song song, @RequestParam(value = "playlistId", required = false) Long playlistId) {
		song.setPlaylist(resolvePlaylist(playlistId));
		songRepository.save(song);
		return "redirect:/songlist";
	}

	@GetMapping("/deletesong/{id}")
	public String deleteSong(@PathVariable("id") Long id) {
		songRepository.deleteById(id);
		return "redirect:/songlist";
	}

	private Playlist resolvePlaylist(Long playlistId) {
		if (playlistId == null) {
			return null;
		}

		return playlistRepository.findById(playlistId)
			.orElseThrow(() -> new IllegalArgumentException("Invalid playlist id: " + playlistId));
	}
}