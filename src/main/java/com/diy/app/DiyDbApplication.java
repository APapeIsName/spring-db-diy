package com.diy.app;

import com.diy.framework.context.ApplicationContext;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * 웹 서버 없이 컨테이너만 띄우는 실행 진입점.
 * 주차가 진행되면서 여기서 확인할 내용이 늘어난다.
 */
public class DiyDbApplication {

    public static void main(final String[] args) throws SQLException {
        final ApplicationContext applicationContext = new ApplicationContext("com.diy");
        applicationContext.initialize();

        final String url = "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1";
        final String username = "sa";
        final String password = "";
        Connection connection = null;

        JdbcConnector jdbcConnector = JdbcConnector.getInstance();

        try {
            jdbcConnector.connect(url, username, password);
            connection = jdbcConnector.getConnection();

            MemberRepository memberRepository = new MemberRepository(jdbcConnector.getConnection());

            memberRepository.save(connection, new Member("firstman", 10));
            Member memberBeforeUpdate = memberRepository.findById(connection, 1L);
            System.out.println(memberBeforeUpdate);

            memberRepository.update(connection, 1L, "first_man", 1000);
            Member memberAfterUpdate = memberRepository.findById(connection, 1L);
            System.out.println(memberAfterUpdate);

            memberRepository.delete(connection, 1L);
//            Member memberAfterDelete = memberRepository.findById(connection, 1L);
//            System.out.println(memberAfterDelete);

        } catch (SQLException e) {
            System.out.println("SQL Exception: " + e.getMessage());
        } finally {
            if (connection != null) connection.close();
        }

        System.out.println("컨테이너 초기화 완료");
    }
}
