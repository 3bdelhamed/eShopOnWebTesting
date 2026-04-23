package eshoptests.api.client;

import eshoptests.api.models.catalog.CreateCatalogItemRequest;
import eshoptests.api.models.catalog.UpdateCatalogItemRequest;
import eshoptests.config.TestConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class CatalogApiClient {

    public CatalogApiClient() {
        RestAssured.useRelaxedHTTPSValidation();
    }

    private RequestSpecification baseRequest() {
        return RestAssured.given()
                .baseUri(TestConfig.BASE_API_URL)
                .basePath(TestConfig.API_BASE_PATH)
                .accept(ContentType.JSON);
    }

    private RequestSpecification authRequest(String token) {
        return baseRequest()
                .header("Authorization", "Bearer " + token)
                .contentType(ContentType.JSON);
    }

    // ─── Catalog Items ────────────────────────────────────────

    /**
     * GET /api/catalog-items?pageSize=&pageIndex=&catalogBrandId=&catalogTypeId=
     */
    public Response getCatalogItems(int pageSize, int pageIndex, Integer catalogBrandId, Integer catalogTypeId) {
        RequestSpecification req = baseRequest()
                .queryParam("pageSize", pageSize)
                .queryParam("pageIndex", pageIndex);

        if (catalogBrandId != null) {
            req.queryParam("catalogBrandId", catalogBrandId);
        }
        if (catalogTypeId != null) {
            req.queryParam("catalogTypeId", catalogTypeId);
        }

        return req.get("/catalog-items");
    }

    /**
     * GET /api/catalog-items/{id}
     */
    public Response getCatalogItemById(int id) {
        return baseRequest()
                .get("/catalog-items/{id}", id);
    }

    /**
     * POST /api/catalog-items — Requires Auth (Admin Role)
     */
    public Response createCatalogItem(String token, CreateCatalogItemRequest request) {
        return authRequest(token)
                .body(request)
                .post("/catalog-items");
    }

    /**
     * PUT /api/catalog-items — Requires Auth (Admin Role)
     */
    public Response updateCatalogItem(String token, UpdateCatalogItemRequest request) {
        return authRequest(token)
                .body(request)
                .put("/catalog-items");
    }

    /**
     * DELETE /api/catalog-items/{id} — Requires Auth (Admin Role)
     */
    public Response deleteCatalogItem(String token, int id) {
        return authRequest(token)
                .delete("/catalog-items/{id}", id);
    }

    // ─── Catalog Brands ───────────────────────────────────────

    /**
     * GET /api/catalog-brands — AllowAnonymous
     */
    public Response getCatalogBrands() {
        return baseRequest()
                .get("/catalog-brands");
    }

    // ─── Catalog Types ────────────────────────────────────────

    /**
     * GET /api/catalog-types — AllowAnonymous
     */
    public Response getCatalogTypes() {
        return baseRequest()
                .get("/catalog-types");
    }
}