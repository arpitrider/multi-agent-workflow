package com.arpitrider.workflow.api;

import com.arpitrider.workflow.model.WorkflowRequest;
import com.arpitrider.workflow.model.WorkflowResponse;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.UUID;

@Path("/api/workflows")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class WorkflowResource {

    @POST
    @Path("/run")
    public WorkflowResponse runWorkflow(WorkflowRequest request) {
        String workflowId = UUID.randomUUID().toString();
        return new WorkflowResponse(workflowId, "queued");
    }
}
