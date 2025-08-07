package com.altice;



import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.math.BigInteger;

@Path("/labseq")
public class LabseqResource {

    @Inject
    LabseqService labseqService;

    @GET
    @Path("/{n}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getLabseqValue(@PathParam("n") long n) {

        if (n < 0) {
            return Response.status(400).entity("{\"error\":\"n deve ser maior que 0\"}").build();
        }

        try {
            BigInteger result = labseqService.calculate(n);
            LabseqDTO response = new LabseqDTO(n, result);  // Cria o JSON da Respota
            return Response.ok(response).build();
        } catch (Exception e) {
            return Response.status(500)
                    .entity("{\"error\":\"Erro no cálculo: " + e.getMessage() + "\"}")
                    .build();
        }
    }
}