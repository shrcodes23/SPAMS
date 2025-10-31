package model;
import java.util.Objects;
public class Student 
{
    private String id;
    private String name;
    private double cgpa;
    private String interestDomain;
    public Student(String id, String name, double cgpa, String interestDomain) {
        this.id = id;
        this.name = name;
        this.cgpa = cgpa;
        this.interestDomain = interestDomain;
    }
    public String getId() 
    { 
        return id; 
    }
    public void setId(String id) 
    { 
        this.id = id; 
    }
    public String getName() 
    { 
        return name; 
    }
    public void setName(String name) 
    { 
        this.name = name; 
    }
    public double getCgpa() 
    { 
        return cgpa; 
    }
    public void setCgpa(double cgpa) 
    { 
        this.cgpa = cgpa; 
    }
    public String getInterestDomain() 
    { 
        return interestDomain; 
    }
    public void setInterestDomain(String interestDomain) 
    { 
        this.interestDomain = interestDomain; 
    }
    @Override
    public String toString() 
    {
        return "Student{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", cgpa=" + cgpa +
                ", domain='" + interestDomain + '\'' +
                '}';
    }
    @Override
    public boolean equals(Object o) 
    {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        Student student = (Student) o;
        return id.equals(student.id);
    }
    @Override
    public int hashCode() 
    {
        return Objects.hash(id);
    }
}