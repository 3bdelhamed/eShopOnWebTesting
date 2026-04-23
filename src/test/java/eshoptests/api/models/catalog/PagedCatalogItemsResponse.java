package eshoptests.api.models.catalog;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class PagedCatalogItemsResponse {
    private int pageIndex;
    private int pageSize;
    private int count;
    private List<CatalogItem> data;
}