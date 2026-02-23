import model.CandidateVoteCount;
import model.ElectionResult;
import model.VoteSummary;
import model.VoteTypeCount;
import repository.Dataretriever;

import java.util.List;

public class Main {
    static void main() {
        Dataretriever dataretriever = new Dataretriever();

        long votes = dataretriever.countAllVotes();
        List<VoteTypeCount> votesType = dataretriever.countVotesByType();
        List<CandidateVoteCount> candidateVoteCounts = dataretriever.countValidVotesByCandidate();
        VoteSummary summary = dataretriever.computeVoteSummary();
        double rate = dataretriever.computeTurnoutRate();
        ElectionResult electionResult = dataretriever.findWinner();

        System.out.println("=== countAllVotes ===");
        System.out.println("Total votes count: " + votes);

        System.out.println("\n=== countAllVotes ===");
        for (VoteTypeCount voteTypeCount : votesType) {
            System.out.println(voteTypeCount.getVoteType() + " : " + voteTypeCount.getCount());
        }

        System.out.println("\n=== countValidVotesByCandidate ===");
        for (CandidateVoteCount candidateVoteCount : candidateVoteCounts) {
            System.out.println(candidateVoteCount.getName() + " | " + candidateVoteCount.getValidVoteCount());
        }

        System.out.println("\n=== computeVoteSummary ===");
        System.out.println("validCount = " + summary.getValidCount() + "\n" +
                "blankCount = " + summary.getBlankCount() + "\n" +
                "nullCount = " + summary.getNullCount() );

        System.out.println("\n=== computeTurnoutRate ===");
        System.out.println("Rate = " + rate);

        System.out.println("\n=== findWinner ===");
        System.out.println(electionResult.getName() + " : " + electionResult.getValidVoteCOunt());
    }
}
