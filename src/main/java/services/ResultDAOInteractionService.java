package services;

import dao.ResultDAO;
import entity.ResultEntity;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

import java.util.List;

@Named
@ApplicationScoped
public class ResultDAOInteractionService {
    @Inject
    ResultDAO resultDAO;

    public List<ResultEntity> getPointHistory(){
        return resultDAO.getResultList();
    }

    public void saveResult(ResultEntity resultEntity){
        resultDAO.save(resultEntity);
    }

    public void clearHistory(){
        resultDAO.clearResultList();
    }
}
