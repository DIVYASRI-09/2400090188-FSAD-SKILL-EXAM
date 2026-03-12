package com.klef.fsad.exam;
import org.hibernate.*;
import org.hibernate.query.Query;
import org.hibernate.cfg.Configuration;

public class ClientDemo {
 public static void main(String[] args) {

  Session s = new Configuration()
  .configure()
  .addAnnotatedClass(Service.class)
  .buildSessionFactory()
  .openSession();

  Transaction t = s.beginTransaction();

  Service ser = new Service();
  ser.id=2;
  ser.name="Repair";
  ser.status="Active";
  ser.date="12-03-2026";

  s.save(ser);

  Query q = s.createQuery("update Service set name=:n,status=:s where id=:i");
  q.setParameter("n","Cleaning");
  q.setParameter("s","Done");
  q.setParameter("i",1);

  q.executeUpdate();

  t.commit();
  s.close();
 }
}