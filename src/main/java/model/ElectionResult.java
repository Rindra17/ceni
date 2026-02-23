package model;

public class ElectionResult {
    private String name;
    private Long validVoteCOunt;

    public ElectionResult() {
    }

    public ElectionResult(String name, Long validVoteCOunt) {
        this.name = name;
        this.validVoteCOunt = validVoteCOunt;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getValidVoteCOunt() {
        return validVoteCOunt;
    }

    public void setValidVoteCOunt(Long validVoteCOunt) {
        this.validVoteCOunt = validVoteCOunt;
    }

    @Override
    public String toString() {
        return "ElectionResult{" +
                "name='" + name + '\'' +
                ", validVoteCOunt=" + validVoteCOunt +
                '}';
    }
}
