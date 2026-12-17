package org.veupathdb.service.sr.generated.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.io.File;
import java.util.Map;

@JsonDeserialize(
    as = SequencesAsyncSequenceTypeFileFormatPostMultipartFormDataImpl.class
)
public interface SequencesAsyncSequenceTypeFileFormatPostMultipartFormData {
  @JsonProperty(JsonField.UPLOAD_METHOD)
  UploadMethod getUploadMethod();

  @JsonProperty(JsonField.UPLOAD_METHOD)
  void setUploadMethod(UploadMethod uploadMethod);

  @JsonProperty(JsonField.URL)
  String getUrl();

  @JsonProperty(JsonField.URL)
  void setUrl(String url);

  @JsonProperty(JsonField.FILE)
  File getFile();

  @JsonProperty(JsonField.FILE)
  void setFile(File file);

  @JsonAnyGetter
  Map<String, Object> getAdditionalProperties();

  @JsonAnySetter
  void setAdditionalProperties(String key, Object value);
}
