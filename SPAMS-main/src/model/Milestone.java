package model;

public enum Milestone {
    PROPOSAL("Proposal"),
    MIDTERM("Mid-term Review"),
    FINAL("Final Submission"),
    COMPLETED("Project Completed");
    private final String displayName;
    Milestone(String displayName) 
    {
        this.displayName = displayName;
    }
    @Override
    public String toString() 
    {
        return displayName;
    }
}
