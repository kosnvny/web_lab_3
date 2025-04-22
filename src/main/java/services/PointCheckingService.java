package services;

import entity.ResultEntity;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;

// TODO переделать под варик

@Named
@ApplicationScoped
public class PointCheckingService {
    public void pointBelongs(ResultEntity resultEntity) {
        double x = resultEntity.getX();
        double y = resultEntity.getY();
        double r = resultEntity.getR();
        if (x >= 0) {
            if (y > 0) resultEntity.setHitIt(false);
            else resultEntity.setHitIt(x*x+y*y<=r*r/4);
        } else {
            if (y > 0) {
                resultEntity.setHitIt(y <= x + r/2);
            } else {
                resultEntity.setHitIt(x*y<=r*r/2);
            }
        }
    }
}
