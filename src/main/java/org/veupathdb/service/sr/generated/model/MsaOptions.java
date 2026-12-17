package org.veupathdb.service.sr.generated.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

@JsonDeserialize(
    as = MsaOptionsImpl.class
)
public interface MsaOptions {
  @JsonProperty(
      value = JsonField.ALIGNER,
      defaultValue = "clustalo"
  )
  MsaAligner getAligner();

  @JsonProperty(
      value = JsonField.ALIGNER,
      defaultValue = "clustalo"
  )
  void setAligner(MsaAligner aligner);

  @JsonProperty(
      value = JsonField.FORMAT,
      defaultValue = "clustal"
  )
  MsaFormat getFormat();

  @JsonProperty(
      value = JsonField.FORMAT,
      defaultValue = "clustal"
  )
  void setFormat(MsaFormat format);

  @JsonProperty(JsonField.METADATA_URL)
  String getMetadataUrl();

  @JsonProperty(JsonField.METADATA_URL)
  void setMetadataUrl(String metadataUrl);
}
