package com.example.SocialMedia;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import com.example.SocialMedia.jobs.SocialMediaApplication;

@SpringBootTest(classes = SocialMediaApplication.class)
@ActiveProfiles("test")
class SocialMediaApplicationTests {

	@Test
	void contextLoads() {
	}

}
