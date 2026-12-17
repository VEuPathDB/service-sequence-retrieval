package org.veupathdb.service.sr.generated.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "features",
    "deflineFormat",
    "basesPerLine",
    "percentActg",
    "postProcess",
    "msaOptions",
    "geneTreeOptions"
})
public class SequencePostRequestImpl implements SequencePostRequest {
  @JsonProperty(JsonField.FEATURES)
  private List<Feature> features;

  @JsonProperty(
      value = JsonField.DEFLINE_FORMAT,
      defaultValue = "REGIONONLY"
  )
  private DeflineFormat deflineFormat;

  @JsonProperty(
      value = JsonField.BASES_PER_LINE,
      defaultValue = "60"
  )
  private Integer basesPerLine;

  @JsonProperty(
      value = JsonField.PERCENT_ACTG,
      defaultValue = "0"
  )
  private Integer percentActg;

  @JsonProperty(JsonField.POST_PROCESS)
  private PostProcessType postProcess;

  @JsonProperty(JsonField.MSA_OPTIONS)
  private MsaOptions msaOptions;

  @JsonProperty(JsonField.GENE_TREE_OPTIONS)
  private GeneTreeOptions geneTreeOptions;

  @JsonProperty(JsonField.FEATURES)
  public List<Feature> getFeatures() {
    return this.features;
  }

  @JsonProperty(JsonField.FEATURES)
  public void setFeatures(List<Feature> features) {
    this.features = features;
  }

  @JsonProperty(
      value = JsonField.DEFLINE_FORMAT,
      defaultValue = "REGIONONLY"
  )
  public DeflineFormat getDeflineFormat() {
    return this.deflineFormat;
  }

  @JsonProperty(
      value = JsonField.DEFLINE_FORMAT,
      defaultValue = "REGIONONLY"
  )
  public void setDeflineFormat(DeflineFormat deflineFormat) {
    this.deflineFormat = deflineFormat;
  }

  @JsonProperty(
      value = JsonField.BASES_PER_LINE,
      defaultValue = "60"
  )
  public Integer getBasesPerLine() {
    return this.basesPerLine;
  }

  @JsonProperty(
      value = JsonField.BASES_PER_LINE,
      defaultValue = "60"
  )
  public void setBasesPerLine(Integer basesPerLine) {
    this.basesPerLine = basesPerLine;
  }

  @JsonProperty(
      value = JsonField.PERCENT_ACTG,
      defaultValue = "0"
  )
  public Integer getPercentActg() {
    return this.percentActg;
  }

  @JsonProperty(
      value = JsonField.PERCENT_ACTG,
      defaultValue = "0"
  )
  public void setPercentActg(Integer percentActg) {
    this.percentActg = percentActg;
  }

  @JsonProperty(JsonField.POST_PROCESS)
  public PostProcessType getPostProcess() {
    return this.postProcess;
  }

  @JsonProperty(JsonField.POST_PROCESS)
  public void setPostProcess(PostProcessType postProcess) {
    this.postProcess = postProcess;
  }

  @JsonProperty(JsonField.MSA_OPTIONS)
  public MsaOptions getMsaOptions() {
    return this.msaOptions;
  }

  @JsonProperty(JsonField.MSA_OPTIONS)
  public void setMsaOptions(MsaOptions msaOptions) {
    this.msaOptions = msaOptions;
  }

  @JsonProperty(JsonField.GENE_TREE_OPTIONS)
  public GeneTreeOptions getGeneTreeOptions() {
    return this.geneTreeOptions;
  }

  @JsonProperty(JsonField.GENE_TREE_OPTIONS)
  public void setGeneTreeOptions(GeneTreeOptions geneTreeOptions) {
    this.geneTreeOptions = geneTreeOptions;
  }
}
