package edu.upc.dsa;

import edu.upc.dsa.exceptions.AvioNoExisteixException;
import edu.upc.dsa.exceptions.FlightNoExisteixException;
import edu.upc.dsa.exceptions.MateixIdiParamatresException;
import edu.upc.dsa.exceptions.UserNoExisteixException;
import edu.upc.dsa.models.*;
import org.apache.log4j.Logger;
import java.util.*;

public class SystemManagerImpl implements SystemManager {

    private static SystemManagerImpl instance;
    final static Logger logger = Logger.getLogger(SystemManagerImpl.class);

    Map<String, Plane> planes;
    Map<String, Flight> flights;
    Map<String, User> users;

    private SystemManagerImpl() {
        this.planes = new HashMap<>();
        this.flights = new HashMap<>();
        this.users = new HashMap<>();
    }

    public static SystemManagerImpl getInstance() {
        if (instance == null) {
            instance = new SystemManagerImpl();
        }
        return instance;
    }

    @Override
    public void addPlane(String id, String model, String company) {
        logger.info("Inici addPlane(id=" + id + ", model=" + model + ", company=" + company + ")");

        try{
            if(planes.containsKey(id)) {
                Plane plane = planes.get(id);
                if(plane.getModel().equals(model) && plane.getCompany().equals(company)) {
                    logger.error("No pots assignar mateixa companyia i model per un avió ja existent ");
                    throw new MateixIdiParamatresException("l'avió amb ID="+id+" ja té associats aquests parametres");
                }
                else{
                    plane.setModel(model);
                    plane.setCompany(company);
                    logger.info("Avió amb ID="+id+" actualitzat");
                }
            }
            else {
                Plane plane = new Plane(id, model, company);
                this.planes.put(id, plane);
                logger.info("Avió amb ID="+plane.getId()+" afegit ");
            }
        }
        catch(MateixIdiParamatresException ex){
            logger.error("Exepció: Id amb mateix paràmetres");
        }
    }


    @Override
    public void addFlight(String idFlight, float timeArr, float timeDep, String idPlane, String origin, String destination) {
        logger.info("Inici addFlight(idFlight=" + idFlight + ", idPlane=" + idPlane + ")");
        try{
            // avió no existeix (id intexistent)
            if(!planes.containsKey(idPlane)) {
                logger.error("No existeix avio amb ID="+idPlane+", no es pot crear el vol");
                throw new AvioNoExisteixException("l'avió amb ID="+idPlane+" no existeix");
            }
            else{
                // vol ja existeix (mateixos paramaetres)
                if(flights.containsKey(idFlight)) {
                    Flight flight = flights.get(idFlight);
                    if(flight.getTimeArr()==timeArr && flight.getTimeDep()==timeDep && flight.getPlane().getId().equals(idPlane) && flight.getOrigin().equals(origin) && flight.getDestination().equals(destination)) {
                        logger.error("No pots assignar mateixos parametres de vol a un vol ja existent");
                        throw new MateixIdiParamatresException("El vol amb ID="+idFlight+" ja té associats aquests parametres");
                    }
                    else{
                        flight.setTimeArr(timeArr);
                        flight.setTimeDep(timeDep);
                        flight.setPlane(planes.get(idPlane));
                        flight.setOrigin(origin);
                        flight.setDestination(destination);
                        logger.info("Vol amb ID="+idFlight+" actualitzat");
                    }
                }
                else{
                    Plane plane=planes.get(idPlane);
                    Flight flight = new Flight(idFlight, origin, destination, timeDep, timeArr);
                    this.flights.put(idFlight, flight);
                    logger.info("Vol amb ID="+flight.getId()+" afegit");
                }
            }
        }
        catch(AvioNoExisteixException| MateixIdiParamatresException ex){
            logger.error("Exepció: No existeix avió o ID amb mateix parametres");
        }
    }


    @Override
    public void addLuggageFromUser(String idUser, String idFlight) {
        logger.info("Inici addLuggageFromUser(user=" + idUser + ", flight=" + idFlight + ")");

        try{
            if(!users.containsKey(idUser)){
                logger.error("No existeix usuari amb ID="+idUser+", no es pot afegir la maleta");
                throw new UserNoExisteixException("l'usuari amb ID="+idUser+" no existeix");
            }
            else{
                if(!flights.containsKey(idFlight)) {
                    logger.error("El vol amb ID="+idFlight+" no existeix");
                    throw new FlightNoExisteixException("El vol amb ID="+idFlight+" no existeix");
                }
                else{
                    Flight flight = flights.get(idFlight);
                    Suitcase suitcase=new Suitcase(idUser,idFlight);
                    flight.addSuitcase(suitcase);

                    logger.info("Maleta afegida correctament al vol " + idFlight);
                }
            }
        }
        catch (UserNoExisteixException|FlightNoExisteixException ex){
            logger.error("Excepció: No existeix ususari o no existeix vol");
        }
    }


    @Override
    public List<Suitcase> facturedluggage(String idFlight) {
        logger.info("Inici facturedluggage(flight=" + idFlight + ")");

        try{
            if(!flights.containsKey(idFlight)) {
                logger.error("El vol amb ID="+idFlight+" no existeix");
                throw new FlightNoExisteixException("El vol amb ID="+idFlight+" no existeix");
            }
            else{
                Flight flight = flights.get(idFlight);
                Stack<Suitcase> maletasStack = flight.getSuitcases();
                List<Suitcase> maletasList = new ArrayList<>();
                Stack<Suitcase> tempStack = new Stack<>();
                tempStack.addAll(maletasStack);
                while (!tempStack.isEmpty()) {
                    maletasList.add(tempStack.pop());
                }
                logger.info("Maletas facturadas: " + maletasList.size());
                return maletasList;
            }
        }
        catch(FlightNoExisteixException ex){
            logger.error("Exepció: No existeix el vol");
            return null;
        }
    }

    // metodes per facilitar el test:
    public void addUser(String idUser) {
        logger.info("Afegint usuari amb id=" + idUser);
        this.users.put(idUser, new User(idUser));
    }
    public void clear() {
        this.planes.clear();
        this.flights.clear();
        this.users.clear();
    }

    // metodes per la REST API
    public int usersSize() {
        return this.users.size();
    }
    public List<User> getUsers(){
        return new ArrayList<>(this.users.values());
    }
    public List<Flight> getFlights(){
        return new ArrayList<>(this.flights.values());
    }
    public List<Plane> getPlanes(){
        return new ArrayList<>(this.planes.values());
    }


}
