package com.restroone;  // ye file kis folder mein hai

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication    // Spring ko: yahan se setup karo
public class RestrooneApplication {   // class ka naam

	public static void main(String[] args) {   // program yahan se shuru hota hai
		SpringApplication.run(RestrooneApplication.class, args);   // server chalu karo
	}

}
