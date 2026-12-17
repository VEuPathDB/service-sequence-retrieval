package org.veupathdb.service.sr.generated.resources;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Response;
import org.veupathdb.service.sr.generated.model.AdminRpcExpireJobsPostApplicationJson;
import org.veupathdb.service.sr.generated.model.BadRequestError;
import org.veupathdb.service.sr.generated.model.ServerError;
import org.veupathdb.service.sr.generated.model.UnauthorizedError;
import org.veupathdb.service.sr.generated.model.UnprocessableEntityError;
import org.veupathdb.service.sr.generated.support.ResponseDelegate;

@Path("/admin/rpc")
public interface AdminRpc {
  String ROOT_PATH = "/admin/rpc";

  String EXPIRE_JOBS_PATH = ROOT_PATH + "/expire-jobs";

  @POST
  @Path("/expire-jobs")
  @Produces("application/json")
  @Consumes("application/json")
  PostAdminRpcExpireJobsResponse postAdminRpcExpireJobs(
      AdminRpcExpireJobsPostApplicationJson entity);

  class PostAdminRpcExpireJobsResponse extends ResponseDelegate {
    public PostAdminRpcExpireJobsResponse(Response response, Object entity) {
      super(response, entity);
    }

    public PostAdminRpcExpireJobsResponse(Response response) {
      super(response);
    }

    public PostAdminRpcExpireJobsResponse(ResponseDelegate response) {
      super(response.delegate, response.entity);
    }

    public static PostAdminRpcExpireJobsResponse respond204() {
      Response.ResponseBuilder responseBuilder = Response.status(204);
      return new PostAdminRpcExpireJobsResponse(responseBuilder.build());
    }

    public static PostAdminRpcExpireJobsResponse respond400WithApplicationJson(
        BadRequestError entity) {
      Response.ResponseBuilder responseBuilder = Response.status(400).header("Content-Type", "application/json");
      responseBuilder.entity(entity);
      return new PostAdminRpcExpireJobsResponse(responseBuilder.build(), entity);
    }

    public static PostAdminRpcExpireJobsResponse respond401WithApplicationJson(
        UnauthorizedError entity) {
      Response.ResponseBuilder responseBuilder = Response.status(401).header("Content-Type", "application/json");
      responseBuilder.entity(entity);
      return new PostAdminRpcExpireJobsResponse(responseBuilder.build(), entity);
    }

    public static PostAdminRpcExpireJobsResponse respond422WithApplicationJson(
        UnprocessableEntityError entity) {
      Response.ResponseBuilder responseBuilder = Response.status(422).header("Content-Type", "application/json");
      responseBuilder.entity(entity);
      return new PostAdminRpcExpireJobsResponse(responseBuilder.build(), entity);
    }

    public static PostAdminRpcExpireJobsResponse respond500WithApplicationJson(ServerError entity) {
      Response.ResponseBuilder responseBuilder = Response.status(500).header("Content-Type", "application/json");
      responseBuilder.entity(entity);
      return new PostAdminRpcExpireJobsResponse(responseBuilder.build(), entity);
    }
  }
}
