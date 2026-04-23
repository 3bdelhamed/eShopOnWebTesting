package eshoptests.api.models.catalog;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ListCatalogBrandsResponse {

    @JsonProperty("catalogBrands")
    private List<CatalogBrand> catalogBrands;

    @JsonProperty("correlationId")
    private String correlationId;

    public List<CatalogBrand> getCatalogBrands() { return catalogBrands; }
    public void setCatalogBrands(List<CatalogBrand> catalogBrands) { this.catalogBrands = catalogBrands; }

    public String getCorrelationId() { return correlationId; }
    public void setCorrelationId(String correlationId) { this.correlationId = correlationId; }
}