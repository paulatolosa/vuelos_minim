package edu.upc.dsa;

import edu.upc.dsa.models.Suitcase;

import java.util.List;

public interface SystemManager {

    public void addPlane(String id, String model, String company);
    public void addFlight(String idFlight, float timeArr, float timeDep, String idPlane, String origin, String destination );
    public void addLuggageFromUser(String idUser,String idFlight);
    public  List<Suitcase> facturedluggage(String idFlight);

    //meotodes per facilitar el test
    public void addUser(String idUser);
    public void clear();

    //metodes pel REST API
    public int usersSize();


}
