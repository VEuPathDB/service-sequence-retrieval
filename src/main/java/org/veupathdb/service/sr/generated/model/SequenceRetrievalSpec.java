package org.veupathdb.service.sr.generated.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.util.List;

@JsonDeserialize(
    as = SequenceRetrievalSpecImpl.class
)
public interface SequenceRetrievalSpec {
  @JsonProperty(JsonField.FEATURES)
  List<Feature> getFeatures();

  @JsonProperty(JsonField.FEATURES)
  void setFeatures(List<Feature> features);

  @JsonProperty(JsonField.FEATURES_STR)
  String getFeaturesStr();

  @JsonProperty(JsonField.FEATURES_STR)
  void setFeaturesStr(String featuresStr);

  @JsonProperty(JsonField.FEATURES_URL)
  String getFeaturesUrl();

  @JsonProperty(JsonField.FEATURES_URL)
  void setFeaturesUrl(String featuresUrl);

  @JsonProperty(JsonField.FILE_FORMAT)
  SupportedFileFormat getFileFormat();

  @JsonProperty(JsonField.FILE_FORMAT)
  void setFileFormat(SupportedFileFormat fileFormat);

  @JsonProperty(JsonField.UPLOAD_METHOD)
  UploadMethod getUploadMethod();

  @JsonProperty(JsonField.UPLOAD_METHOD)
  void setUploadMethod(UploadMethod uploadMethod);

  @JsonProperty(JsonField.START_OFFSET)
  StartOffset getStartOffset();

  @JsonProperty(JsonField.START_OFFSET)
  void setStartOffset(StartOffset startOffset);

  @JsonProperty(JsonField.DEFLINE_FORMAT)
  DeflineFormat getDeflineFormat();

  @JsonProperty(JsonField.DEFLINE_FORMAT)
  void setDeflineFormat(DeflineFormat deflineFormat);

  @JsonProperty(JsonField.BASES_PER_LINE)
  Integer getBasesPerLine();

  @JsonProperty(JsonField.BASES_PER_LINE)
  void setBasesPerLine(Integer basesPerLine);

  @JsonProperty(JsonField.PERCENT_ACTG)
  Integer getPercentActg();

  @JsonProperty(JsonField.PERCENT_ACTG)
  void setPercentActg(Integer percentActg);

  @JsonProperty(JsonField.SEQUENCE_TYPE)
  String getSequenceType();

  @JsonProperty(JsonField.SEQUENCE_TYPE)
  void setSequenceType(String sequenceType);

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
