package manytomany;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="student_schema")
public class Students {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY, generator = "studentid")
    @SequenceGenerator(name = "studentid",initialValue = 101,allocationSize = 5)
    private int sid;
    private String sname;
    private long phono;

    @ManyToMany
    List<Courses> coursesList=new ArrayList<>();
    public int getSid() {
        return sid;
    }

//    public void setSid(int sid) {
//        this.sid = sid;
//    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public long getPhono() {
        return phono;
    }

    public void setPhono(long phono) {
        this.phono = phono;
    }

    public List<Courses> getCoursesList() {
        return coursesList;
    }

    public void setCoursesList(List<Courses> coursesList) {
        this.coursesList = coursesList;
    }
}
