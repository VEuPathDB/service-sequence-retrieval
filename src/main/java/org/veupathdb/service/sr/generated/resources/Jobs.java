package org.veupathdb.service.sr.generated.resources;

import java.util.List;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.GenericEntity;
import jakarta.ws.rs.core.Response;
import org.veupathdb.service.sr.generated.model.ForbiddenError;
import org.veupathdb.service.sr.generated.model.JobResponse;
import org.veupathdb.service.sr.generated.model.NotFoundError;
import org.veupathdb.service.sr.generated.model.ServerError;
import org.veupathdb.service.sr.generated.support.ResponseDelegate;

@Path("/jobs")
public interface Jobs {
  String ROOT_PATH = "/jobs";

  String JOB_ID_PATH = ROOT_PATH + "/{job-id}";

  String JOB_ID_FILES_PATH = ROOT_PATH + "/{job-id}/files";

  String JOB_ID_FILES_FILE_NAME_PATH = ROOT_PATH + "/{job-id}/files/{file-name}";

  String FILE_NAME_VAR = "{file-name}";

  String JOB_ID_VAR = "{job-id}";

  @GET
  @Path("/{job-id}")
  @Produces("application/json")
  GetJobsByJobIdResponse getJobsByJobId(@PathParam("job-id") String jobId);

  @GET
  @Path("/{job-id}/files")
  @Produces("application/json")
  GetJobsFilesByJobIdResponse getJobsFilesByJobId(@PathParam("job-id") String jobId);

  @GET
  @Path("/{job-id}/files/{file-name}")
  @Produces({
      "application/json",
      "text/plain"
  })
  GetJobsFilesByJobIdAndFileNameResponse getJobsFilesByJobIdAndFileName(
      @PathParam("job-id") String jobId, @PathParam("file-name") String fileName);

  class GetJobsByJobIdResponse extends ResponseDelegate {
    public GetJobsByJobIdResponse(Response response, Object entity) {
      super(response, entity);
    }

    public GetJobsByJobIdResponse(Response response) {
      super(response);
    }

    public GetJobsByJobIdResponse(ResponseDelegate response) {
      super(response.delegate, response.entity);
    }

    public static GetJobsByJobIdResponse respond200WithApplicationJson(JobResponse entity) {
      Response.ResponseBuilder responseBuilder = Response.status(200).header("Content-Type", "application/json");
      responseBuilder.entity(entity);
      return new GetJobsByJobIdResponse(responseBuilder.build(), entity);
    }

    public static GetJobsByJobIdResponse respond404WithApplicationJson(NotFoundError entity) {
      Response.ResponseBuilder responseBuilder = Response.status(404).header("Content-Type", "application/json");
      responseBuilder.entity(entity);
      return new GetJobsByJobIdResponse(responseBuilder.build(), entity);
    }

    public static GetJobsByJobIdResponse respond500WithApplicationJson(ServerError entity) {
      Response.ResponseBuilder responseBuilder = Response.status(500).header("Content-Type", "application/json");
      responseBuilder.entity(entity);
      return new GetJobsByJobIdResponse(responseBuilder.build(), entity);
    }
  }

  class GetJobsFilesByJobIdResponse extends ResponseDelegate {
    public GetJobsFilesByJobIdResponse(Response response, Object entity) {
      super(response, entity);
    }

    public GetJobsFilesByJobIdResponse(Response response) {
      super(response);
    }

    public GetJobsFilesByJobIdResponse(ResponseDelegate response) {
      super(response.delegate, response.entity);
    }

    public static GetJobsFilesByJobIdResponse respond200WithApplicationJson(List<String> entity) {
      Response.ResponseBuilder responseBuilder = Response.status(200).header("Content-Type", "application/json");
      GenericEntity<List<String>> wrappedEntity = new GenericEntity<List<String>>(entity){};
      responseBuilder.entity(wrappedEntity);
      return new GetJobsFilesByJobIdResponse(responseBuilder.build(), wrappedEntity);
    }

    public static GetJobsFilesByJobIdResponse respond403WithApplicationJson(ForbiddenError entity) {
      Response.ResponseBuilder responseBuilder = Response.status(403).header("Content-Type", "application/json");
      responseBuilder.entity(entity);
      return new GetJobsFilesByJobIdResponse(responseBuilder.build(), entity);
    }

    public static GetJobsFilesByJobIdResponse respond404WithApplicationJson(NotFoundError entity) {
      Response.ResponseBuilder responseBuilder = Response.status(404).header("Content-Type", "application/json");
      responseBuilder.entity(entity);
      return new GetJobsFilesByJobIdResponse(responseBuilder.build(), entity);
    }

    public static GetJobsFilesByJobIdResponse respond500WithApplicationJson(ServerError entity) {
      Response.ResponseBuilder responseBuilder = Response.status(500).header("Content-Type", "application/json");
      responseBuilder.entity(entity);
      return new GetJobsFilesByJobIdResponse(responseBuilder.build(), entity);
    }
  }

  class GetJobsFilesByJobIdAndFileNameResponse extends ResponseDelegate {
    public GetJobsFilesByJobIdAndFileNameResponse(Response response, Object entity) {
      super(response, entity);
    }

    public GetJobsFilesByJobIdAndFileNameResponse(Response response) {
      super(response);
    }

    public GetJobsFilesByJobIdAndFileNameResponse(ResponseDelegate response) {
      super(response.delegate, response.entity);
    }

    public static HeadersFor200 headersFor200() {
      return new HeadersFor200();
    }

    public static GetJobsFilesByJobIdAndFileNameResponse respond200WithTextPlain(Object entity,
        HeadersFor200 headers) {
      Response.ResponseBuilder responseBuilder = Response.status(200).header("Content-Type", "text/plain");
      responseBuilder.entity(entity);
      headers.toResponseBuilder(responseBuilder);
      return new GetJobsFilesByJobIdAndFileNameResponse(responseBuilder.build(), entity);
    }

    public static GetJobsFilesByJobIdAndFileNameResponse respond403WithApplicationJson(
        ForbiddenError entity) {
      Response.ResponseBuilder responseBuilder = Response.status(403).header("Content-Type", "application/json");
      responseBuilder.entity(entity);
      return new GetJobsFilesByJobIdAndFileNameResponse(responseBuilder.build(), entity);
    }

    public static GetJobsFilesByJobIdAndFileNameResponse respond404WithApplicationJson(
        NotFoundError entity) {
      Response.ResponseBuilder responseBuilder = Response.status(404).header("Content-Type", "application/json");
      responseBuilder.entity(entity);
      return new GetJobsFilesByJobIdAndFileNameResponse(responseBuilder.build(), entity);
    }

    public static GetJobsFilesByJobIdAndFileNameResponse respond500WithApplicationJson(
        ServerError entity) {
      Response.ResponseBuilder responseBuilder = Response.status(500).header("Content-Type", "application/json");
      responseBuilder.entity(entity);
      return new GetJobsFilesByJobIdAndFileNameResponse(responseBuilder.build(), entity);
    }

    public static class HeadersFor200 extends HeaderBuilderBase {
      private HeadersFor200() {
      }

      public HeadersFor200 withContentDisposition(final String p) {
        headerMap.put("Content-Disposition", String.valueOf(p));;
        return this;
      }
    }
  }
}
