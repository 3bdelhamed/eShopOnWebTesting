package eshoptests.api.models.catalog;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ListPagedCatalogItemResponse {

    @JsonProperty("catalogItems")
    private List<CatalogItem> catalogItems;

    @JsonProperty("pageCount")
    private int pageCount;

    @JsonProperty("pageIndex")
    private Integer pageIndex;

    @JsonProperty("correlationId")
    private String correlationId;

    public List<CatalogItem> getCatalogItems() { return catalogItems; }
    public void setCatalogItems(List<CatalogItem> catalogItems) { this.catalogItems = catalogItems; }

    public int getPageCount() { return pageCount; }
    public void setPageCount(int pageCount) { this.pageCount = pageCount; }

    public Integer getPageIndex() { return pageIndex; }
    public void setPageIndex(Integer pageIndex) { this.pageIndex = pageIndex; }

    public String getCorrelationId() { return correlationId; }
    public void setCorrelationId(String correlationId) { this.correlationId = correlationId; }
}