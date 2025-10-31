package ui;
import model.*;
import service.ProjectService;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.*;
import java.util.List;
public class SPAMSApp extends JFrame 
{
    private ProjectService service;
    private JTabbedPane tabs;
    private DefaultTableModel studentModel, projectModel, guideModel, allocModel;
    private JTable studentTable, projectTable, guideTable, allocTable;
    private boolean darkMode = false;
    private Color bgLight = new Color(245, 247, 250);
    private Color bgDark  = new Color(30, 30, 30);
    private Color panelLight = Color.WHITE;
    private Color panelDark  = new Color(45, 45, 45);
    private Color accent = new Color(41, 128, 185);
    public SPAMSApp() 
    {
        service = new ProjectService(); 
        setTitle("SPAMS - Student Project Allocation System");
        setSize(1200, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setupUI();
        setVisible(true);
    }
    private void setupUI() 
    {
        setLayout(new BorderLayout());
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(accent);
        top.setBorder(new EmptyBorder(10, 15, 10, 15));
        JLabel title = new JLabel("SPAMS", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        top.add(title, BorderLayout.CENTER);
        JButton dark = new JButton("Dark Mode");
        dark.setForeground(Color.WHITE);
        dark.setBackground(new Color(52, 152, 219));
        dark.setBorderPainted(false);
        dark.addActionListener(e -> toggleTheme());
        top.add(dark, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);
        tabs = new JTabbedPane();
        tabs.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        add(tabs, BorderLayout.CENTER);
        createStudentsTab();
        createProjectsTab();
        createGuidesTab();
        createAllocationTab();
        createReportsTab();
    }
    private void toggleTheme() 
    {
        darkMode = !darkMode;
        applyTheme();
        SwingUtilities.updateComponentTreeUI(this);
    }
    private void applyTheme() 
    {
        Color bg = darkMode ? bgDark : bgLight;
        Color panel = darkMode ? panelDark : panelLight;
        getContentPane().setBackground(bg);
        for (Component c : getContentPane().getComponents()) 
        {
            c.setBackground(bg);
            c.setForeground(Color.BLACK);
            if (c instanceof JPanel) recurseTheme((JPanel) c, bg, panel);
        }
        for (JTable t : Arrays.asList(studentTable, projectTable, guideTable, allocTable)) 
        {
            if (t != null) 
            {
                t.setForeground(Color.BLACK);
                t.setBackground(panel);
                t.getTableHeader().setForeground(Color.BLACK);
                t.getTableHeader().setBackground(panel);
            }
        }
    }
    private void recurseTheme(JPanel p, Color bg, Color panel) 
    {
        p.setBackground(panel);
        for (Component c : p.getComponents()) 
        {
            c.setForeground(Color.BLACK);
            c.setBackground(panel);
            if (c instanceof JPanel) recurseTheme((JPanel) c, bg, panel);
            if (c instanceof JTable) 
            {
                JTable t = (JTable) c;
                t.setForeground(Color.BLACK);
                t.setBackground(panel);
                t.getTableHeader().setForeground(Color.BLACK);
                t.getTableHeader().setBackground(panel);
            }
            if (c instanceof JTextField || c instanceof JTextArea) 
            {
                c.setForeground(Color.BLACK);
                c.setBackground(Color.WHITE);
            }
        }
    }
    private void createStudentsTab() 
    {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));
        String[] cols = {"ID", "Name", "CGPA", "Interest"};
        studentModel = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) 
            { 
                return false; 
            }
        };
        studentTable = new JTable(studentModel);
        studentTable.setRowHeight(28);
        studentTable.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        studentTable.setForeground(Color.BLACK);
        studentTable.getTableHeader().setForeground(Color.BLACK);
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(studentModel);
        studentTable.setRowSorter(sorter);
        JTextField search = new JTextField(25);
        search.setForeground(Color.BLACK);
        search.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent e) {
                sorter.setRowFilter(RowFilter.regexFilter("(?i)" + search.getText()));
            }
        });
        JPanel topBar = new JPanel();
        topBar.add(new JLabel("Search:"));
        topBar.add(search);
        panel.add(topBar, BorderLayout.NORTH);
        panel.add(new JScrollPane(studentTable), BorderLayout.CENTER);
        tabs.addTab("Students (70)", panel);
        refreshStudents();
    }
    private void refreshStudents() 
    {
        studentModel.setRowCount(0);
        for (Student s : service.getStudents()) 
        {
            studentModel.addRow(new Object[]{
                s.getId(),
                s.getName(),
                String.format("%.2f", s.getCgpa()),
                s.getInterestDomain()
            });
        }
    }
    private void createProjectsTab() 
    {
        JPanel panel = new JPanel(new BorderLayout());
        String[] cols = {"ID", "Title", "Domain"};
        projectModel = new DefaultTableModel(cols, 0) { @Override public boolean isCellEditable(int r, int c) { return false; } };
        projectTable = new JTable(projectModel);
        projectTable.setRowHeight(28);
        projectTable.setForeground(Color.BLACK);
        projectTable.getTableHeader().setForeground(Color.BLACK);
        panel.add(new JScrollPane(projectTable), BorderLayout.CENTER);
        tabs.addTab("Projects", panel);
        refreshProjects();
    }
    private void refreshProjects() 
    {
        projectModel.setRowCount(0);
        for (Project p : service.getProjects()) 
        {
            projectModel.addRow(new Object[]{p.getId(), p.getTitle(), p.getDomain()});
        }
    }
    private void createGuidesTab() 
    {
        JPanel panel = new JPanel(new BorderLayout());
        String[] cols = {"ID", "Name", "Dept"};
        guideModel = new DefaultTableModel(cols, 0) { @Override public boolean isCellEditable(int r, int c) { return false; } };
        guideTable = new JTable(guideModel);
        guideTable.setRowHeight(28);
        guideTable.setForeground(Color.BLACK);
        guideTable.getTableHeader().setForeground(Color.BLACK);
        panel.add(new JScrollPane(guideTable), BorderLayout.CENTER);
        tabs.addTab("Guides (15)", panel);
        refreshGuides();
    }
    private void refreshGuides() 
    {
        guideModel.setRowCount(0);
        for (Guide g : service.getGuides()) 
        {
            guideModel.addRow(new Object[]{g.getId(), g.getName(), g.getDepartment()});
        }
    }
    private void createAllocationTab() 
    {
        JPanel panel = new JPanel(new BorderLayout());
        String[] cols = {"Student", "Project", "Guide", "Milestone", "Status", "Progress"};
        allocModel = new DefaultTableModel(cols, 0) { @Override public boolean isCellEditable(int r, int c) { return false; } };
        allocTable = new JTable(allocModel);
        allocTable.setRowHeight(32);
        allocTable.setForeground(Color.BLACK);
        allocTable.getTableHeader().setForeground(Color.BLACK);
        allocTable.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && allocTable.getSelectedRow() >= 0) {
                    ProjectAllocation a = service.getAllocations().get(allocTable.getSelectedRow());
                    updateMilestone(a);
                }
            }
        });
        JPanel btns = new JPanel();
        JButton auto = new JButton("Auto Allocate (CGPA)");
        auto.addActionListener(e -> 
        {
            service.autoAllocateByCGPA();
            refreshAllocations();
            JOptionPane.showMessageDialog(this, "Allocation complete!", "Success", JOptionPane.INFORMATION_MESSAGE);
        });
        btns.add(auto);
        panel.add(new JScrollPane(allocTable), BorderLayout.CENTER);
        panel.add(btns, BorderLayout.SOUTH);
        tabs.addTab("Allocations", panel);
        refreshAllocations();
    }
    private void updateMilestone(ProjectAllocation a) 
    {
        Milestone[] m = Milestone.values();
        int next = (a.getCurrentMilestone().ordinal() + 1) % m.length;
        service.updateMilestone(a, m[next]);
        refreshAllocations();
    }
    private void refreshAllocations() 
    {
        allocModel.setRowCount(0);
        for (ProjectAllocation a : service.getAllocations()) {
            int prog = (a.getCurrentMilestone().ordinal() + 1) * 25;
            JProgressBar bar = new JProgressBar(0, 100);
            bar.setValue(prog);
            bar.setStringPainted(true);
            bar.setForeground(Color.BLACK);
            allocModel.addRow(new Object[]{
                a.getStudent().getName(),
                a.getProject().getTitle(),
                a.getGuide().getName(),
                a.getCurrentMilestone(),
                a.getStatus(),
                bar
            });
        }
    }
    private void createReportsTab() 
    {
        JPanel panel = new JPanel(new BorderLayout());
        JTextArea report = new JTextArea();
        report.setEditable(false);
        report.setFont(new Font("Consolas", Font.PLAIN, 14));
        report.setForeground(Color.BLACK);
        report.setBackground(Color.WHITE);
        panel.add(new JScrollPane(report), BorderLayout.CENTER);
        JButton show = new JButton("Show Guide Report");
        show.addActionListener(e -> showGuideReport(report));
        JPanel btns = new JPanel();
        btns.add(show);
        panel.add(btns, BorderLayout.SOUTH);
        tabs.addTab("Reports", panel);
    }
    private void showGuideReport(JTextArea area) 
    {
        StringBuilder sb = new StringBuilder("=== Projects by Guide ===\n\n");
        for (Map.Entry<Guide, List<ProjectAllocation>> e : service.reportByGuide().entrySet()) 
        {
            sb.append(e.getKey().getName()).append(":\n");
            for (ProjectAllocation a : e.getValue())
            {
                sb.append("  - ").append(a.getStudent().getName())
                  .append(" → ").append(a.getProject().getTitle())
                  .append(" [").append(a.getCurrentMilestone()).append("]\n");
            }
            sb.append("\n");
        }
        area.setText(sb.toString());
    }
    public static void main(String[] args) 
    {
        try 
        {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(SPAMSApp::new);
    }
}