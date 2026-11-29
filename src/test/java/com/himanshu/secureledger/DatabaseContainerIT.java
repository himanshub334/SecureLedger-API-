package com.himanshu.secureledger;
import org.junit.jupiter.api.Test;import org.testcontainers.containers.MySQLContainer;import org.testcontainers.junit.jupiter.Container;import org.testcontainers.junit.jupiter.Testcontainers;import static org.junit.jupiter.api.Assertions.*;
@Testcontainers class DatabaseContainerIT {@Container static MySQLContainer<?> mysql=new MySQLContainer<>("mysql:8.4").withDatabaseName("ledger").withUsername("test").withPassword("test");@Test void mysqlStarts(){assertTrue(mysql.isRunning());assertNotNull(mysql.getJdbcUrl());}}
