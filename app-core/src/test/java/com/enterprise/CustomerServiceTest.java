
package com.enterprise;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CustomerServiceTest {

    @Test
    void testCustomerName() {

        CustomerService service = new CustomerService();

        assertEquals(
            "Enterprise Customer",
            service.getCustomerName()
        );
    }

    @Test
    void testCalculateTotal() {

        CustomerService service = new CustomerService();

        assertEquals(500, service.calculateTotal(100, 5));
    }
}
