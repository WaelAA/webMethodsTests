

// -----( IS Java Code Template v1.2

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
// --- <<IS-END-IMPORTS>> ---

public final class WaelPkg1

{
	// ---( internal utility methods )---

	final static WaelPkg1 _instance = new WaelPkg1();

	static WaelPkg1 _newInstance() { return new WaelPkg1(); }

	static WaelPkg1 _cast(Object o) { return (WaelPkg1)o; }

	// ---( server methods )---




	public static final void javaService2 (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(javaService2)>> ---
		// @sigtype java 3.5
		// [i] field:0:required InString
		// [o] field:0:required OutString
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			String	InString = IDataUtil.getString( pipelineCursor, "InString" );
		pipelineCursor.destroy();
		
		// pipeline
		IDataCursor pipelineCursor_1 = pipeline.getCursor();
		IDataUtil.put( pipelineCursor_1, "OutString", "OutString: " + InString );
		pipelineCursor_1.destroy();
		// --- <<IS-END>> ---

                
	}
}

