import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

@Entity // JPA based annotation
public class UserClassHibernate {
    //JPA is kind of specification where we will only get annotations
    @Id // primary identifier of class
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto generate value
   private Long id;
   private String name;

   //no argument constructor is important cause hibernate uses reflections means it creates
    //objects before when application loads and checks how many entities are there cause
    //it needs to create table in database so it loads class before and create object in
    //memory and for this it needs default constructor
   public UserClassHibernate(){
   }
   public UserClassHibernate(String name){
       this.name=name;
   }
   public UserClassHibernate(Long id, String name){
       this.id = id;
       this.name = name;
   }

    public Long getId() {
       return id;
    }

    public void setId(Long id) {
       this.id = id;
    }

    public String getName() {
       return name;
    }

    public void setName(String name) {
       this.name = name;
    }
}
