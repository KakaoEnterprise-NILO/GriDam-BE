package nilo.gridam;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles; // ✅ test용


@SpringBootTest
@ActiveProfiles("test")
class GridamApplicationTests {

	@Test
	void contextLoads() {
	}

}
