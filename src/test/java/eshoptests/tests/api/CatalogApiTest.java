package eshoptests.tests.api;

import eshoptests.api.models.catalog.*;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class CatalogApiTest extends BaseApiTest {

    // ══════════════════════════════════════════════════════════
    // READ TESTS (AllowAnonymous)
    // ══════════════════════════════════════════════════════════

    @Test(description = "Get catalog items with pagination")
    public void testGetCatalogItemsWithPagination() {
        Response response = catalogApiClient.getCatalogItems(10, 0, null, null);
        response.then().statusCode(200);

        ListPagedCatalogItemResponse paged = response.as(ListPagedCatalogItemResponse.class);
        assertThat(paged.getCatalogItems(), notNullValue());
        assertThat(paged.getCatalogItems().size(), lessThanOrEqualTo(10));
        assertThat(paged.getPageCount(), greaterThanOrEqualTo(1));
    }

    @Test(description = "Get catalog items filtered by brand and type")
    public void testGetCatalogItemsWithFilters() {
        // First get available brands and types
        Response brandsResponse = catalogApiClient.getCatalogBrands();
        brandsResponse.then().statusCode(200);
        ListCatalogBrandsResponse brandsWrapper = brandsResponse.as(ListCatalogBrandsResponse.class);
        List<CatalogBrand> brands = brandsWrapper.getCatalogBrands();

        Response typesResponse = catalogApiClient.getCatalogTypes();
        typesResponse.then().statusCode(200);
        ListCatalogTypesResponse typesWrapper = typesResponse.as(ListCatalogTypesResponse.class);
        List<CatalogType> types = typesWrapper.getCatalogTypes();

        if (!brands.isEmpty() && !types.isEmpty()) {
            Response response = catalogApiClient.getCatalogItems(
                    10, 0, brands.get(0).getId(), types.get(0).getId()
            );
            response.then().statusCode(200);

            ListPagedCatalogItemResponse paged = response.as(ListPagedCatalogItemResponse.class);
            assertThat(paged.getCatalogItems(), notNullValue());

            // Verify all returned items match the filter
            for (CatalogItem item : paged.getCatalogItems()) {
                assertThat(item.getCatalogBrandId(), equalTo(brands.get(0).getId()));
                assertThat(item.getCatalogTypeId(), equalTo(types.get(0).getId()));
            }
        }
    }

    @Test(description = "Get catalog items with single item page size")
    public void testGetCatalogItemsSmallPageSize() {
        Response response = catalogApiClient.getCatalogItems(1, 0, null, null);
        response.then().statusCode(200);

        ListPagedCatalogItemResponse paged = response.as(ListPagedCatalogItemResponse.class);
        assertThat(paged.getCatalogItems(), notNullValue());
        assertThat(paged.getCatalogItems().size(), lessThanOrEqualTo(1));
    }

    @Test(description = "Get catalog item by valid ID")
    public void testGetCatalogItemById() {
        Response listResponse = catalogApiClient.getCatalogItems(1, 0, null, null);
        listResponse.then().statusCode(200);

        ListPagedCatalogItemResponse paged = listResponse.as(ListPagedCatalogItemResponse.class);
        List<CatalogItem> items = paged.getCatalogItems();
        if (items == null || items.isEmpty()) {
            return; // Skip if no items seeded
        }

        int itemId = items.get(0).getId();
        Response response = catalogApiClient.getCatalogItemById(itemId);
        response.then().statusCode(200);

        GetByIdCatalogItemResponse wrapper = response.as(GetByIdCatalogItemResponse.class);
        CatalogItem item = wrapper.getCatalogItem();
        assertThat(item, notNullValue());
        assertThat(item.getId(), equalTo(itemId));
        assertThat(item.getName(), notNullValue());
        assertThat(item.getPrice(), greaterThan(BigDecimal.ZERO));
    }

    @Test(description = "Get catalog item by non-existent ID returns 404")
    public void testGetCatalogItemByInvalidId() {
        Response response = catalogApiClient.getCatalogItemById(999999);
        int statusCode = response.getStatusCode();
        assertThat(statusCode, anyOf(equalTo(400), equalTo(404)));
    }

}