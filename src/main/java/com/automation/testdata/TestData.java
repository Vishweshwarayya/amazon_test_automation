package com.automation.testdata;

/**
 * POJO representing a single test data set.
 * Maps directly to a JSON file in src/main/resources/testdata/.
 */
public class TestData {

    private String testName;
    private String searchTerm;
    private int minSearchResultCount;
    private String productNameContains;
    private int quantity;
    private int expectedCartQuantity;
    private String cartItemNameContains;

    public String getTestName() {
        return testName;
    }

    public String getSearchTerm() {
        return searchTerm;
    }

    public int getMinSearchResultCount() {
        return minSearchResultCount;
    }

    public String getProductNameContains() {
        return productNameContains;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getExpectedCartQuantity() {
        return expectedCartQuantity;
    }

    public String getCartItemNameContains() {
        return cartItemNameContains;
    }

    @Override
    public String toString() {
        return testName;
    }
}
