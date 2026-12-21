package org.veupathdb.service.sr.generated.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.util.List;

@JsonDeserialize(
    as = AdminRpcExpireJobsPostApplicationJsonImpl.class
)
public interface AdminRpcExpireJobsPostApplicationJson {
  @JsonProperty(JsonField.ALL)
  Boolean getAll();

  @JsonProperty(JsonField.ALL)
  void setAll(Boolean all);

  @JsonProperty(JsonField.JOB_IDS)
  List<String> getJobIds();

  @JsonProperty(JsonField.JOB_IDS)
  void setJobIds(List<String> jobIds);
}
