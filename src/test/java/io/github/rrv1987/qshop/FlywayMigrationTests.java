package io.github.rrv1987.qshop;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.jdbc.core.JdbcTemplate;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
public class FlywayMigrationTests {

    @Autowired JdbcTemplate jdbcTemplate;

    @Test
    void flywayMigratesEventPublicationTables() {
        var tables =
                jdbcTemplate.queryForList(
                        """
                        SELECT table_name
                        FROM information_schema.tables
                        WHERE table_schema = 'public'
                          AND table_name IN ('event_publication', 'event_publication_archive')
                        """,
                        String.class);

        assertThat(tables)
                .containsExactlyInAnyOrder("event_publication", "event_publication_archive");
    }
}
