package model;
public class Project 
{
    private String id;
    private String title;
    private String domain;
    private String description;
    public Project(String id, String title, String domain, String description) {
        this.id = id;
        this.title = title;
        this.domain = domain;
        this.description = description;
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDomain() { return domain; }
    public void setDomain(String domain) { this.domain = domain; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    @Override
    public String toString() 
    {
        return title + " (" + domain + ")";
    }
}