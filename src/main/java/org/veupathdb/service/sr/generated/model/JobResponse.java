package org.veupathdb.service.sr.generated.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.time.OffsetDateTime;

@JsonDeserialize(
    as = JobResponseImpl.class
)
public interface JobResponse {
  @JsonProperty(JsonField.JOB_ID)
  String getJobID();

  @JsonProperty(JsonField.JOB_ID)
  void setJobID(String jobID);

  @JsonProperty(JsonField.STATUS)
  JobStatus getStatus();

  @JsonProperty(JsonField.STATUS)
  void setStatus(JobStatus status);

  @JsonProperty(JsonField.QUEUE_POSITION)
  Integer getQueuePosition();

  @JsonProperty(JsonField.QUEUE_POSITION)
  void setQueuePosition(Integer queuePosition);

  @JsonProperty(JsonField.CREATED)
  OffsetDateTime getCreated();

  @JsonProperty(JsonField.CREATED)
  void setCreated(OffsetDateTime created);

  @JsonProperty(JsonField.STARTED)
  OffsetDateTime getStarted();

  @JsonProperty(JsonField.STARTED)
  void setStarted(OffsetDateTime started);

  @JsonProperty(JsonField.FINISHED)
  OffsetDateTime getFinished();

  @JsonProperty(JsonField.FINISHED)
  void setFinished(OffsetDateTime finished);
}
