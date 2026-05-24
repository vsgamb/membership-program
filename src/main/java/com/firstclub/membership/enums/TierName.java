package com.firstclub.membership.enums;

public enum TierName {
    STANDARD(0),
    SILVER(1),
    GOLD(2),
    PLATINUM(3);

    private final int rank;

    TierName(int rank) {
        this.rank = rank;
    }

    public int getRank() {
        return rank;
    }

    public boolean isHigherThan(TierName other) {
        return this.rank > other.rank;
    }

    public boolean isLowerThan(TierName other) {
        return this.rank < other.rank;
    }
}
