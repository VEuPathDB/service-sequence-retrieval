package org.veupathdb.service.sr.generated.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "aligner",
    "format",
    "metadataUrl"
})
public class MsaOptionsImpl implements MsaOptions {
  @JsonProperty(
      value = JsonField.ALIGNER,
      defaultValue = "clustalo"
  )
  private MsaAligner aligner;

  @JsonProperty(
      value = JsonField.FORMAT,
      defaultValue = "clustal"
  )
  private MsaFormat format;

  @JsonProperty(JsonField.METADATA_URL)
  private String metadataUrl;

  @JsonProperty(
      value = JsonField.ALIGNER,
      defaultValue = "clustalo"
  )
  public MsaAligner getAligner() {
    return this.aligner;
  }

  @JsonProperty(
      value = JsonField.ALIGNER,
      defaultValue = "clustalo"
  )
  public void setAligner(MsaAligner aligner) {
    this.aligner = aligner;
  }

  @JsonProperty(
      value = JsonField.FORMAT,
      defaultValue = "clustal"
  )
  public MsaFormat getFormat() {
    return this.format;
  }

  @JsonProperty(
      value = JsonField.FORMAT,
      defaultValue = "clustal"
  )
  public void setFormat(MsaFormat format) {
    this.format = format;
  }

  @JsonProperty(JsonField.METADATA_URL)
  public String getMetadataUrl() {
    return this.metadataUrl;
  }

  @JsonProperty(JsonField.METADATA_URL)
  public void setMetadataUrl(String metadataUrl) {
    this.metadataUrl = metadataUrl;
  }
}
