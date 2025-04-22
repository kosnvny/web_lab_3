package entity;


import jakarta.persistence.*;

import java.time.ZonedDateTime;

//TODO here you probably need to add some stuff like execution time and etc. (according to assigment option)
//and also add their generation to org.web3_backend.entity.PointCheckingService (this must be easy)
@Entity
@Table(name = "resultentity")
public class ResultEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private Double x;

    @Column
    private Double y;

    @Column
    private Double r;

    @Column
    private boolean hitIt;

    @Column
    private ZonedDateTime startTime;

    @Column
    private long execTime;

    public ResultEntity() {}

    public ResultEntity(Double x, Double y, Double r, ZonedDateTime startTime) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.startTime = startTime;
    }

    public ResultEntity(Double x, Double y, Double r, boolean hitIt, ZonedDateTime startTime) {
        this.x = x;
        this.y = y;
        this.r = r;
        this.hitIt = hitIt;
        this.startTime = startTime;
    }

    public Double getX() {
        return x;
    }

    public void setX(Double x) {
        this.x = x;
    }

    public Double getY() {
        return y;
    }

    public void setY(Double y) {
        this.y = y;
    }

    public Double getR() {
        return r;
    }

    public void setR(Double r) {
        this.r = r;
    }

    public boolean isHitIt() {
        return hitIt;
    }

    public void setHitIt(boolean hitIt) {
        this.hitIt = hitIt;
    }

    public ZonedDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(ZonedDateTime startTime) {
        this.startTime = startTime;
    }

    public long getExecTime() {
        return execTime;
    }

    public void setExecTime(long execTime) {
        this.execTime = execTime;
    }
}
