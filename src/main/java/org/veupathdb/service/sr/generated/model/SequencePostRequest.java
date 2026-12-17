package org.veupathdb.service.sr.generated.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.util.List;

@JsonDeserialize(
    as = SequencePostRequestImpl.class
)
public interface SequencePostRequest {
  @JsonProperty(JsonField.FEATURES)
  List<Feature> getFeatures();

  @JsonProperty(JsonField.FEATURES)
  void setFeatures(List<Feature> features);

  @JsonProperty(
      value = JsonField.DEFLINE_FORMAT,
      defaultValue = "REGIONONLY"
  )
  DeflineFormat getDeflineFormat();

  @JsonProperty(
      value = JsonField.DEFLINE_FORMAT,
      defaultValue = "REGIONONLY"
  )
  void setDeflineFormat(DeflineFormat deflineFormat);

  @JsonProperty(
      value = JsonField.BASES_PER_LINE,
      defaultValue = "60"
  )
  Integer getBasesPerLine();

  @JsonProperty(
      value = JsonField.BASES_PER_LINE,
      defaultValue = "60"
  )
  void setBasesPerLine(Integer basesPerLine);

  @JsonProperty(
      value = JsonField.PERCENT_ACTG,
      defaultValue = "0"
  )
  Integer getPercentActg();

  @JsonProperty(
      value = JsonField.PERCENT_ACTG,
      defaultValue = "0"
  )
  void setPercentActg(Integer percentActg);

  @JsonProperty(JsonField.POST_PROCESS)
  PostProcessType getPostProcess();

  @JsonProperty(JsonField.POST_PROCESS)
  void setPostProcess(PostProcessType postProcess);

  @JsonProperty(JsonField.MSA_OPTIONS)
  MsaOptions getMsaOptions();

  @JsonProperty(JsonField.MSA_OPTIONS)
  void setMsaOptions(MsaOptions msaOptions);

  @JsonProperty(JsonField.GENE_TREE_OPTIONS)
  GeneTreeOptions getGeneTreeOptions();

  @JsonProperty(JsonField.GENE_TREE_OPTIONS)
  void setGeneTreeOptions(GeneTreeOptions geneTreeOptions);
}
