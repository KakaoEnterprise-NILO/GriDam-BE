package nilo.gridam;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.data.redis.RedisAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles; // ✅ test용


@SpringBootTest
@ActiveProfiles("dev")
@EnableAutoConfiguration(exclude = { RedisAutoConfiguration.class })
class GridamApplicationTests {

	@Test
	void contextLoads() {
	}

}
