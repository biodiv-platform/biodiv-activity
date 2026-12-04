/** */
package com.strandls.activity.service;

import java.util.List;

import com.strandls.activity.pojo.Activity;
import com.strandls.activity.pojo.ActivityLoggingData;
import com.strandls.activity.pojo.ActivityResult;
import com.strandls.activity.pojo.CCAActivityLogging;
import com.strandls.activity.pojo.CcaPermission;
import com.strandls.activity.pojo.CommentLoggingData;
import com.strandls.activity.pojo.DatatableActivityLogging;
import com.strandls.activity.pojo.DocumentActivityLogging;
import com.strandls.activity.pojo.ODKMailData;
import com.strandls.activity.pojo.PageAcitvityLogging;
import com.strandls.activity.pojo.SpeciesActivityLogging;
import com.strandls.activity.pojo.TaxonomyActivityLogging;
import com.strandls.activity.pojo.UserGroupActivityLogging;

import jakarta.servlet.http.HttpServletRequest;

/**
 * @author Abhishek Rudra
 */
public interface ActivityService {

	public ActivityResult fetchActivityIbp(String objectType, Long objectId, String offset, String limit);

	public Activity logActivities(HttpServletRequest request, Long userId, ActivityLoggingData loggingData);

	public Activity addComment(HttpServletRequest request, Long userId, String commentType,
			CommentLoggingData commentData);

	public String sendObvCreateMail(Long userid, ActivityLoggingData loggingData);

	public Activity logUGActivities(Long userId, UserGroupActivityLogging loggingData);

	public Activity logDocActivities(HttpServletRequest request, Long userId, DocumentActivityLogging loggingData);

	public Activity logSpeciesActivities(HttpServletRequest request, Long userId, SpeciesActivityLogging loggingData);

	/**
	 * Logs many species activities in one transaction, without notification mails.
	 * Entries whose activity type isn't a known species type are skipped, as in
	 * the single call.
	 *
	 * @return how many were saved
	 */
	public Integer logSpeciesActivitiesBulk(Long userId, List<SpeciesActivityLogging> loggingData);

	public Activity logTaxonomyActivities(HttpServletRequest request, Long userId, TaxonomyActivityLogging loggingData);

	/**
	 * Logs many taxonomy activities in one transaction. Entries whose activity type
	 * isn't a known taxonomy type are skipped, as in the single call.
	 *
	 * @return how many were saved
	 */
	public Integer logTaxonomyActivitiesBulk(Long userId, List<TaxonomyActivityLogging> loggingData);

	public Activity logPageActivities(HttpServletRequest request, Long userId, PageAcitvityLogging loggingData);

	public Activity logDatatableActivities(HttpServletRequest request, Long userId,
			DatatableActivityLogging loggingData);

	public Integer activityCount(String objectType, Long objectId);

	public Activity logCCAActivities(HttpServletRequest request, Long userId, CCAActivityLogging ccaActivityLogging);

	public Boolean checkCCARequest(CcaPermission permissionReq);

	public Boolean sendDownloadLink(String authorId, String fileName, String type);

	public Activity removeComment(HttpServletRequest request, Long userId, String commentType,
			CommentLoggingData commentData, String commentId);

	public Boolean odkUserMail(ODKMailData odkMail);

	public Activity logCropcertActivities(HttpServletRequest request, Long userId, Activity loggingData);

	public Boolean sendSpeciesDownloadLink(String userId, String fileName, String type);

}
