package model;

public class CandidateVoteCount {
    private String name;
    private Long validVoteCount;

    public CandidateVoteCount() {
    }

    public CandidateVoteCount(String name, Long validVoteCount) {
        this.name = name;
        this.validVoteCount = validVoteCount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getValidVoteCount() {
        return validVoteCount;
    }

    public void setValidVoteCount(Long validVoteCount) {
        this.validVoteCount = validVoteCount;
    }

    @Override
    public String toString() {
        return "CandidateVoteCount{" +
                "name='" + name + '\'' +
                ", validVoteCount=" + validVoteCount +
                '}';
    }
}
