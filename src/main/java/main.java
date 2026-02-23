import model.CandidateVoteCount;
import model.VoteSummary;
import model.VoteTypeCount;
import repository.Dataretriever;

import java.util.List;

public class main {
    static void main() {
        Dataretriever dataretriever = new Dataretriever();

        long votes = dataretriever.countAllVotes();
        List<VoteTypeCount> votesType = dataretriever.countVotesByType();
        List<CandidateVoteCount> candidateVoteCounts = dataretriever.countValidVotesByCandidate();
        VoteSummary summary = dataretriever.computeVoteSummary();
        double rate = dataretriever.computeTurnoutRate();

        System.out.println(rate);
    }
}
