package org.quasar.eatclub.mixpanel;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/mixpanel")
public class MixPanelHook {
    @POST
    @Produces(MediaType.APPLICATION_JSON)
    @Consumes(MediaType.APPLICATION_JSON)
    public HookResult cohortSync(String body) {
        System.out.printf("REQUEST: %s\n", body);

        try {
            var request = new ObjectMapper().readValue(body, HookRequest.class);

            return new HookResult(request.action(), "success");
        }
        catch (JsonProcessingException e) {
            System.out.printf("ERROR: %s\n", e.getMessage());

            throw new RuntimeException(e);
        }
    }
}
