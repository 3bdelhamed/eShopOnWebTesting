package eshoptests.api.models.catalog;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ListCatalogTypesResponse {

    @JsonProperty("catalogTypes")
    private List<CatalogType> catalogTypes;

    @JsonProperty("correlationId")
    private String correlationId;

    public List<CatalogType> getCatalogTypes() { return catalogTypes; }
    public void setCatalogTypes(List<CatalogType> catalogTypes) { this.catalogTypes = catalogTypes; }

    public String getCorrelationId() { return correlationId; }
    public void setCorrelationId(String correlationId) { this.correlationId = correlationId; }
}