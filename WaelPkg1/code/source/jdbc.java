

// -----( IS Java Code Template v1.2

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
// --- <<IS-END-IMPORTS>> ---

public final class jdbc

{
	// ---( internal utility methods )---

	final static jdbc _instance = new jdbc();

	static jdbc _newInstance() { return new jdbc(); }

	static jdbc _cast(Object o) { return (jdbc)o; }

	// ---( server methods )---




	public static final void manageOrdersValidate (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(manageOrdersValidate)>> ---
		// @sigtype java 3.5
		IDataCursor cursor = pipeline.getCursor();
		
		String customer = IDataUtil.getString(cursor, "customer");
		String product  = IDataUtil.getString(cursor, "product");
		String quantity = IDataUtil.getString(cursor, "quantity");
		String status   = IDataUtil.getString(cursor, "status");
		
		cursor.destroy();
		
		if (customer == null || customer.trim().isEmpty()) {
		    throw new ServiceException("VAL_001: customer is required");
		}
		
		if (product == null || product.trim().isEmpty()) {
		    throw new ServiceException("VAL_002: product is required");
		}
		
		if (quantity == null || quantity.trim().isEmpty()) {
		    throw new ServiceException("VAL_003: quantity is required");
		}
		
		try {
		    int qty = Integer.parseInt(quantity.trim());
		    if (qty <= 0) {
		        throw new ServiceException("VAL_003: quantity must be greater than 0");
		    }
		} catch (NumberFormatException e) {
		    throw new ServiceException("VAL_003: quantity must be a valid number");
		}
		
		if (status == null || 
		    (!status.equals("NEW") && 
		     !status.equals("PENDING") && 
		     !status.equals("DONE"))) {
		    throw new ServiceException("VAL_004: status must be NEW, PENDING or DONE");
		}
		// --- <<IS-END>> ---

                
	}
}

