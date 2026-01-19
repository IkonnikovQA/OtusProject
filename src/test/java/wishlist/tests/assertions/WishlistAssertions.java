package wishlist.tests.assertions;

import org.junit.jupiter.api.Assertions;
import wishlist.pages.WishlistsPage;

public class WishlistAssertions {
    private final WishlistsPage page;
    
    public WishlistAssertions(WishlistsPage page) {
        this.page = page;
    }
    
    public WishlistAssertions containsWishlist(String wishlistName) {
        boolean found = page.getWishlistTitles().contains(wishlistName);
        Assertions.assertTrue(found, "Список '" + wishlistName + "' не найден на странице");
        return this;
    }
    
    public WishlistAssertions hasCount(int expectedCount) {
        int actualCount = page.getWishlistsCount();
        Assertions.assertEquals(expectedCount, actualCount, 
            "Количество списков не совпадает");
        return this;
    }
    
    public static WishlistAssertions assertThat(WishlistsPage page) {
        return new WishlistAssertions(page);
    }
}