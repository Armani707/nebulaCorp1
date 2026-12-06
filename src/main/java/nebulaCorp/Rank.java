package nebulaCorp;

public enum Rank {
    CADET(1),
    OFFICER(2),
    CAPITAN(3),
    COMMANDER(4);

    private final int level;

    Rank(int level) {
        this.level = level;
    }

    public int getLevel() {
        return level;
    }
}
