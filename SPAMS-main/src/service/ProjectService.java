package service;
import model.*;
import exception.ProjectException;
import java.util.*;
import java.util.stream.Collectors;
public class ProjectService 
{
    private List<Student> students = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();
    private List<Guide> guides = new ArrayList<>();
    private List<ProjectAllocation> allocations = new ArrayList<>();
    public ProjectService() 
    {
        loadHardcodedData();
    }
    private void loadHardcodedData() 
    {
        String[] studentLines = 
        {
            "CSE001,Alice Johnson,8.7,AI",
            "CSE002,Bob Smith,9.1,Web",
            "CSE003,Charlie Brown,7.8,ML",
            "CSE004,Diana Prince,8.9,Cybersecurity",
            "CSE005,Evan Davis,8.2,Cloud",
            "CSE006,Frank Miller,9.3,AI",
            "CSE007,Grace Lee,7.5,Web",
            "CSE008,Henry Wilson,8.6,Blockchain",
            "CSE009,Ivy Chen,9.0,Data Science",
            "CSE010,Jack Taylor,7.9,IoT",
            "CSE011,Karen White,8.4,AI",
            "CSE012,Liam Harris,8.8,ML",
            "CSE013,Mia Clark,7.7,Web",
            "CSE014,Noah Lewis,9.2,Cybersecurity",
            "CSE015,Olivia Walker,8.1,Cloud",
            "CSE016,Paul Hall,8.5,AI",
            "CSE017,Quinn Young,7.6,Web",
            "CSE018,Ryan King,9.0,ML",
            "CSE019,Sophia Wright,8.3,Blockchain",
            "CSE020,Tom Baker,7.8,Data Science",
            "CSE021,Uma Patel,8.9,IoT",
            "CSE022,Victor Gomez,8.0,AI",
            "CSE023,Wendy Nguyen,7.9,Web",
            "CSE024,Xavier Torres,9.1,ML",
            "CSE025,Yara Kim,8.7,Cybersecurity",
            "CSE026,Zoe Adams,8.2,Cloud",
            "CSE027,Aaron Hill,7.5,AI",
            "CSE028,Bella Scott,8.6,Web",
            "CSE029,Caleb Green,9.0,Blockchain",
            "CSE030,Delia Reed,8.1,Data Science",
            "CSE031,Eric Cook,7.7,IoT",
            "CSE032,Fiona Bell,8.8,AI",
            "CSE033,George Ross,8.4,ML",
            "CSE034,Hannah Ward,7.9,Web",
            "CSE035,Ian Brooks,9.3,Cybersecurity",
            "CSE036,Jane Fox,8.0,Cloud",
            "CSE037,Kyle Gray,8.5,AI",
            "CSE038,Lily Long,7.6,Web",
            "CSE039,Mason Cole,9.1,ML",
            "CSE040,Nora Diaz,8.7,Blockchain",
            "CSE041,Owen Price,8.2,Data Science",
            "CSE042,Priya Shah,7.8,IoT",
            "CSE043,Quinn Rao,8.9,AI",
            "CSE044,Rohan Mehta,8.1,Web",
            "CSE045,Sara Khan,9.0,ML",
            "CSE046,Tara Singh,8.3,Cybersecurity",
            "CSE047,Uday Verma,7.9,Cloud",
            "CSE048,Vera Jain,8.6,AI",
            "CSE049,Will Liu,8.0,Web",
            "CSE050,Xena Wu,9.2,Blockchain",
            "CSE051,Yusuf Ali,8.4,Data Science",
            "CSE052,Zara Ahmed,7.7,IoT",
            "CSE053,Arjun Das,8.8,AI",
            "CSE054,Bindu Roy,8.1,ML",
            "CSE055,Chetan Bose,9.0,Web",
            "CSE056,Devi Nair,8.5,Cybersecurity",
            "CSE057,Esha Gupta,7.6,Cloud",
            "CSE058,Falguni Sen,8.9,AI",
            "CSE059,Ganesh Rao,8.2,Web",
            "CSE060,Hema Iyer,9.1,ML",
            "CSE061,Indra Kumar,8.0,Blockchain",
            "CSE062,Jai Prakash,7.8,Data Science",
            "CSE063,Kavya Menon,8.7,IoT",
            "CSE064,Lakshmi Devi,8.3,AI",
            "CSE065,Manish Yadav,9.0,Web",
            "CSE066,Neha Sharma,8.1,ML",
            "CSE067,Omkar Joshi,8.6,Cybersecurity",
            "CSE068,Pooja Reddy,7.9,Cloud",
            "CSE069,Rahul Desai,8.8,AI",
            "CSE070,Shreya Patel,8.4,Web"
        };
        for (String line : studentLines) {
            String[] p = line.split(",");
            addStudent(new Student(p[0], p[1], Double.parseDouble(p[2]), p[3]));
        }
        String[] guideLines = {
            "G01,Dr. A. Sharma,CSE",
            "G02,Prof. R. Kumar,CSE",
            "G03,Dr. S. Verma,CSE",
            "G04,Prof. P. Singh,CSE",
            "G05,Dr. M. Gupta,CSE",
            "G06,Dr. K. Jain,CSE",
            "G07,Prof. N. Reddy,CSE",
            "G08,Dr. V. Mehta,CSE",
            "G09,Prof. L. Yadav,CSE",
            "G10,Dr. T. Rao,CSE",
            "G11,Dr. H. Patel,CSE",
            "G12,Prof. B. Mishra,CSE",
            "G13,Dr. C. Desai,CSE",
            "G14,Prof. D. Nair,CSE",
            "G15,Dr. E. Joshi,CSE"
        };
        for (String line : guideLines) {
            String[] p = line.split(",");
            addGuide(new Guide(p[0], p[1], p[2]));
        }
        String[] projectLines = 
        {
            "P001,AI Chatbot,AI,NLP-powered conversational agent",
            "P002,Facial Recognition System,AI,Real-time face detection",
            "P003,E-Commerce Platform,Web,Full-stack online shopping",
            "P004,Intrusion Detection System,Cybersecurity,ML-based anomaly",
            "P005,Cloud Resource Dashboard,Cloud,Monitor AWS/GCP",
            "P006,Blockchain Voting System,Blockchain,Secure election",
            "P007,Smart Traffic Management,IoT,IoT sensors + AI",
            "P008,Predictive Healthcare App,Data Science,ML disease prediction",
            "P009,AR Campus Navigator,AI,Augmented reality app",
            "P010,Sentiment Analysis Tool,ML,Social media sentiment",
            "P011,Stock Price Predictor,Data Science,LSTM forecasting",
            "P012,Virtual Chemistry Lab,Web,Interactive simulation",
            "P013,Secure File Encryption System,Cybersecurity,End-to-end encryption",
            "P014,Drone Navigation System,IoT,Autonomous drone path",
            "P015,Voice Assistant for Campus,AI,Voice-controlled info",
            "P016,Personalized Recommendation Engine,ML,Netflix-style",
            "P017,Malware Behavior Analyzer,Cybersecurity,Dynamic analysis",
            "P018,Smart Parking System,IoT,Real-time parking",
            "P019,Online Examination Portal,Web,Secure exam",
            "P020,Crop Yield Prediction,Data Science,Satellite + weather",
            "P021,Fake News Detector,ML,Classify real/fake",
            "P022,Music Recommendation System,ML,Spotify-like",
            "P023,Sign Language Translator,AI,Gesture to text/speech",
            "P024,Autonomous Campus Robot,IoT,Delivery robot",
            "P025,Student Performance Analyzer,Data Science,Dropout prediction"
        };
        for (String line : projectLines) 
        {
            String[] p = line.split(",", 4);
            addProject(new Project(p[0], p[1], p[2], p.length > 3 ? p[3] : ""));
        }
    }
    public void addStudent(Student s) 
    { 
        students.add(s); 
    }
    public void addProject(Project p) 
    { 
        projects.add(p); 
    }
    public void addGuide(Guide g) 
    { 
        guides.add(g); 
    }
    public void allocateProject(Student s, Project p, Guide g) throws ProjectException 
    {
        if (allocations.stream().anyMatch(a -> a.getStudent().equals(s)))
            throw new ProjectException("Student already allocated!");
        allocations.add(new ProjectAllocation(s, p, g));
    }
    public void autoAllocateByCGPA() 
    {
        List<Student> unalloc = students.stream()
                .filter(s -> allocations.stream().noneMatch(a -> a.getStudent().equals(s)))
                .sorted((s1, s2) -> Double.compare(s2.getCgpa(), s1.getCgpa()))
                .collect(Collectors.toList());
        List<Project> availProj = projects.stream()
                .filter(p -> allocations.stream().noneMatch(a -> a.getProject().equals(p)))
                .collect(Collectors.toList());
        List<Guide> availGuide = new ArrayList<>(guides);
        Collections.shuffle(availGuide);
        int i = 0;
        for (Student s : unalloc) 
        {
            if (i >= availProj.size()) break;
            Guide g = availGuide.get(i % availGuide.size());
            try { allocateProject(s, availProj.get(i), g); }
            catch (Exception ignored) {}
            i++;
        }
    }
    public void updateMilestone(ProjectAllocation a, Milestone m) 
    {
        a.setCurrentMilestone(m);
    }
    public Map<Guide, List<ProjectAllocation>> reportByGuide() 
    {
        return allocations.stream()
                .collect(Collectors.groupingBy(ProjectAllocation::getGuide));
    }
    public List<Student> getStudents() 
    { 
        return new ArrayList<>(students); 
    }
    public List<Project> getProjects() 
    { 
        return new ArrayList<>(projects); 
    }
    public List<Guide> getGuides() 
    { 
        return new ArrayList<>(guides); 
    }
    public List<ProjectAllocation> getAllocations() 
    { 
        return new ArrayList<>(allocations); 
    }
    public Student findStudentById(String id) 
    {
        return students.stream().filter(s -> s.getId().equals(id)).findFirst().orElse(null);
    }
}