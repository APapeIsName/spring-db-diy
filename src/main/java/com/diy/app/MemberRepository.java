package com.diy.app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MemberRepository {

    public MemberRepository(final Connection conn) throws SQLException {
        final String sql = "create table member (" +
                "id long AUTO_INCREMENT PRIMARY KEY, " +
                "memberId VARCHAR(30) UNIQUE, " +
                "money int" +
                ");";
        conn.prepareStatement(sql).execute();
    }

    public Member findById(final Connection conn, final Long id) throws SQLException {
        final String sql =
                "select * from member m where m.id = ?";

        PreparedStatement preparedStatement = conn.prepareStatement(sql);
        preparedStatement.setLong(1, id);

        ResultSet resultSet = preparedStatement.executeQuery();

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
                        "values (?, ?)";

        PreparedStatement preparedStatement = conn.prepareStatement(sql);
        preparedStatement.setString(1, member.getMemberId());
        preparedStatement.setInt(2, member.getMoney());
        preparedStatement.execute();
        conn.commit();
    }

    public void update(final Connection conn, Long id, String memberId, int money) throws SQLException {
        final String sql =
                "update member " +
                        "set memberId = ?, money = ?" +
                        "where id = ?";

        PreparedStatement preparedStatement = conn.prepareStatement(sql);
        preparedStatement.setString(1, memberId);
        preparedStatement.setInt(2, money);
        preparedStatement.setLong(3, id);
        preparedStatement.execute();
        conn.commit();
    }

    public void delete(final Connection conn, Long id) throws SQLException {
        final String sql = "delete from member where id = ?";

        PreparedStatement preparedStatement = conn.prepareStatement(sql);
        preparedStatement.setLong(1, id);
        preparedStatement.execute();
        conn.commit();
    }
}
