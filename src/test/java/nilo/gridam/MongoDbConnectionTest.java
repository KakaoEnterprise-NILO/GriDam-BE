package nilo.gridam;

import static org.assertj.core.api.Assertions.assertThat;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoDatabase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class MongoDbConnectionTest {

    @Autowired
    private MongoClient mongoClient;

    @Test
    void mongoDb연결_테스트() {
        MongoDatabase database = mongoClient.getDatabase("sample_mflix");
        assertThat(database).isNotNull();
        System.out.println("MongoDB 연결 성공!");
    }
} 