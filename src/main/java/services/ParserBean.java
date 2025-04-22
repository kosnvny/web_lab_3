package services;

import entity.ResultEntity;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Named;

import java.time.ZonedDateTime;

@Named
@ApplicationScoped
public class ParserBean {
    public ResultEntity parse(String x, String y, String r, String startTime) throws IllegalArgumentException {
        try{
            double xParsed = Double.parseDouble(x);
            double yParsed = Double.parseDouble(y);
            double rParsed = Double.parseDouble(r);
            ZonedDateTime startTimeParsed = ZonedDateTime.parse(startTime);
            return new ResultEntity(xParsed, yParsed, rParsed, startTimeParsed);
        }catch(NumberFormatException e){
            throw new IllegalArgumentException("[PARSE ERROR]: x, y, r must be float values!");
        }
    }
}
