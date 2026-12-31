package warmups;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RichestCustomerWealthTest {

    @Test
    void returnsTheRichestCustomersWealth(){
        int [][] accounts = new int[][]{{1, 2, 3}, {3, 2, 1}};
        RichestCustomerWealth solver = new RichestCustomerWealth();

        assertEquals(6, solver.maximumWealth(accounts));

    }
    @Test
    void handlesASingleCustomer(){
        int [][] accounts = new int[][]{{7}};
        RichestCustomerWealth solver = new RichestCustomerWealth();

        assertEquals(7, solver.maximumWealth(accounts));

    }

}