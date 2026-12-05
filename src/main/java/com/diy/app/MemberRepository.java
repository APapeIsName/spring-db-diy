package com.diy.app;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MemberRepository {

    public MemberRepository(final Connection conn) throws SQLException {
        final String sql = "create table Member (" +
                "id long AUTO_INCREMENT PRIMARY KEY, " +
                "memberId VARCHAR(30) UNIQUE, " +
                "money int" +
                ");";
        conn.createStatement().execute(sql);
    }

    public Member findById(final Connection conn, final Long id) throws SQLException {
        final String sql =
                "select * from member m where m.id = " + id;

        ResultSet resultSet = conn.createStatement().executeQuery(sql);

        String memberId = null;
        Integer money = null;
        while (resultSet.next()) {
            memberId = resultSet.getNString("memberId");
            money = resultSet.getInt("money");
        }

        resultSet.close();
        return new Member(memberId, money);
    }

    public void save(final Connection conn, final Member member) throws SQLException {
        final String sql =
                "insert into member(memberId, money) " +
                        "values (\'" + member.getMemberId() + "\', " + member.getMoney() + ")";

        conn.createStatement().execute(sql);
        conn.commit();
    }

    public void update(final Connection conn, Long id, String memberId, int money) throws SQLException {
        final String sql =
                "update member " +
                        "set memberId = \'" + memberId + "\', money = " + money + " " +
                        "where id = " + id;

        conn.createStatement().executeUpdate(sql);
        conn.commit();
    }

    public void delete(final Connection conn, Long id) throws SQLException {
        final String sql = "delete from member where id = " + id;

        conn.createStatement().execute(sql);
        conn.commit();
    }
}
