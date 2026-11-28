package com.cloudcart.core;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class CartTest {
    @Test public void totalsItems() {
        Cart c = new Cart(); c.add(1250, 2); c.add(499, 1);
        assertEquals(2999, c.totalCents());
    }
}
