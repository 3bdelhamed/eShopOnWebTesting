package eshoptests.api.models;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

/**
 * Generic wrapper that matches eShopOnWeb's paged/collection API responses.
 *
 * The PublicApi wraps list results in an envelope object instead of returning
 * a bare JSON array.  Trying to deserialize such a response into T[] or
 * List<T> directly causes:
 *
 *   MismatchedInputException: Cannot deserialize value of type `T[]`
 *   from Object value (token `JsonToken.START_OBJECT`)
 *
 * Use this class whenever an endpoint returns:
 *   { "pageIndex": 0, "pageSize": 10, "count": 5, "value": [ ... ] }
 *
 * Example usage (Rest-Assured):
 *   PagedResponse<UserDto> page =
 *       response.as(new TypeRef<PagedResponse<UserDto>>() {});
 *   List<UserDto> users = page.getValue();
 *
 * For non-paged collection endpoints that still wrap in { "value": [...] }:
 *   PagedResponse<CatalogBrandDto> brands =
 *       response.as(new TypeRef<PagedResponse<CatalogBrandDto>>() {});
 */
public class PagedResponse<T> {

    @JsonProperty("pageIndex")
    private int pageIndex;

    @JsonProperty("pageSize")
    private int pageSize;

    @JsonProperty("count")
    private int count;

    /** The actual items — mapped from the "value" field in the JSON. */
    @JsonProperty("value")
    private List<T> value;

    // ── constructors ──────────────────────────────────────────────────────────

    public PagedResponse() {}

    public PagedResponse(int pageIndex, int pageSize, int count, List<T> value) {
        this.pageIndex = pageIndex;
        this.pageSize  = pageSize;
        this.count     = count;
        this.value     = value;
    }

    // ── getters / setters ─────────────────────────────────────────────────────

    public int getPageIndex()    { return pageIndex; }
    public int getPageSize()     { return pageSize;  }
    public int getCount()        { return count;     }
    public List<T> getValue()    { return value;     }

    public void setPageIndex(int pageIndex) { this.pageIndex = pageIndex; }
    public void setPageSize(int pageSize)   { this.pageSize  = pageSize;  }
    public void setCount(int count)         { this.count     = count;     }
    public void setValue(List<T> value)     { this.value     = value;     }
}