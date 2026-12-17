package org.veupathdb.service.sr.generated.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "contig",
    "start",
    "end",
    "query",
    "strand"
})
public class FeatureImpl implements Feature {
  @JsonProperty(JsonField.CONTIG)
  private String contig;

  @JsonProperty(JsonField.START)
  private Integer start;

  @JsonProperty(JsonField.END)
  private Integer end;

  @JsonProperty(JsonField.QUERY)
  private String query;

  @JsonProperty(
      value = JsonField.STRAND,
      defaultValue = "NONE"
  )
  private Strand strand;

  @JsonProperty(JsonField.CONTIG)
  public String getContig() {
    return this.contig;
  }

  @JsonProperty(JsonField.CONTIG)
  public void setContig(String contig) {
    this.contig = contig;
  }

  @JsonProperty(JsonField.START)
  public Integer getStart() {
    return this.start;
  }

  @JsonProperty(JsonField.START)
  public void setStart(Integer start) {
    this.start = start;
  }

  @JsonProperty(JsonField.END)
  public Integer getEnd() {
    return this.end;
  }

  @JsonProperty(JsonField.END)
  public void setEnd(Integer end) {
    this.end = end;
  }

  @JsonProperty(JsonField.QUERY)
  public String getQuery() {
    return this.query;
  }

  @JsonProperty(JsonField.QUERY)
  public void setQuery(String query) {
    this.query = query;
  }

  @JsonProperty(
      value = JsonField.STRAND,
      defaultValue = "NONE"
  )
  public Strand getStrand() {
    return this.strand;
  }

  @JsonProperty(
      value = JsonField.STRAND,
      defaultValue = "NONE"
  )
  public void setStrand(Strand strand) {
    this.strand = strand;
  }
}
