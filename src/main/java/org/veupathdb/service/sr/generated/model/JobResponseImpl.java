package org.veupathdb.service.sr.generated.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.time.OffsetDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "jobID",
    "status",
    "queuePosition",
    "created",
    "started",
    "finished"
})
public class JobResponseImpl implements JobResponse {
  @JsonProperty(JsonField.JOB_ID)
  private String jobID;

  @JsonProperty(JsonField.STATUS)
  private JobStatus status;

  @JsonProperty(JsonField.QUEUE_POSITION)
  private Integer queuePosition;

  @JsonProperty(JsonField.CREATED)
  private OffsetDateTime created;

  @JsonProperty(JsonField.STARTED)
  private OffsetDateTime started;

  @JsonProperty(JsonField.FINISHED)
  private OffsetDateTime finished;

  @JsonProperty(JsonField.JOB_ID)
  public String getJobID() {
    return this.jobID;
  }

  @JsonProperty(JsonField.JOB_ID)
  public void setJobID(String jobID) {
    this.jobID = jobID;
  }

  @JsonProperty(JsonField.STATUS)
  public JobStatus getStatus() {
    return this.status;
  }

  @JsonProperty(JsonField.STATUS)
  public void setStatus(JobStatus status) {
    this.status = status;
  }

  @JsonProperty(JsonField.QUEUE_POSITION)
  public Integer getQueuePosition() {
    return this.queuePosition;
  }

  @JsonProperty(JsonField.QUEUE_POSITION)
  public void setQueuePosition(Integer queuePosition) {
    this.queuePosition = queuePosition;
  }

  @JsonProperty(JsonField.CREATED)
  public OffsetDateTime getCreated() {
    return this.created;
  }

  @JsonProperty(JsonField.CREATED)
  public void setCreated(OffsetDateTime created) {
    this.created = created;
  }

  @JsonProperty(JsonField.STARTED)
  public OffsetDateTime getStarted() {
    return this.started;
  }

  @JsonProperty(JsonField.STARTED)
  public void setStarted(OffsetDateTime started) {
    this.started = started;
  }

  @JsonProperty(JsonField.FINISHED)
  public OffsetDateTime getFinished() {
    return this.finished;
  }

  @JsonProperty(JsonField.FINISHED)
  public void setFinished(OffsetDateTime finished) {
    this.finished = finished;
  }
}
