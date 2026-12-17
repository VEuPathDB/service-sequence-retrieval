package org.veupathdb.service.sr.service;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotNull;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.InternalServerErrorException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.veupathdb.lib.compute.platform.AsyncPlatform;
import org.veupathdb.lib.compute.platform.model.JobReference;
import org.veupathdb.lib.container.jaxrs.errors.UnprocessableEntityException;
import org.veupathdb.lib.container.jaxrs.server.annotations.AdminRequired;
import org.veupathdb.lib.hash_id.HashID;
import org.veupathdb.service.sr.generated.model.AdminRpcExpireJobsPostApplicationJson;
import org.veupathdb.service.sr.generated.resources.AdminRpc;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.stream.Stream;

@AdminRequired
public class AdminRPC implements AdminRpc {
  private final Logger LOG = LoggerFactory.getLogger(getClass());

  @Override
  public PostAdminRpcExpireJobsResponse postAdminRpcExpireJobs(AdminRpcExpireJobsPostApplicationJson entity) {
    if (entity == null)
      throw new BadRequestException("request body is required");

    var errors = validateEntity(entity);
    if (!errors.isEmpty())
      throw new UnprocessableEntityException(errors, Map.of());

    var stream = Stream.<HashID>empty();

    // if the "all" property was set to true
    if (entity.getAll() == true) {
      LOG.info("attempting to expire all jobs");
      stream = AsyncPlatform.listJobReferences()
        .stream()
        .map(JobReference::getJobID);
    } else {
      LOG.info("attempting to expire {} target jobs", entity.getJobIds().size());
      stream = entity.getJobIds()
        .stream()
        .map(HashID::new);
    }

    errors = stream.map(this::tryExpireJob)
      .filter(Predicate.not(Objects::isNull))
      .map(Throwable::getMessage)
      .toList();

    if (errors.isEmpty())
      return PostAdminRpcExpireJobsResponse.respond204();

    throw new InternalServerErrorException(String.join("\n", errors));
  }

  @Nullable
  private Throwable tryExpireJob(HashID jobId) {
    LOG.debug("attempting to expire job {}", jobId);
    try {
      AsyncPlatform.expireJob(jobId);
      return null;
    } catch (Throwable e) {
      LOG.error("error encountered while attempting to expire job {}", jobId, e);
      return e;
    }
  }

  @NotNull
  private static List<String> validateEntity(AdminRpcExpireJobsPostApplicationJson entity) {
    // if "all" is false-ish, then job list must not be empty
    if (entity.getAll() == null || entity.getAll() == false) {
      return entity.getJobIds() == null || entity.getJobIds().isEmpty()
        ? List.of("must provide exactly one of the properties \"all\" or \"jobIds\"")
        : List.of();
    }

    // "all" is true, job list must be empty
    return entity.getJobIds() == null || entity.getJobIds().isEmpty()
      ? List.of()
      : List.of("must provide exactly one of the properties \"all\" or \"jobIds\"");
  }
}
