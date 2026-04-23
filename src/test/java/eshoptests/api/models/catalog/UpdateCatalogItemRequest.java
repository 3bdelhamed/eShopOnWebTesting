package eshoptests.api.models.catalog;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;

@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UpdateCatalogItemRequest {
    private int id;
    private String name;
    private String description;
    private BigDecimal price;
    private String pictureUri;
    private int catalogTypeId;
    private int catalogBrandId;

    public static Builder builder() { return new Builder(); }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public String getPictureUri() { return pictureUri; }
    public void setPictureUri(String pictureUri) { this.pictureUri = pictureUri; }

    public int getCatalogTypeId() { return catalogTypeId; }
    public void setCatalogTypeId(int catalogTypeId) { this.catalogTypeId = catalogTypeId; }

    public int getCatalogBrandId() { return catalogBrandId; }
    public void setCatalogBrandId(int catalogBrandId) { this.catalogBrandId = catalogBrandId; }

    public static class Builder {
        private final UpdateCatalogItemRequest request = new UpdateCatalogItemRequest();

        public Builder id(int id) { request.id = id; return this; }
        public Builder name(String name) { request.name = name; return this; }
        public Builder description(String description) { request.description = description; return this; }
        public Builder price(BigDecimal price) { request.price = price; return this; }
        public Builder pictureUri(String pictureUri) { request.pictureUri = pictureUri; return this; }
        public Builder catalogTypeId(int catalogTypeId) { request.catalogTypeId = catalogTypeId; return this; }
        public Builder catalogBrandId(int catalogBrandId) { request.catalogBrandId = catalogBrandId; return this; }

        public UpdateCatalogItemRequest build() { return request; }
    }
}