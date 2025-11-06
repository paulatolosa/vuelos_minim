package edu.upc.dsa.services;


import edu.upc.dsa.SystemManager;
import edu.upc.dsa.SystemManagerImpl;
import edu.upc.dsa.models.Flight;
import edu.upc.dsa.models.User;
import edu.upc.dsa.models.Suitcase;
import edu.upc.dsa.models.Plane;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;

import javax.ws.rs.*;
import javax.ws.rs.core.GenericEntity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.List;

@Api(value="/Systems",description="Endpoint to SystemManager Service")
@Path("/Systems")
public class SystemService {

    private SystemManager systemManager;

    public SystemService() {
        this.systemManager = SystemManagerImpl.getInstance();
        if(systemManager.usersSize()==0){
            // Afegim avions
            this.systemManager.addPlane("P1", "Boeing 737", "Iberia");
            this.systemManager.addPlane("P2", "Airbus A320", "Vueling");

            // Afegim usuaris
            this.systemManager.addUser("U1");
            this.systemManager.addUser("U2");

            // Afegim vols
            this.systemManager.addFlight("F1", 12.30f, 10.15f, "P1", "Barcelona", "Madrid");
            this.systemManager.addFlight("F2", 16.00f, 14.00f, "P2", "Madrid", "Valencia");

            // Afegim maletes d’usuaris
            this.systemManager.addLuggageFromUser("U1", "F1");
            this.systemManager.addLuggageFromUser("U2", "F1");
        }
    }

    
}
