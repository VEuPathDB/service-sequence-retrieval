package org.veupathdb.service.sr.generated.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "all",
    "jobIds"
})
public class AdminRpcExpireJobsPostApplicationJsonImpl implements AdminRpcExpireJobsPostApplicationJson {
  @JsonProperty(JsonField.ALL)
  private Boolean all;

  @JsonProperty(JsonField.JOB_IDS)
  private List<String> jobIds;

  @JsonProperty(JsonField.ALL)
  public Boolean getAll() {
    return this.all;
  }

  @JsonProperty(JsonField.ALL)
  public void setAll(Boolean all) {
    this.all = all;
  }

  @JsonProperty(JsonField.JOB_IDS)
  public List<String> getJobIds() {
    return this.jobIds;
  }

  @JsonProperty(JsonField.JOB_IDS)
  public void setJobIds(List<String> jobIds) {
    this.jobIds = jobIds;
  }
}
