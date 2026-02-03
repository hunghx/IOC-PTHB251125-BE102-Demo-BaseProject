package ra.edu.bussiness.impl;

import ra.edu.bussiness.IStudentService;
import ra.edu.model.Student;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StudentServiceImpl implements IStudentService {
    private List<Student> students = new ArrayList<>();

    public StudentServiceImpl() {
        students.add(new Student("SV001","Nguyen Van A","anv@gmail.com","098932823"));
        students.add(new Student("SV002","Lê Van Tám","lnv@gmail.com","098435823"));
        students.add(new Student("SV003","An Van Dung","bnv@gmail.com","435632823"));
        students.add(new Student("SV004","Dương Văn Nam","xnv@gmail.com","045632823"));
    }

    @Override
    public void add(Student student) {
        students.add(student);
    }

    @Override
    public void update(Student student, String id) {
        //
        int index = students.indexOf(findById(id));
        students.set(index, student);
    }

    @Override
    public void delete(String id) {
        Student s = findById(id);
        if(s!=null){
            students.remove(s);
        }
    }

    @Override
    public Student findById(String id) {
        for (Student student : students) {
            if (student.getId().equals(id)) {
                return student;
            }
        }
        return null;
    }

    @Override
    public List<Student> findAll() {
        return students;
    }

    @Override
    public void sort() {
        // sắp xếp theo tên a - Z
        Collections.sort(students, (o1, o2) -> o1.getName().compareTo(o2.getName()));
    }

    @Override
    public List<Student> findByName(String name) {
        List<Student> searchedStudents = new ArrayList<>();
        for (Student student : students) {
            if(student.getName().toLowerCase().contains(name.toLowerCase())){
                searchedStudents.add(student);
            }
        }
        return searchedStudents;
    }
}
