package com.jh.supplement_stock_manager;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = "spring.jpa.hibernate.ddl-auto=none")
@ActiveProfiles("test")
class TestDatabaseConnectionTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void 테스트_DB_연결_확인() {

        // 현재 연결된 DB 이름 조회
        String databaseName = jdbcTemplate.queryForObject(
                "SELECT DATABASE()", String.class
        );

        // 연결된 DB 이름 출력
        System.out.println("연결된 DB: " + databaseName);

        // 테스트 전용 DB에 연결되었는지 검증
        assertThat(databaseName)
                .isEqualTo("supplement_stock_manager_test");
    }
}
