package edu.upc.dsa.services;

import edu.upc.dsa.SystemManager;
import edu.upc.dsa.SystemManagerImpl;
import edu.upc.dsa.models.Flight;
import edu.upc.dsa.models.Plane;
import edu.upc.dsa.models.Suitcase;
import edu.upc.dsa.models.User;
import io.swagger.annotations.*;

import javax.ws.rs.*;
import javax.ws.rs.core.*;
import java.util.*;

@Api(value = "/systems", description = "Endpoint to SystemManager Service")
@Path("/systems")
public class SystemService {

    private SystemManager sm;

    public SystemService() {
        this.sm = SystemManagerImpl.getInstance();

        if (sm.usersSize() == 0) {
            // Inicialitzem dades de prova
            this.sm.addPlane("P1", "Boeing 737", "Iberia");
            this.sm.addPlane("P2", "Airbus A320", "Vueling");

            this.sm.addUser("U1");
            this.sm.addUser("U2");

            this.sm.addFlight("F1", 12.30f, 10.15f, "P1", "Barcelona", "Madrid");
            this.sm.addFlight("F2", 16.00f, 14.00f, "P2", "Madrid", "Valencia");

            this.sm.addLuggageFromUser("U1", "F1");
            this.sm.addLuggageFromUser("U2", "F1");
        }
    }


    @POST
    @ApiOperation(value = "Add a new plane", notes = "Creates a plane with id, model and company")
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Plane created", response = Plane.class),
            @ApiResponse(code = 400, message = "Validation Error")
    })
    @Path("/planes")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response addPlane(Plane plane) {
        if (plane.getId() == null || plane.getModel() == null || plane.getCompany() == null)
            return Response.status(400).entity("Missing parameters").build();

        sm.addPlane(plane.getId(), plane.getModel(), plane.getCompany());
        return Response.status(201).entity(plane).build();
    }


    @POST
    @ApiOperation(value = "Add a new flight", notes = "Creates a flight")
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Flight created", response = Flight.class),
            @ApiResponse(code = 400, message = "Validation Error")
    })
    @Path("/flights")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response addFlight(Flight flight) {
        if (flight.getId() == null || flight.getPlane() == null || flight.getOrigin() == null || flight.getDestination() == null)
            return Response.status(400).entity("Missing parameters").build();

        sm.addFlight(flight.getId(), flight.getTimeArr(), flight.getTimeDep(),
                flight.getPlane().getId(), flight.getOrigin(), flight.getDestination());
        return Response.status(201).entity(flight).build();
    }


    @POST
    @ApiOperation(value = "Add a new user", notes = "Creates a user with ID")
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "User created", response = User.class),
            @ApiResponse(code = 400, message = "Validation Error")
    })
    @Path("/users")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response addUser(User user) {
        if (user.getId() == null)
            return Response.status(400).entity("Missing user ID").build();

        sm.addUser(user.getId());
        return Response.status(201).entity(user).build();
    }


    @POST
    @ApiOperation(value = "Add luggage from user to flight", notes = "Assigns a suitcase to a flight from a user")
    @ApiResponses(value = {
            @ApiResponse(code = 201, message = "Luggage added", response = Suitcase.class),
            @ApiResponse(code = 400, message = "Validation Error")
    })
    @Path("/flights/{idFlight}/luggage")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response addLuggage(@PathParam("idFlight") String idFlight, Suitcase suitcase) {
        if (suitcase.getIdUser() == null)
            return Response.status(400).entity("Missing user ID").build();

        sm.addLuggageFromUser(suitcase.getIdUser(), idFlight);
        return Response.status(201).entity(suitcase).build();
    }


    @GET
    @ApiOperation(value = "Get all planes", notes = "Returns a list of all planes")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Successful", response = Plane.class, responseContainer = "List")
    })
    @Path("/planes")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPlanes() {
        List<Plane> planes=sm.getPlanes();
        GenericEntity<Collection<Plane>> entity = new GenericEntity<Collection<Plane>>(planes) {};
        return Response.status(200).entity(entity).build();
    }


    @GET
    @ApiOperation(value = "Get all flights", notes = "Returns a list of all flights")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Successful", response = Flight.class, responseContainer = "List")
    })
    @Path("/flights")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getFlights() {
        List<Flight> flights=sm.getFlights();
        GenericEntity<Collection<Flight>> entity = new GenericEntity<Collection<Flight>>(flights) {};
        return Response.status(200).entity(entity).build();
    }


    @GET
    @ApiOperation(value = "Get all users", notes = "Returns a list of all users")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Successful", response = User.class, responseContainer = "List")
    })
    @Path("/users")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getUsers() {
        List<User> users=sm.getUsers();
        GenericEntity<Collection<User>> entity = new GenericEntity<Collection<User>>(users) {};
        return Response.status(200).entity(entity).build();
    }


    @GET
    @ApiOperation(value = "Get all luggage for a flight", notes = "Returns all suitcases assigned to a flight")
    @ApiResponses(value = {
            @ApiResponse(code = 200, message = "Successful", response = Suitcase.class, responseContainer = "List"),
            @ApiResponse(code = 404, message = "Flight not found")
    })
    @Path("/flights/{idFlight}/luggage")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getLuggage(@PathParam("idFlight") String idFlight) {
        List<Suitcase> suitcases = sm.facturedluggage(idFlight);
        if (suitcases == null)
            return Response.status(404).build();
        GenericEntity<List<Suitcase>> entity = new GenericEntity<List<Suitcase>>(suitcases) {};
        return Response.status(200).entity(entity).build();
    }
}
