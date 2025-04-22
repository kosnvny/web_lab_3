package dao;

import entity.ResultEntity;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import java.time.ZonedDateTime;
import java.util.List;

@Named
@ApplicationScoped
public class ResultDAO {
    @PersistenceContext
    private EntityManager entityManager;

    public ResultDAO() {
    }

    /**
     * Метод сохранения результата в бд. Кроме того, настраивает время выполнения запроса
     * @param resultEntity
     */
    //@Transactional для hibernate (либо аннотация, либо транзакции)
    public void save(ResultEntity resultEntity) {
        //EntityTransaction transaction = entityManager.getTransaction();
        try {
            // transaction.begin();
            ZonedDateTime now = ZonedDateTime.now();
            ZonedDateTime start = resultEntity.getStartTime();
            long execTime = Math.abs(now.getNano() - start.getNano());
            resultEntity.setExecTime(execTime);
            entityManager.persist(resultEntity);
            // transaction.commit();
        } catch (Exception e) {
            /*if (transaction.isActive()) {
                transaction.rollback();  // откатываем изменения в случае ошибки
            }*/
            throw new RuntimeException("[ERROR ON SAVING]: " + e.getMessage(), e);
        }
    }

    //@Transactional для hibernate (либо аннотация, либо транзакции)
    public List<ResultEntity> getResultList() {
        //EntityTransaction transaction = entityManager.getTransaction();
        try {
            // transaction.begin();
            List<ResultEntity> resultEntity = entityManager.createQuery("SELECT r FROM ResultEntity r", ResultEntity.class).getResultList();
            // transaction.commit();
            return resultEntity;
        } catch (Exception e) {
            /*if (transaction.isActive()) {
                transaction.rollback();  // откатываем изменения в случае ошибки
            }*/
            throw new RuntimeException("[ERROR ON DATA UPLOAD]: " + e.getMessage(), e);
        }
    }

    //@Transactional для hibernate (либо аннотация, либо транзакции)
    public void clearResultList() {
        //EntityTransaction transaction = entityManager.getTransaction();
        try {
            // transaction.begin();
            entityManager.createQuery("DELETE FROM ResultEntity").executeUpdate();
            // transaction.commit();
        } catch (Exception e) {
            /*if (transaction.isActive()) {
                transaction.rollback();  // откатываем изменения в случае ошибки
            }*/
            throw new RuntimeException("[ERROR ON DATA CLEAR]: " + e.getMessage(), e);
        }
    }
}
