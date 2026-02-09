import org.hibernate.Session;

public class HibernateDemoMain {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSession();
        try{
            //we don't need to pass "id" value if we are using Generated value annotation
            //in entity of UserClassHibernate as it auto generated it
            //and in that case constructor with single parameter will be called
            UserClassHibernate user = new UserClassHibernate(1L,"Alice");
            session.beginTransaction();
            session.persist(user); // save(user) // saves the user as row
            session.getTransaction().commit();
            System.out.println("User Saved:"+user.getId());
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            HibernateUtil.closeSession();
        }
    }
}

/* What problems does hibernate solve in comparison to jdbc
-> removes boilerplate code
-> queries auto generate and obj are auto mapped to db tables since hibernate is an ORM

What is the role of a session and a session factory?
-> session fac - 1 per app - to create session and hold db configs.
-> session - connection established with db. used in CRUD and transactions

Why is there need for a no arg constructor in an entity?
-> cauz hibernate uses reflections.
-> hibernate creates an obj before when application loads - checks how many entities are there cauz
   it needs to create table in database so it loads class before and create object in memory -
   for this it needs default constructor

Diff b/w jpa and hibernate?
-> JPA - it's a package, just specifications so it only gives annotation like @Entity to specify things
-> hibernate - actually views these annotations and implements them
-> Hibernate is the implementation of JPA that provides ORM functionality
* */