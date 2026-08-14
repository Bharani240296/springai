package manytomany;

import javax.persistence.*;

@Entity
public class Courses {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cid;
    @Column(name = "couse_name",nullable = false)
    private String cname;
    private int duration;

    public int getCid() {
        return cid;
    }

//    public void setCid(int cid) {
//        this.cid = cid;
//    }

    public String getCname() {
        return cname;
    }

    public void setCname(String cname) {
        this.cname = cname;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }
}
