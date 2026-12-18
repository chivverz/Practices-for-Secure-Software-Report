package com.snhu.sslserver;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class SslServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SslServerApplication.class, args);
	}

}

@RestController
class ServerController {
	private static final String DEVELOPER_NAME = "Monica Powers";
	private static final String DEFAULT_UNIQUE_DATA = "Artemis Financial Checksum - Monica Powers - 20261210";

	@GetMapping("/hash")
	public String generateChecksum(
			@RequestParam(defaultValue = DEFAULT_UNIQUE_DATA) String data)
			throws NoSuchAlgorithmException {

		MessageDigest digest = MessageDigest.getInstance("SHA-256");
		byte[] hashBytes = digest.digest(data.getBytes(StandardCharsets.UTF_8));

		StringBuilder hexChecksum = new StringBuilder(hashBytes.length * 2);
		for (byte b : hashBytes) {
			hexChecksum.append(String.format("%02x", b));
		}

		return "Name: " + DEVELOPER_NAME + "<br>"
				+ "Data String: " + data + "<br>"
				+ "Cipher / Algorithm: SHA-256<br>"
				+ "Checksum: " + hexChecksum.toString();
	}
	
}
