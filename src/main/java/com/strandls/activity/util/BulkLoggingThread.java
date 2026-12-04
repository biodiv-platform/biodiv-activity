/**
 * 
 */
package com.strandls.activity.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import javax.servlet.http.HttpServletRequest;
import javax.ws.rs.core.HttpHeaders;

import org.pac4j.core.profile.CommonProfile;

import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * @author Mekala Rishitha Ravi
 *
 */
public class BulkLoggingThread implements Runnable {

	private HttpServletRequest request;
	private Long userId;
	private String taxonIds;

	/**
	 * 
	 */
	public BulkLoggingThread(HttpServletRequest request, Long userId, String taxonIds) {
		super();
		
		this.request = request;
		this.userId = userId;
		this.taxonIds = taxonIds;
	}

	@Override
	public void run() {
		List<Long> tIds = new ArrayList<Long>();
		tIds.addAll(
				Arrays.stream(taxonIds.split(",")).map(Long::valueOf).collect(Collectors.toList()));
		System.out.println("Start");
	}

}