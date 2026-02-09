import jakarta.persistence.EntityManager;

public class JPADemoMain {
    public static void main(String[] args) {
        EntityManager em = JPAUtil.getEntityManager();
        try{
            //we don't need to pass "id" value if we are using Generated value annotation in entity of UserClassHibernate as it auto generated it
            //in that case constructor with single parameter will be called
            UserClassHibernate user = new UserClassHibernate(1L,"Alice");
            em.getTransaction().begin();
            em.persist(user);
            em.getTransaction().commit();
            System.out.println("User Saved:"+user.getId());
        }catch(Exception e){
            e.printStackTrace();
        }finally{
            em.close();
            JPAUtil.close();
        }
    }
}

/* Entity Manager - Interface defined in JPA describes how entities should be saved, deleted, updated, read, db ops, trnx
Hibernate implements it.

Diff b/w Entity Manager and Session
-> EM is provided by JPA
-> Session directly uses Hibernate
-> Both use hibernate but EM uses it through JPA Interface

Then why use JPA? Why not hibernate directly?
-> Like Hibernate there r multiple ORM in market. JPA is std. to use ORMs. All ORMs must implement JPA.
   Switching is easy this way as it supports LOOSE COUPLING
* */