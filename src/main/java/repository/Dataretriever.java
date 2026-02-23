package repository;

import database.DbConnection;
import model.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Dataretriever {

    public long countAllVotes() {
        String sql = """
                select count(id) as total_votes
                    from vote v
                """;

        DbConnection connection = new DbConnection();

        try (Connection conn = connection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            try (ResultSet rs = stmt.executeQuery()) {
                return (rs.next()) ? rs.getLong(1) : 0;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<VoteTypeCount> countVotesByType() {
        String sql = """
                select vote_type ,count (voter_id) as count
                     from vote
                group by vote_type
                order by count desc;
                """;

        DbConnection connection = new DbConnection();
        List<VoteTypeCount> voteTypeCounts = new ArrayList<>();

        try (Connection conn = connection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    VoteTypeCount voteTypeCount = new VoteTypeCount();
                    voteTypeCount.setVoteType(VoteType.valueOf(rs.getString("vote_type")));
                    voteTypeCount.setCount(rs.getLong("count"));

                    voteTypeCounts.add(voteTypeCount);
                }
            }
            return voteTypeCounts;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<CandidateVoteCount> countValidVotesByCandidate() {
        String sql = """
                select c.name ,count(case when vote_type='VALID' then vote_type end) as valid
                from candidate c
                join vote v on v.candidate_id = c.id
                group by name
                """;

        DbConnection connection = new DbConnection();
        List<CandidateVoteCount> candidateVoteCounts = new ArrayList<>();

        try (Connection conn = connection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    CandidateVoteCount candidateVoteCount = new CandidateVoteCount();
                    candidateVoteCount.setName(rs.getString("name"));
                    candidateVoteCount.setValidVoteCount(rs.getLong("valid"));

                    candidateVoteCounts.add(candidateVoteCount);
                }
                return candidateVoteCounts;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public VoteSummary computeVoteSummary() {
        String sql = """
                select count(case when vote_type='VALID' then vote_type end) as valid_count,
                       count(case when vote_type='BLANK' then vote_type end) as blank_count,
                       count(case when vote_type='NULL' then vote_type end) as null_count
                from vote
                """;

        DbConnection connection = new DbConnection();

        try (Connection conn = connection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            try (ResultSet rs = stmt.executeQuery()) {
                rs.next();
                VoteSummary voteSummary = new VoteSummary();
                voteSummary.setValidCount(rs.getLong("valid_count"));
                voteSummary.setBlankCount(rs.getLong("blank_count"));
                voteSummary.setNullCount(rs.getLong("null_count"));
                return voteSummary;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public double computeTurnoutRate() {
        String sql = """
                select count(voter_id) / count(v.id) as rate
                    from vote v
                join voter on v.voter_id = voter.id
                """;

        DbConnection connection = new DbConnection();

        try (Connection conn = connection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            try (ResultSet rs = stmt.executeQuery()) {
                rs.next();
                double rate =  rs.getDouble("rate");
                return rate * 100;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public ElectionResult findWinner() {
        String sql = """
                select c.name, count(case when vote_type='VALID' then vote_type end) as valid_vote_count
                from vote v
                join candidate c on v.candidate_id = c.id
                join voter vr on v.voter_id = vr.id
                group by c.name
                order by valid_vote_count desc
                limit 1;
                """;

        DbConnection connection = new DbConnection();
        ElectionResult electionResult = new ElectionResult();

        try (Connection conn = connection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            try (ResultSet rs = stmt.executeQuery()) {
               if ( rs.next()) {
                  electionResult.setName(rs.getString("name"));
                  electionResult.setValidVoteCOunt(rs.getLong("valid_vote_count"));
               }
                return electionResult;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
