package edu.upc.dsa.models;

public class Suitcase {

    String id;
    String idUser;
    String flightId;

    public Suitcase(){}

    public Suitcase(String idUser, String flightId) {
        this.idUser = idUser;
        this.flightId = flightId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getIdUser() {
        return idUser;
    }

    public void setIdUser(String idUser) {
        this.idUser = idUser;
    }

    public String getFlightId() {
        return flightId;
    }

    public void setFlightId(String flightId) {
        this.flightId = flightId;
    }

}
