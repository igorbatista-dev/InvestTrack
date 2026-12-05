package com.investtrack.backend;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
class StatusController {

	@GetMapping("/api/v1/status")
	Map<String, String> status() {
		return Map.of("application", "InvestTrack", "status", "UP");
	}
}
