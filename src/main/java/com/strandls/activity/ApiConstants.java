/** */
package com.strandls.activity;

/**
 * @author Abhishek Rudra
 */
public class ApiConstants {

	/** */
	private ApiConstants() {
		super();
	}

	// -----------------VERSIONING-----------
	public static final String V1 = "/v1";

	// -----------------CONTROLLER PATHS---------
	public static final String SERVICE = "/service";
	public static final String PING = "/ping";
	public static final String IBP = "/ibp";
	public static final String LOG = "/log";
	public static final String COMMENT = "/comment";
	public static final String ADD = "/add";
	public static final String DELETE = "/delete";
	public static final String MIGRATE = "/migrate";
	public static final String SENDMAIL = "/sendmail";
	public static final String USERGROUP = "/userGroup";
	public static final String COUNT = "/count";
	public static final String DOCUMENT = "/document";
	public static final String DATATABLE = "/datatable";
	public static final String SPECIES = "/species";
	public static final String TAXONOMY = "/taxonomy";
	public static final String CCA = "/cca";
	public static final String REQUESTMAIL = "/requestmail";
	public static final String DOWNLOADMAIL = "/downloadmail";
	public static final String ODK = "/odk";
	public static final String CROPCERT = "/cropcert";
	public static final String PAGE = "/page";
	public static final String BULK = "/bulk";

	/** Most activities one bulk logging request may carry. */
	public static final int BULK_LIMIT = 1000;
	public static final String BULK = "/bulk";

}
