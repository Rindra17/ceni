import repository.Dataretriever;

public class main {
    static void main() {
        Dataretriever dataretriever = new Dataretriever();

        long votes = dataretriever.countAllVotes();
        System.out.println(votes);
    }
}
