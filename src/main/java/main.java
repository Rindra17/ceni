import model.CandidateVoteCount;
import model.VoteTypeCount;
import repository.Dataretriever;

import java.util.List;

public class main {
    static void main() {
        Dataretriever dataretriever = new Dataretriever();

        long votes = dataretriever.countAllVotes();
        List<VoteTypeCount> votesType = dataretriever.countVotesByType();
        List<CandidateVoteCount> candidateVoteCounts = dataretriever.countValidVotesByCandidate();
        System.out.println(candidateVoteCounts);
    }
}
