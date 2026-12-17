package org.veupathdb.service.sr.generated.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
    "features",
    "featuresStr",
    "featuresUrl",
    "fileFormat",
    "uploadMethod",
    "startOffset",
    "deflineFormat",
    "basesPerLine",
    "percentActg",
    "sequenceType",
    "postProcess",
    "msaOptions",
    "geneTreeOptions"
})
public class SequenceRetrievalSpecImpl implements SequenceRetrievalSpec {
  @JsonProperty(JsonField.FEATURES)
  private List<Feature> features;

  @JsonProperty(JsonField.FEATURES_STR)
  private String featuresStr;

  @JsonProperty(JsonField.FEATURES_URL)
  private String featuresUrl;

  @JsonProperty(JsonField.FILE_FORMAT)
  private SupportedFileFormat fileFormat;

  @JsonProperty(JsonField.UPLOAD_METHOD)
  private UploadMethod uploadMethod;

  @JsonProperty(JsonField.START_OFFSET)
  private StartOffset startOffset;

  @JsonProperty(JsonField.DEFLINE_FORMAT)
  private DeflineFormat deflineFormat;

  @JsonProperty(JsonField.BASES_PER_LINE)
  private Integer basesPerLine;

  @JsonProperty(JsonField.PERCENT_ACTG)
  private Integer percentActg;

  @JsonProperty(JsonField.SEQUENCE_TYPE)
  private String sequenceType;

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

  @JsonProperty(JsonField.FEATURES_STR)
  public String getFeaturesStr() {
    return this.featuresStr;
  }

  @JsonProperty(JsonField.FEATURES_STR)
  public void setFeaturesStr(String featuresStr) {
    this.featuresStr = featuresStr;
  }

  @JsonProperty(JsonField.FEATURES_URL)
  public String getFeaturesUrl() {
    return this.featuresUrl;
  }

  @JsonProperty(JsonField.FEATURES_URL)
  public void setFeaturesUrl(String featuresUrl) {
    this.featuresUrl = featuresUrl;
  }

  @JsonProperty(JsonField.FILE_FORMAT)
  public SupportedFileFormat getFileFormat() {
    return this.fileFormat;
  }

  @JsonProperty(JsonField.FILE_FORMAT)
  public void setFileFormat(SupportedFileFormat fileFormat) {
    this.fileFormat = fileFormat;
  }

  @JsonProperty(JsonField.UPLOAD_METHOD)
  public UploadMethod getUploadMethod() {
    return this.uploadMethod;
  }

  @JsonProperty(JsonField.UPLOAD_METHOD)
  public void setUploadMethod(UploadMethod uploadMethod) {
    this.uploadMethod = uploadMethod;
  }

  @JsonProperty(JsonField.START_OFFSET)
  public StartOffset getStartOffset() {
    return this.startOffset;
  }

  @JsonProperty(JsonField.START_OFFSET)
  public void setStartOffset(StartOffset startOffset) {
    this.startOffset = startOffset;
  }

  @JsonProperty(JsonField.DEFLINE_FORMAT)
  public DeflineFormat getDeflineFormat() {
    return this.deflineFormat;
  }

  @JsonProperty(JsonField.DEFLINE_FORMAT)
  public void setDeflineFormat(DeflineFormat deflineFormat) {
    this.deflineFormat = deflineFormat;
  }

  @JsonProperty(JsonField.BASES_PER_LINE)
  public Integer getBasesPerLine() {
    return this.basesPerLine;
  }

  @JsonProperty(JsonField.BASES_PER_LINE)
  public void setBasesPerLine(Integer basesPerLine) {
    this.basesPerLine = basesPerLine;
  }

  @JsonProperty(JsonField.PERCENT_ACTG)
  public Integer getPercentActg() {
    return this.percentActg;
  }

  @JsonProperty(JsonField.PERCENT_ACTG)
  public void setPercentActg(Integer percentActg) {
    this.percentActg = percentActg;
  }

  @JsonProperty(JsonField.SEQUENCE_TYPE)
  public String getSequenceType() {
    return this.sequenceType;
  }

  @JsonProperty(JsonField.SEQUENCE_TYPE)
  public void setSequenceType(String sequenceType) {
    this.sequenceType = sequenceType;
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
