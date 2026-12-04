/** */
package com.strandls.activity.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.strandls.activity.pojo.Activity;
import com.strandls.activity.util.AbstractDAO;

import jakarta.inject.Inject;

/**
 * @author Abhishek Rudra
 */
public class ActivityDao extends AbstractDAO<Activity, Long> {

	private final Logger logger = LoggerFactory.getLogger(ActivityDao.class);

	private static final int JDBC_BATCH_SIZE = 50;

	/**
	 * @param sessionFactory
	 */
	@Inject
	protected ActivityDao(SessionFactory sessionFactory) {
		super(sessionFactory);
	}

	/**
	 * Saves all the activities in one transaction, with JDBC batching. Either all
	 * are saved or none.
	 *
	 * @return how many were saved
	 */
	public int saveAll(List<Activity> activities) {
		if (activities == null || activities.isEmpty()) {
			return 0;
		}
		try (Session session = sessionFactory.openSession()) {
			session.setJdbcBatchSize(JDBC_BATCH_SIZE);
			Transaction tx = null;
			try {
				tx = session.beginTransaction();
				int i = 0;
				for (Activity activity : activities) {
					session.save(activity);
					if (++i % JDBC_BATCH_SIZE == 0) {
						// send this batch and keep the session small
						session.flush();
						session.clear();
					}
				}
				tx.commit();
			} catch (Exception e) {
				if (tx != null)
					tx.rollback();
				throw e;
			}
		}
		return activities.size();
	}

	@Override
	public Activity findById(Long id) {
		Session session = sessionFactory.openSession();
		Activity entity = null;
		try {
			entity = session.get(Activity.class, id);
		} catch (Exception e) {
			logger.error(e.getMessage());
		} finally {
			session.close();
		}
		return entity;
	}

	@SuppressWarnings("unchecked")
	public List<Activity> findByObjectId(String objectType, Long id, String offset, String limit) {

		String qry = "from Activity a where a.rootHolderType = :objectType and a.rootHolderId = :id"
				+ " and (a.activityHolderId not in (select id from Comments c where c.rootHolderId = :id and c.rootHolderType = :objectType"
				+ " and c.isDeleted = true)"
				+ " or activityDescription = \'Deleted a comment\' or activityHolderId is null )"
				+ " order by a.lastUpdated desc";

		Session session = sessionFactory.openSession();
		List<Activity> result = null;
		try {
			Query<Activity> query = session.createQuery(qry);
			query.setParameter("objectType", objectType);
			query.setParameter("id", id);
			query.setFirstResult(Integer.parseInt(offset));
			query.setMaxResults(Integer.parseInt(limit));
			result = query.getResultList();
		} catch (Exception e) {
			logger.error(e.getMessage());
		} finally {
			session.close();
		}
		return result;
	}

	@SuppressWarnings("unchecked")
	public Integer findCommentCount(String objectType, Long objectId) {
		String qry = "from Activity  where rootHolderType = :objectType and rootHolderId = :id and activityType = \'Added a comment\'"
				+ " and activityHolderId in (select id from Comments where rootHolderType = :objectType and rootHolderId = :id and  isDeleted = false)";
		Session session = sessionFactory.openSession();
		Integer commentCount = 0;
		try {
			Query<Activity> query = session.createQuery(qry);
			query.setParameter("objectType", objectType);
			query.setParameter("id", objectId);
			commentCount = query.getResultList().size();

		} catch (Exception e) {
			logger.error(e.getMessage());
		} finally {
			session.close();
		}
		return commentCount;
	}

	@SuppressWarnings("unchecked")
	public Integer findActivityCountByObjectId(String objectType, Long objectId) {
		String qry = "from Activity where rootHolderType = :objectType and rootHolderId = :id";
		Session session = sessionFactory.openSession();
		Integer activityCount = 0;
		try {
			Query<Activity> query = session.createQuery(qry);
			query.setParameter("objectType", objectType);
			query.setParameter("id", objectId);
			activityCount = query.getResultList().size();
		} catch (Exception e) {
			logger.error(e.getMessage());
		} finally {
			session.close();
		}
		return activityCount;
	}

	public List<Activity> findAllObservationActivity(String type, Integer startPosition) {
		Session session = sessionFactory.openSession();
		String qry = "from Activity where rootHolderType = :type order by id";
		List<Activity> result = null;
		try {
			@SuppressWarnings("unchecked")
			Query<Activity> query = session.createQuery(qry);
			query.setFirstResult(startPosition);
			query.setMaxResults(50000);
			query.setParameter("type", type);
			result = query.getResultList();
		} catch (Exception e) {
			logger.error(e.getMessage());
		} finally {
			session.close();
		}

		return result;
	}
}
