package org.veupathdb.service.sr.generated.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

@JsonDeserialize(
    as = FeatureImpl.class
)
public interface Feature {
  @JsonProperty(JsonField.CONTIG)
  String getContig();

  @JsonProperty(JsonField.CONTIG)
  void setContig(String contig);

  @JsonProperty(JsonField.START)
  Integer getStart();

  @JsonProperty(JsonField.START)
  void setStart(Integer start);

  @JsonProperty(JsonField.END)
  Integer getEnd();

  @JsonProperty(JsonField.END)
  void setEnd(Integer end);

  @JsonProperty(JsonField.QUERY)
  String getQuery();

  @JsonProperty(JsonField.QUERY)
  void setQuery(String query);

  @JsonProperty(
      value = JsonField.STRAND,
      defaultValue = "NONE"
  )
  Strand getStrand();

  @JsonProperty(
      value = JsonField.STRAND,
      defaultValue = "NONE"
  )
  void setStrand(Strand strand);
}
