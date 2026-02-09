import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    private static SessionFactory sessionFactory; //expensive to create so only one is created in an entire app
    static{ // block executed when class loads
        try{
            sessionFactory = new Configuration()
                    .configure("hibernate.cfg.xml")
//                    .addAnnotatedClass(UserClassHibernate.class) // hibernate knows which classes to load
                    .buildSessionFactory();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    public static Session getSession(){
//        return sessionFactory.getCurrentSession();
        return sessionFactory.openSession();
    }
    public static void closeSession(){
        sessionFactory.close();
    }
}
