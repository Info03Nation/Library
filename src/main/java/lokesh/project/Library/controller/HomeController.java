package lokesh.project.Library.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

	@GetMapping("/running")
	public String home() {
		return "✅ Library Application is Running!";
	}
}
