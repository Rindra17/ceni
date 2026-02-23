package model;

public class VoteSummary {
    private Long validCount;
    private Long blankCount;
    private Long nullCount;

    public VoteSummary() {
    }

    public VoteSummary(Long validCount, Long blankCount, Long nullCount) {
        this.validCount = validCount;
        this.blankCount = blankCount;
        this.nullCount = nullCount;
    }

    public Long getValidCount() {
        return validCount;
    }

    public void setValidCount(Long validCount) {
        this.validCount = validCount;
    }

    public Long getBlankCount() {
        return blankCount;
    }

    public void setBlankCount(Long blankCount) {
        this.blankCount = blankCount;
    }

    public Long getNullCount() {
        return nullCount;
    }

    public void setNullCount(Long nullCount) {
        this.nullCount = nullCount;
    }

    @Override
    public String toString() {
        return "VoteSummary{" +
                "validCount=" + validCount +
                ", blankCount=" + blankCount +
                ", nullCount=" + nullCount +
                '}';
    }
}
