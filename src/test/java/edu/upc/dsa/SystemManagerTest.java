package edu.upc.dsa;

import edu.upc.dsa.models.*;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.List;

public class SystemManagerTest {

    SystemManager systemManager;

    @Before
    public void setUp() {
        this.systemManager = SystemManagerImpl.getInstance();
        this.systemManager.clear();

        // Afegim avions
        systemManager.addPlane("P1", "Boeing 737", "Iberia");
        systemManager.addPlane("P2", "Airbus A320", "Vueling");

        // Afegim usuaris
        systemManager.addUser("U1");
        systemManager.addUser("U2");

        // Afegim vols
        systemManager.addFlight("F1", 12.30f, 10.15f, "P1", "Barcelona", "Madrid");
        systemManager.addFlight("F2", 16.00f, 14.00f, "P2", "Madrid", "Valencia");

        // Afegim maletes d’usuaris
        systemManager.addLuggageFromUser("U1", "F1");
        systemManager.addLuggageFromUser("U2", "F1");
    }

    @After
    public void tearDown() {
        this.systemManager.clear();
    }

    @Test
    public void testAddPlane() {
        systemManager.addPlane("P3", "Boeing 747", "Lufthansa");
        SystemManagerImpl impl = (SystemManagerImpl) systemManager;
        Plane plane = impl.planes.get("P3");
        Assert.assertNotNull(plane);
        Assert.assertEquals("Boeing 747", plane.getModel());
        Assert.assertEquals("Lufthansa", plane.getCompany());
    }

    @Test
    public void testAddFlight() {
        systemManager.addFlight("F3", 18.00f, 17.00f, "P1", "Sevilla", "Bilbao");
        SystemManagerImpl impl = (SystemManagerImpl) systemManager;
        Flight flight = impl.flights.get("F3");
        Assert.assertNotNull(flight);
        Assert.assertEquals("Sevilla", flight.getOrigin());
        Assert.assertEquals("Bilbao", flight.getDestination());
    }

    @Test
    public void testAddLuggageFromUser() {
        systemManager.addLuggageFromUser("U1", "F2");
        List<Suitcase> suitcases = systemManager.facturedluggage("F2");
        Assert.assertEquals(1, suitcases.size());
        Assert.assertEquals("U1", suitcases.get(0).getIdUser());
    }

    @Test
    public void testFacturedLuggage() {
        List<Suitcase> suitcases = systemManager.facturedluggage("F1");
        Assert.assertEquals(2, suitcases.size());
        Assert.assertEquals("U2", suitcases.get(0).getIdUser()); // recorda que es pop des de la pila (últim afegit)
        Assert.assertEquals("U1", suitcases.get(1).getIdUser());
    }

    @Test
    public void testAddUser() {
        systemManager.addUser("U3");
        SystemManagerImpl impl = (SystemManagerImpl) systemManager;
        User u = impl.users.get("U3");
        Assert.assertNotNull(u);
        Assert.assertEquals("U3", u.getId());
    }

    @Test
    public void testGetUsers(){
        List<User> users=systemManager.getUsers();
        Assert.assertEquals(2, users.size());
        Assert.assertEquals("U1", users.get(0).getId());
    }

    @Test
    public void testGetFlights(){
        List<Flight> flights=systemManager.getFlights();
        Assert.assertEquals(2, flights.size());
        Assert.assertEquals("F1", flights.get(0).getId());
    }

    @Test
    public void testGetPlanes(){
        List<Plane> planes=systemManager.getPlanes();
        Assert.assertEquals(2, planes.size());
        Assert.assertEquals("P1", planes.get(0).getId());
    }

    @Test
    public void testClear() {
        systemManager.clear();
        SystemManagerImpl impl = (SystemManagerImpl) systemManager;
        Assert.assertEquals(0, impl.planes.size());
        Assert.assertEquals(0, impl.flights.size());
        Assert.assertEquals(0, impl.users.size());
    }
}
