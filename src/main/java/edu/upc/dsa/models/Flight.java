package edu.upc.dsa.models;

import java.util.Stack;

public class Flight {

    String id;
    String origin;
    String destination;
    float timeDep;
    float timeArr;
    Plane plane;
    Stack<Suitcase> suitcases;

    public Flight(){}

    public Flight(String id, String origin, String destination, float timeDep, float timeArr) {
        this.id = id;
        this.origin = origin;
        this.destination = destination;
        this.timeDep = timeDep;
        this.timeArr = timeArr;
        this.plane = plane;
        this.suitcases = new Stack<>();
    }

    public void addSuitcase(Suitcase suitcase){
        suitcases.push(suitcase);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public float getTimeDep() {
        return timeDep;
    }

    public void setTimeDep(float timeDep) {
        this.timeDep = timeDep;
    }

    public float getTimeArr() {
        return timeArr;
    }

    public void setTimeArr(float timeArr) {
        this.timeArr = timeArr;
    }

    public Plane getPlane() {
        return plane;
    }

    public void setPlane(Plane plane) {
        this.plane = plane;
    }

    public Stack<Suitcase> getSuitcases() {
        return suitcases;
    }

    public void setSuitcases(Stack<Suitcase> suitcases) {
        this.suitcases = suitcases;
    }


}