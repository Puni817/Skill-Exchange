package com.skillexchange.data;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.skillexchange.data.dao.NeedPostDao;
import com.skillexchange.data.dao.NeedPostDao_Impl;
import com.skillexchange.data.dao.NegotiationMessageDao;
import com.skillexchange.data.dao.NegotiationMessageDao_Impl;
import com.skillexchange.data.dao.SkillPointLedgerDao;
import com.skillexchange.data.dao.SkillPointLedgerDao_Impl;
import com.skillexchange.data.dao.SwapOfferDao;
import com.skillexchange.data.dao.SwapOfferDao_Impl;
import com.skillexchange.data.dao.TrustScoreLogDao;
import com.skillexchange.data.dao.TrustScoreLogDao_Impl;
import com.skillexchange.data.dao.UserProfileDao;
import com.skillexchange.data.dao.UserProfileDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile UserProfileDao _userProfileDao;

  private volatile NeedPostDao _needPostDao;

  private volatile SwapOfferDao _swapOfferDao;

  private volatile NegotiationMessageDao _negotiationMessageDao;

  private volatile TrustScoreLogDao _trustScoreLogDao;

  private volatile SkillPointLedgerDao _skillPointLedgerDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `user_profile` (`id` INTEGER NOT NULL, `name` TEXT NOT NULL, `skills` TEXT NOT NULL, `bio` TEXT NOT NULL, `experience` INTEGER NOT NULL, `photoUri` TEXT NOT NULL, `trustScore` INTEGER NOT NULL, `skillPoints` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `need_posts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `skillRequired` TEXT NOT NULL, `description` TEXT NOT NULL, `durationHours` INTEGER NOT NULL, `urgency` TEXT NOT NULL, `authorName` TEXT NOT NULL, `authorId` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `expiresAt` INTEGER NOT NULL, `isActive` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `swap_offers` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `needPostId` INTEGER NOT NULL, `initiatorId` INTEGER NOT NULL, `initiatorName` TEXT NOT NULL, `skillOffered` TEXT NOT NULL, `hoursOffered` INTEGER NOT NULL, `message` TEXT NOT NULL, `status` TEXT NOT NULL, `myConfirmed` INTEGER NOT NULL, `theirConfirmed` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `negotiation_messages` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `swapOfferId` INTEGER NOT NULL, `senderId` INTEGER NOT NULL, `senderName` TEXT NOT NULL, `text` TEXT NOT NULL, `timestamp` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `trust_score_log` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `swapOfferId` INTEGER NOT NULL, `partnerId` INTEGER NOT NULL, `partnerName` TEXT NOT NULL, `userId` INTEGER NOT NULL, `earnedAt` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `skill_point_ledger` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` INTEGER NOT NULL, `description` TEXT NOT NULL, `amount` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '8dddeb318d31abd0ae44663818aa98a2')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `user_profile`");
        db.execSQL("DROP TABLE IF EXISTS `need_posts`");
        db.execSQL("DROP TABLE IF EXISTS `swap_offers`");
        db.execSQL("DROP TABLE IF EXISTS `negotiation_messages`");
        db.execSQL("DROP TABLE IF EXISTS `trust_score_log`");
        db.execSQL("DROP TABLE IF EXISTS `skill_point_ledger`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsUserProfile = new HashMap<String, TableInfo.Column>(8);
        _columnsUserProfile.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("skills", new TableInfo.Column("skills", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("bio", new TableInfo.Column("bio", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("experience", new TableInfo.Column("experience", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("photoUri", new TableInfo.Column("photoUri", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("trustScore", new TableInfo.Column("trustScore", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfile.put("skillPoints", new TableInfo.Column("skillPoints", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUserProfile = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUserProfile = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUserProfile = new TableInfo("user_profile", _columnsUserProfile, _foreignKeysUserProfile, _indicesUserProfile);
        final TableInfo _existingUserProfile = TableInfo.read(db, "user_profile");
        if (!_infoUserProfile.equals(_existingUserProfile)) {
          return new RoomOpenHelper.ValidationResult(false, "user_profile(com.skillexchange.data.model.UserProfile).\n"
                  + " Expected:\n" + _infoUserProfile + "\n"
                  + " Found:\n" + _existingUserProfile);
        }
        final HashMap<String, TableInfo.Column> _columnsNeedPosts = new HashMap<String, TableInfo.Column>(10);
        _columnsNeedPosts.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNeedPosts.put("skillRequired", new TableInfo.Column("skillRequired", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNeedPosts.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNeedPosts.put("durationHours", new TableInfo.Column("durationHours", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNeedPosts.put("urgency", new TableInfo.Column("urgency", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNeedPosts.put("authorName", new TableInfo.Column("authorName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNeedPosts.put("authorId", new TableInfo.Column("authorId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNeedPosts.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNeedPosts.put("expiresAt", new TableInfo.Column("expiresAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNeedPosts.put("isActive", new TableInfo.Column("isActive", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysNeedPosts = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesNeedPosts = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoNeedPosts = new TableInfo("need_posts", _columnsNeedPosts, _foreignKeysNeedPosts, _indicesNeedPosts);
        final TableInfo _existingNeedPosts = TableInfo.read(db, "need_posts");
        if (!_infoNeedPosts.equals(_existingNeedPosts)) {
          return new RoomOpenHelper.ValidationResult(false, "need_posts(com.skillexchange.data.model.NeedPost).\n"
                  + " Expected:\n" + _infoNeedPosts + "\n"
                  + " Found:\n" + _existingNeedPosts);
        }
        final HashMap<String, TableInfo.Column> _columnsSwapOffers = new HashMap<String, TableInfo.Column>(11);
        _columnsSwapOffers.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSwapOffers.put("needPostId", new TableInfo.Column("needPostId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSwapOffers.put("initiatorId", new TableInfo.Column("initiatorId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSwapOffers.put("initiatorName", new TableInfo.Column("initiatorName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSwapOffers.put("skillOffered", new TableInfo.Column("skillOffered", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSwapOffers.put("hoursOffered", new TableInfo.Column("hoursOffered", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSwapOffers.put("message", new TableInfo.Column("message", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSwapOffers.put("status", new TableInfo.Column("status", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSwapOffers.put("myConfirmed", new TableInfo.Column("myConfirmed", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSwapOffers.put("theirConfirmed", new TableInfo.Column("theirConfirmed", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSwapOffers.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSwapOffers = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesSwapOffers = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSwapOffers = new TableInfo("swap_offers", _columnsSwapOffers, _foreignKeysSwapOffers, _indicesSwapOffers);
        final TableInfo _existingSwapOffers = TableInfo.read(db, "swap_offers");
        if (!_infoSwapOffers.equals(_existingSwapOffers)) {
          return new RoomOpenHelper.ValidationResult(false, "swap_offers(com.skillexchange.data.model.SwapOffer).\n"
                  + " Expected:\n" + _infoSwapOffers + "\n"
                  + " Found:\n" + _existingSwapOffers);
        }
        final HashMap<String, TableInfo.Column> _columnsNegotiationMessages = new HashMap<String, TableInfo.Column>(6);
        _columnsNegotiationMessages.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNegotiationMessages.put("swapOfferId", new TableInfo.Column("swapOfferId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNegotiationMessages.put("senderId", new TableInfo.Column("senderId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNegotiationMessages.put("senderName", new TableInfo.Column("senderName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNegotiationMessages.put("text", new TableInfo.Column("text", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsNegotiationMessages.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysNegotiationMessages = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesNegotiationMessages = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoNegotiationMessages = new TableInfo("negotiation_messages", _columnsNegotiationMessages, _foreignKeysNegotiationMessages, _indicesNegotiationMessages);
        final TableInfo _existingNegotiationMessages = TableInfo.read(db, "negotiation_messages");
        if (!_infoNegotiationMessages.equals(_existingNegotiationMessages)) {
          return new RoomOpenHelper.ValidationResult(false, "negotiation_messages(com.skillexchange.data.model.NegotiationMessage).\n"
                  + " Expected:\n" + _infoNegotiationMessages + "\n"
                  + " Found:\n" + _existingNegotiationMessages);
        }
        final HashMap<String, TableInfo.Column> _columnsTrustScoreLog = new HashMap<String, TableInfo.Column>(6);
        _columnsTrustScoreLog.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrustScoreLog.put("swapOfferId", new TableInfo.Column("swapOfferId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrustScoreLog.put("partnerId", new TableInfo.Column("partnerId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrustScoreLog.put("partnerName", new TableInfo.Column("partnerName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrustScoreLog.put("userId", new TableInfo.Column("userId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTrustScoreLog.put("earnedAt", new TableInfo.Column("earnedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTrustScoreLog = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesTrustScoreLog = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoTrustScoreLog = new TableInfo("trust_score_log", _columnsTrustScoreLog, _foreignKeysTrustScoreLog, _indicesTrustScoreLog);
        final TableInfo _existingTrustScoreLog = TableInfo.read(db, "trust_score_log");
        if (!_infoTrustScoreLog.equals(_existingTrustScoreLog)) {
          return new RoomOpenHelper.ValidationResult(false, "trust_score_log(com.skillexchange.data.model.TrustScoreLog).\n"
                  + " Expected:\n" + _infoTrustScoreLog + "\n"
                  + " Found:\n" + _existingTrustScoreLog);
        }
        final HashMap<String, TableInfo.Column> _columnsSkillPointLedger = new HashMap<String, TableInfo.Column>(5);
        _columnsSkillPointLedger.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSkillPointLedger.put("userId", new TableInfo.Column("userId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSkillPointLedger.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSkillPointLedger.put("amount", new TableInfo.Column("amount", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSkillPointLedger.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSkillPointLedger = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesSkillPointLedger = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSkillPointLedger = new TableInfo("skill_point_ledger", _columnsSkillPointLedger, _foreignKeysSkillPointLedger, _indicesSkillPointLedger);
        final TableInfo _existingSkillPointLedger = TableInfo.read(db, "skill_point_ledger");
        if (!_infoSkillPointLedger.equals(_existingSkillPointLedger)) {
          return new RoomOpenHelper.ValidationResult(false, "skill_point_ledger(com.skillexchange.data.model.SkillPointLedger).\n"
                  + " Expected:\n" + _infoSkillPointLedger + "\n"
                  + " Found:\n" + _existingSkillPointLedger);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "8dddeb318d31abd0ae44663818aa98a2", "099acd7f7bd8f98b3e81160596d3f488");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "user_profile","need_posts","swap_offers","negotiation_messages","trust_score_log","skill_point_ledger");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `user_profile`");
      _db.execSQL("DELETE FROM `need_posts`");
      _db.execSQL("DELETE FROM `swap_offers`");
      _db.execSQL("DELETE FROM `negotiation_messages`");
      _db.execSQL("DELETE FROM `trust_score_log`");
      _db.execSQL("DELETE FROM `skill_point_ledger`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(UserProfileDao.class, UserProfileDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(NeedPostDao.class, NeedPostDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(SwapOfferDao.class, SwapOfferDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(NegotiationMessageDao.class, NegotiationMessageDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(TrustScoreLogDao.class, TrustScoreLogDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(SkillPointLedgerDao.class, SkillPointLedgerDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public UserProfileDao userProfileDao() {
    if (_userProfileDao != null) {
      return _userProfileDao;
    } else {
      synchronized(this) {
        if(_userProfileDao == null) {
          _userProfileDao = new UserProfileDao_Impl(this);
        }
        return _userProfileDao;
      }
    }
  }

  @Override
  public NeedPostDao needPostDao() {
    if (_needPostDao != null) {
      return _needPostDao;
    } else {
      synchronized(this) {
        if(_needPostDao == null) {
          _needPostDao = new NeedPostDao_Impl(this);
        }
        return _needPostDao;
      }
    }
  }

  @Override
  public SwapOfferDao swapOfferDao() {
    if (_swapOfferDao != null) {
      return _swapOfferDao;
    } else {
      synchronized(this) {
        if(_swapOfferDao == null) {
          _swapOfferDao = new SwapOfferDao_Impl(this);
        }
        return _swapOfferDao;
      }
    }
  }

  @Override
  public NegotiationMessageDao negotiationMessageDao() {
    if (_negotiationMessageDao != null) {
      return _negotiationMessageDao;
    } else {
      synchronized(this) {
        if(_negotiationMessageDao == null) {
          _negotiationMessageDao = new NegotiationMessageDao_Impl(this);
        }
        return _negotiationMessageDao;
      }
    }
  }

  @Override
  public TrustScoreLogDao trustScoreLogDao() {
    if (_trustScoreLogDao != null) {
      return _trustScoreLogDao;
    } else {
      synchronized(this) {
        if(_trustScoreLogDao == null) {
          _trustScoreLogDao = new TrustScoreLogDao_Impl(this);
        }
        return _trustScoreLogDao;
      }
    }
  }

  @Override
  public SkillPointLedgerDao skillPointLedgerDao() {
    if (_skillPointLedgerDao != null) {
      return _skillPointLedgerDao;
    } else {
      synchronized(this) {
        if(_skillPointLedgerDao == null) {
          _skillPointLedgerDao = new SkillPointLedgerDao_Impl(this);
        }
        return _skillPointLedgerDao;
      }
    }
  }
}
