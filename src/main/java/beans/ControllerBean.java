package beans;

import entity.ResultEntity;
import jakarta.annotation.ManagedBean;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import services.ResultDAOInteractionService;

import java.io.Serializable;
import java.util.List;

// https://github.com/tinunadno/web3_backend

// TODO переделать аннотацию scoped

@Named("bean")
@ApplicationScoped
@ManagedBean
public class ControllerBean implements Serializable {
    @Inject
    ResultDAOInteractionService resultDaoInteractionService;

    @Inject
    PointCheckingBean pointCheckingBean;

    String xCoord;
    String yCoord;
    String radius;
    String startTime;

    /**
     * Метод выполняющий запрос
     * @throws RuntimeException
     */

    public void completeRequest() throws RuntimeException {
        resultDaoInteractionService.saveResult(pointCheckingBean.checkAndCalculatePoint(xCoord, yCoord, radius, startTime));
    }

    /**
     * Метод для возвращения всех предыдущих результатов из бд
     * @return List<ResultEntity>
     * @throws RuntimeException
     */

    public List<ResultEntity> results() throws RuntimeException {
        return resultDaoInteractionService.getPointHistory();
    }

    /**
     * Метод удаляющий все предыдущие результаты
     * @throws RuntimeException
     */

    public void deleteResults() throws RuntimeException {
        resultDaoInteractionService.clearHistory();
    }
}
