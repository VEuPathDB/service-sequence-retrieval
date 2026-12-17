package org.veupathdb.service.sr.generated.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.io.File;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "uploadMethod",
    "url",
    "file"
})
public class SequencesAsyncSequenceTypeFileFormatPostMultipartFormDataImpl implements SequencesAsyncSequenceTypeFileFormatPostMultipartFormData {
  @JsonProperty(JsonField.UPLOAD_METHOD)
  private UploadMethod uploadMethod;

  @JsonProperty(JsonField.URL)
  private String url;

  @JsonProperty(JsonField.FILE)
  private File file;

  @JsonIgnore
  private Map<String, Object> additionalProperties = new ExcludingMap();

  @JsonProperty(JsonField.UPLOAD_METHOD)
  public UploadMethod getUploadMethod() {
    return this.uploadMethod;
  }

  @JsonProperty(JsonField.UPLOAD_METHOD)
  public void setUploadMethod(UploadMethod uploadMethod) {
    this.uploadMethod = uploadMethod;
  }

  @JsonProperty(JsonField.URL)
  public String getUrl() {
    return this.url;
  }

  @JsonProperty(JsonField.URL)
  public void setUrl(String url) {
    this.url = url;
  }

  @JsonProperty(JsonField.FILE)
  public File getFile() {
    return this.file;
  }

  @JsonProperty(JsonField.FILE)
  public void setFile(File file) {
    this.file = file;
  }

  @JsonAnyGetter
  public Map<String, Object> getAdditionalProperties() {
    return additionalProperties;
  }

  @JsonAnySetter
  public void setAdditionalProperties(String key, Object value) {
    this.additionalProperties.put(key, value);
  }
}
