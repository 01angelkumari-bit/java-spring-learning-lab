package life_cycle_method_byAnnotations;
import javax.annotation.*;
public class Study {
    private String subject;

    public Study() {
        super();
    }

    @Override
    public String toString() {
        return "Study{" +
                "subject='" + subject + '\'' +
                '}';
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }
    @PostConstruct
    public void init(){
        System.out.println("starting method initalization of life cycle");
    }
    @PreDestroy
    public void destroy(){
        System.out.println("ending obj...destrying the life of obj");
    }
}
