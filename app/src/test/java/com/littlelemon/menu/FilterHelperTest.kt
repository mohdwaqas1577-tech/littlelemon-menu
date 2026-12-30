package com.littlelemon.menu

import org.junit.Assert.assertEquals
import org.junit.Test

class FilterHelperTest {
    @Test
    fun filterProducts_returnsOnlyDrinks() {
        val tea = ProductItem("Black tea", 3.0, "Drinks", 0)
        val soup = ProductItem("Onion soup", 12.0, "Food", 0)
        val result = FilterHelper().filterProducts(FilterType.Drinks, listOf(tea, soup))
        assertEquals(listOf(tea), result)
    }
}
