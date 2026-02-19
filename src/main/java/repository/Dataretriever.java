package repository;

import database.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Dataretriever {
    DbConnection connection = new DbConnection();

    public long countAllVotes() {
        String sql = """
                select count(id) as total_votes
                    from vote v;
                """;

        try (Connection conn = connection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            try (ResultSet rs = stmt.executeQuery()) {
                return (rs.next()) ? rs.getLong(1) : 0;
            }
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
