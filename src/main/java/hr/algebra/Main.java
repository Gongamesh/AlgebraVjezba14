package hr.algebra;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("food");
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();

        Meal spagete = new Meal("Spagete");
        Ingredient tijesto = new Ingredient("Tiijesto", spagete);
        Ingredient rajcica = new Ingredient();
        rajcica.setMeal(spagete);
        rajcica.setName("Rajcica");
        spagete.getIngredients().add(tijesto);
        spagete.getIngredients().add(rajcica);
        em.persist(spagete);

        tx.commit();

        List<Meal> meals = em.createQuery("SELECT m FROM Meal m", Meal.class).getResultList();

        for(Meal meal : meals) {
            System.out.println("Naziv jela: " + meal.getName());
            for (Ingredient ingredient : meal.getIngredients()) {
                System.out.println("Ime zacina: " + ingredient.getName());
            }
        }

        em.close();
        emf.close();
    }
}
