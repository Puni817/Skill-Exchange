package com.skillexchange.data.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.skillexchange.data.model.NeedPost;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class NeedPostDao_Impl implements NeedPostDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<NeedPost> __insertionAdapterOfNeedPost;

  private final SharedSQLiteStatement __preparedStmtOfDeactivatePost;

  public NeedPostDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfNeedPost = new EntityInsertionAdapter<NeedPost>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `need_posts` (`id`,`skillRequired`,`description`,`durationHours`,`urgency`,`authorName`,`authorId`,`createdAt`,`expiresAt`,`isActive`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final NeedPost entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getSkillRequired());
        statement.bindString(3, entity.getDescription());
        statement.bindLong(4, entity.getDurationHours());
        statement.bindString(5, entity.getUrgency());
        statement.bindString(6, entity.getAuthorName());
        statement.bindLong(7, entity.getAuthorId());
        statement.bindLong(8, entity.getCreatedAt());
        statement.bindLong(9, entity.getExpiresAt());
        final int _tmp = entity.isActive() ? 1 : 0;
        statement.bindLong(10, _tmp);
      }
    };
    this.__preparedStmtOfDeactivatePost = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE need_posts SET isActive = 0 WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertPost(final NeedPost post, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfNeedPost.insert(post);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deactivatePost(final int id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeactivatePost.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeactivatePost.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<NeedPost>> getAllActivePosts() {
    final String _sql = "SELECT * FROM need_posts WHERE isActive = 1 ORDER BY CASE urgency WHEN 'Today' THEN 0 WHEN 'This Week' THEN 1 ELSE 2 END, createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"need_posts"}, false, new Callable<List<NeedPost>>() {
      @Override
      @Nullable
      public List<NeedPost> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSkillRequired = CursorUtil.getColumnIndexOrThrow(_cursor, "skillRequired");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfDurationHours = CursorUtil.getColumnIndexOrThrow(_cursor, "durationHours");
          final int _cursorIndexOfUrgency = CursorUtil.getColumnIndexOrThrow(_cursor, "urgency");
          final int _cursorIndexOfAuthorName = CursorUtil.getColumnIndexOrThrow(_cursor, "authorName");
          final int _cursorIndexOfAuthorId = CursorUtil.getColumnIndexOrThrow(_cursor, "authorId");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfExpiresAt = CursorUtil.getColumnIndexOrThrow(_cursor, "expiresAt");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final List<NeedPost> _result = new ArrayList<NeedPost>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final NeedPost _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpSkillRequired;
            _tmpSkillRequired = _cursor.getString(_cursorIndexOfSkillRequired);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final int _tmpDurationHours;
            _tmpDurationHours = _cursor.getInt(_cursorIndexOfDurationHours);
            final String _tmpUrgency;
            _tmpUrgency = _cursor.getString(_cursorIndexOfUrgency);
            final String _tmpAuthorName;
            _tmpAuthorName = _cursor.getString(_cursorIndexOfAuthorName);
            final int _tmpAuthorId;
            _tmpAuthorId = _cursor.getInt(_cursorIndexOfAuthorId);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpExpiresAt;
            _tmpExpiresAt = _cursor.getLong(_cursorIndexOfExpiresAt);
            final boolean _tmpIsActive;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp != 0;
            _item = new NeedPost(_tmpId,_tmpSkillRequired,_tmpDescription,_tmpDurationHours,_tmpUrgency,_tmpAuthorName,_tmpAuthorId,_tmpCreatedAt,_tmpExpiresAt,_tmpIsActive);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<NeedPost>> getPostsBySkill(final String skill) {
    final String _sql = "SELECT * FROM need_posts WHERE isActive = 1 AND skillRequired = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, skill);
    return __db.getInvalidationTracker().createLiveData(new String[] {"need_posts"}, false, new Callable<List<NeedPost>>() {
      @Override
      @Nullable
      public List<NeedPost> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfSkillRequired = CursorUtil.getColumnIndexOrThrow(_cursor, "skillRequired");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfDurationHours = CursorUtil.getColumnIndexOrThrow(_cursor, "durationHours");
          final int _cursorIndexOfUrgency = CursorUtil.getColumnIndexOrThrow(_cursor, "urgency");
          final int _cursorIndexOfAuthorName = CursorUtil.getColumnIndexOrThrow(_cursor, "authorName");
          final int _cursorIndexOfAuthorId = CursorUtil.getColumnIndexOrThrow(_cursor, "authorId");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfExpiresAt = CursorUtil.getColumnIndexOrThrow(_cursor, "expiresAt");
          final int _cursorIndexOfIsActive = CursorUtil.getColumnIndexOrThrow(_cursor, "isActive");
          final List<NeedPost> _result = new ArrayList<NeedPost>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final NeedPost _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpSkillRequired;
            _tmpSkillRequired = _cursor.getString(_cursorIndexOfSkillRequired);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final int _tmpDurationHours;
            _tmpDurationHours = _cursor.getInt(_cursorIndexOfDurationHours);
            final String _tmpUrgency;
            _tmpUrgency = _cursor.getString(_cursorIndexOfUrgency);
            final String _tmpAuthorName;
            _tmpAuthorName = _cursor.getString(_cursorIndexOfAuthorName);
            final int _tmpAuthorId;
            _tmpAuthorId = _cursor.getInt(_cursorIndexOfAuthorId);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpExpiresAt;
            _tmpExpiresAt = _cursor.getLong(_cursorIndexOfExpiresAt);
            final boolean _tmpIsActive;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsActive);
            _tmpIsActive = _tmp != 0;
            _item = new NeedPost(_tmpId,_tmpSkillRequired,_tmpDescription,_tmpDurationHours,_tmpUrgency,_tmpAuthorName,_tmpAuthorId,_tmpCreatedAt,_tmpExpiresAt,_tmpIsActive);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
