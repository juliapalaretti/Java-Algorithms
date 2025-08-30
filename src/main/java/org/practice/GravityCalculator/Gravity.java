package org.practice.GravityCalculator;

public class Gravity {
    private Double time;
    private Double velocity;
    private Double initialPosition;

    public Gravity(Double time, Double velocity, Double initialPosition){
        this.time = time;
        this.velocity = velocity;
        this.initialPosition = initialPosition;
    }

    public double computeFinalPosition(){
        return (0.5 * (-9.81) * Math.pow(this.time, 2) + (this.velocity * this.time) + this.initialPosition);
    }

    public Double getTime() {
        return time;
    }

    public Double getVelocity() {
        return velocity;
    }

    public Double getInitialPosition() {
        return initialPosition;
    }

    public void setTime(Double time) {
        this.time = time;
    }

    public void setVelocity(Double velocity) {
        this.velocity = velocity;
    }

    public void setInitialPosition(Double initialPosition) {
        this.initialPosition = initialPosition;
    }
}

