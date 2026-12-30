package io.github.rrv1987.qshop;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class QshopApplicationTests {

    @Test
    void contextLoads() {}
}
