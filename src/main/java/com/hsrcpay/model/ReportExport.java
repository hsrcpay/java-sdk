package com.hsrcpay.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.hsrcpay.internal.Models;
import org.jspecify.annotations.Nullable;

/**
 * A CSV export.
 *
 * @param type The exported dataset.
 * @param filename Suggested file name.
 * @param contentType Media type of {@code content}, {@code text/csv}.
 * @param content The whole CSV document.
 * @param rowCount Number of data rows.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ReportExport(
    @JsonProperty(value = "type", required = true) ReportType type,
    @JsonProperty(value = "filename", required = true) String filename,
    @JsonProperty(value = "content_type", required = true) String contentType,
    @JsonProperty(value = "content", required = true) String content,
    @JsonProperty(value = "row_count", required = true) long rowCount) {

  /**
   * Starts a {@link ReportExport}.
   *
   * @return a builder with every field unset
   */
  public static Builder builder() {
    return new Builder();
  }

  /**
   * A builder that starts from this value.
   *
   * @return a builder with the fields of this value
   */
  public Builder toBuilder() {
    Builder builder = new Builder();
    builder.type = type;
    builder.filename = filename;
    builder.contentType = contentType;
    builder.content = content;
    builder.rowCount = rowCount;
    return builder;
  }

  /** Builder of {@link ReportExport}. */
  public static final class Builder {
    private @Nullable ReportType type;
    private @Nullable String filename;
    private @Nullable String contentType;
    private @Nullable String content;
    private @Nullable Long rowCount;

    private Builder() {}

    /**
     * Sets {@code type}: the exported dataset.
     *
     * @param type the value
     * @return this builder
     */
    public Builder type(@Nullable ReportType type) {
      this.type = type;
      return this;
    }

    /**
     * Sets {@code filename}: suggested file name.
     *
     * @param filename the value
     * @return this builder
     */
    public Builder filename(@Nullable String filename) {
      this.filename = filename;
      return this;
    }

    /**
     * Sets {@code contentType}: media type of {@code content}, {@code text/csv}.
     *
     * @param contentType the value
     * @return this builder
     */
    public Builder contentType(@Nullable String contentType) {
      this.contentType = contentType;
      return this;
    }

    /**
     * Sets {@code content}: the whole CSV document.
     *
     * @param content the value
     * @return this builder
     */
    public Builder content(@Nullable String content) {
      this.content = content;
      return this;
    }

    /**
     * Sets {@code rowCount}: number of data rows.
     *
     * @param rowCount the value
     * @return this builder
     */
    public Builder rowCount(long rowCount) {
      this.rowCount = rowCount;
      return this;
    }

    /**
     * Builds the {@link ReportExport}.
     *
     * @return a new {@link ReportExport}
     * @throws com.hsrcpay.HsrcpayValidationException when a required field is unset
     */
    public ReportExport build() {
      return new ReportExport(
          Models.required(type, "type"),
          Models.required(filename, "filename"),
          Models.required(contentType, "contentType"),
          Models.required(content, "content"),
          Models.required(rowCount, "rowCount"));
    }
  }
}
