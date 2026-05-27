package com.voting;

public class VoteModel {
    private String candidateName;
    private int voteCount;

    public VoteModel(String candidateName, int voteCount) {
        this.candidateName = candidateName;
        this.voteCount = voteCount;
    }

    public String getCandidateName() { return candidateName; }
    public void setCandidateName(String candidateName) { this.candidateName = candidateName; }
    public int getVoteCount() { return voteCount; }
    
    public synchronized void incrementVote() {
        this.voteCount++;
    }
}
