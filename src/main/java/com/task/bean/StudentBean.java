package com.task.bean;

import com.task.dao.StudentDAO;
import com.task.model.Student;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import java.io.Serializable;
import java.util.*;

@ManagedBean(name = "studentBean")
@ViewScoped
public class StudentBean implements Serializable {

    private Student student = new Student();
    private List<Student> students;
    private List<String> classList;
    private Map<String, List<String>> subjectsMap;
    private List<String> subjectList;

    private Student selectedStudent;

    private StudentDAO dao = new StudentDAO();


    @PostConstruct
    public void init() {
        try {
            classList = Arrays.asList("Science", "Management", "Humanities");

            subjectsMap = new HashMap<>();
            subjectsMap.put("Science", Arrays.asList("Physics", "Chemistry", "Biology"));
            subjectsMap.put("Management", Arrays.asList("Economics", "Accounting", "Business"));
            subjectsMap.put("Humanities", Arrays.asList("History", "Sociology", "Psychology"));
            loadStudents();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onClassChange() {
        if (student.getStudentClass() != null) {
            subjectList = subjectsMap.get(student.getStudentClass());
        } else {
            subjectList = new ArrayList<>();
        }
    }


    public void save() {
        dao.save(student);
        student = new Student();
        subjectList = new ArrayList<>();
        loadStudents();
    }

    public void delete(Student s) {
        dao.delete(s);
        loadStudents();
    }

    public void edit(Student s) {
        selectedStudent = s;
        subjectList = subjectsMap.get(selectedStudent.getStudentClass());
    }

    public void update() {
        dao.update(selectedStudent);
        selectedStudent = null;
        loadStudents();
    }

    public void loadStudents() {
        students = dao.getAll();
    }

    private List<String> editSubjectList = new ArrayList<>();

    public List<String> getEditSubjectList() {
        return editSubjectList;
    }

    public void onEditClassChange() {
        if (selectedStudent != null && selectedStudent.getStudentClass() != null) {
            switch (selectedStudent.getStudentClass()) {
                case "Science":
                    editSubjectList = Arrays.asList("Physics", "Biology", "Chemistry");
                    break;
                case "Management":
                    editSubjectList = Arrays.asList("Accounts", "Economics", "Business");
                    break;
                case "Humanities":
                    editSubjectList = Arrays.asList("Sociology", "Psychology", "Literature");
                    break;
                default:
                    editSubjectList = new ArrayList<>();
            }
        } else {
            editSubjectList = new ArrayList<>();
        }
    }


    // Getters and Setters

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public List<Student> getStudents() { return students; }

    public List<String> getClassList() { return classList; }

    public List<String> getSubjectList() { return subjectList; }

    public Student getSelectedStudent() { return selectedStudent; }
    public void setSelectedStudent(Student selectedStudent) {
        this.selectedStudent = selectedStudent; }
}