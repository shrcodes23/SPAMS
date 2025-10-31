package model;
public class ProjectAllocation 
{
    private Student student;
    private Project project;
    private Guide guide;
    private Milestone currentMilestone;
    private String status;
    public ProjectAllocation(Student student, Project project, Guide guide) {
        this.student = student;
        this.project = project;
        this.guide = guide;
        this.currentMilestone = Milestone.PROPOSAL;
        this.status = "Assigned";
    }
    public Student getStudent() 
    { 
        return student; 
    }
    public Project getProject() 
    { 
        return project; 
    }
    public Guide getGuide() 
    { 
        return guide; 
    }
    public Milestone getCurrentMilestone() 
    { 
        return currentMilestone; 
    }
    public void setCurrentMilestone(Milestone currentMilestone) 
    {
        this.currentMilestone = currentMilestone;
        if (currentMilestone == Milestone.COMPLETED) 
        {
            this.status = "Completed";
        } 
        else 
        {
            this.status = "In-progress";
        }
    }
    public String getStatus() 
    { 
        return status; 
    }
    @Override
    public String toString() 
    {
        return student.getName() + " → " + project.getTitle() + " [Guide: " + guide.getName() + ", Status: " + status + "]";
    }
}