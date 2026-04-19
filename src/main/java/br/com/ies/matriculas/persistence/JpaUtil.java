package br.com.ies.matriculas.persistence;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public final class JpaUtil {

  private static final EntityManagerFactory FACTORY = Persistence.createEntityManagerFactory("matriculas");

  private JpaUtil() {}

  public static EntityManager newEntityManager() {
    return FACTORY.createEntityManager();
  }

  public static void shutdown() {
    FACTORY.close();
  }
}
