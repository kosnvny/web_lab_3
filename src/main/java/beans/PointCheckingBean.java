package beans;

import entity.ResultEntity;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import services.ParserBean;
import services.PointCheckingService;
import services.ResultDAOInteractionService;

@Named("pointCheckingBean")
@ApplicationScoped
public class PointCheckingBean {
    @Inject
    ParserBean parserBean;
    @Inject
    PointCheckingService pointCheckingService;
    @Inject
    ResultDAOInteractionService resultDaoInteractionService;

    public ResultEntity checkAndCalculatePoint(String x, String y, String r, String startTime) throws RuntimeException{
        ResultEntity resultEntity = parserBean.parse(x, y, r, startTime);
        pointCheckingService.pointBelongs(resultEntity);
        resultDaoInteractionService.saveResult(resultEntity);
        return resultEntity;
    }
}
