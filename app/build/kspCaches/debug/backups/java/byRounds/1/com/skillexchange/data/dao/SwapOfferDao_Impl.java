package com.skillexchange.data.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.skillexchange.data.model.SwapOffer;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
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
public final class SwapOfferDao_Impl implements SwapOfferDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SwapOffer> __insertionAdapterOfSwapOffer;

  private final EntityDeletionOrUpdateAdapter<SwapOffer> __updateAdapterOfSwapOffer;

  public SwapOfferDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSwapOffer = new EntityInsertionAdapter<SwapOffer>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `swap_offers` (`id`,`needPostId`,`initiatorId`,`initiatorName`,`skillOffered`,`hoursOffered`,`message`,`status`,`myConfirmed`,`theirConfirmed`,`createdAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SwapOffer entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getNeedPostId());
        statement.bindLong(3, entity.getInitiatorId());
        statement.bindString(4, entity.getInitiatorName());
        statement.bindString(5, entity.getSkillOffered());
        statement.bindLong(6, entity.getHoursOffered());
        statement.bindString(7, entity.getMessage());
        statement.bindString(8, entity.getStatus());
        final int _tmp = entity.getMyConfirmed() ? 1 : 0;
        statement.bindLong(9, _tmp);
        final int _tmp_1 = entity.getTheirConfirmed() ? 1 : 0;
        statement.bindLong(10, _tmp_1);
        statement.bindLong(11, entity.getCreatedAt());
      }
    };
    this.__updateAdapterOfSwapOffer = new EntityDeletionOrUpdateAdapter<SwapOffer>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `swap_offers` SET `id` = ?,`needPostId` = ?,`initiatorId` = ?,`initiatorName` = ?,`skillOffered` = ?,`hoursOffered` = ?,`message` = ?,`status` = ?,`myConfirmed` = ?,`theirConfirmed` = ?,`createdAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SwapOffer entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getNeedPostId());
        statement.bindLong(3, entity.getInitiatorId());
        statement.bindString(4, entity.getInitiatorName());
        statement.bindString(5, entity.getSkillOffered());
        statement.bindLong(6, entity.getHoursOffered());
        statement.bindString(7, entity.getMessage());
        statement.bindString(8, entity.getStatus());
        final int _tmp = entity.getMyConfirmed() ? 1 : 0;
        statement.bindLong(9, _tmp);
        final int _tmp_1 = entity.getTheirConfirmed() ? 1 : 0;
        statement.bindLong(10, _tmp_1);
        statement.bindLong(11, entity.getCreatedAt());
        statement.bindLong(12, entity.getId());
      }
    };
  }

  @Override
  public Object insertOffer(final SwapOffer offer, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfSwapOffer.insertAndReturnId(offer);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateOffer(final SwapOffer offer, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfSwapOffer.handle(offer);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public LiveData<List<SwapOffer>> getMyOffers(final int userId) {
    final String _sql = "SELECT * FROM swap_offers WHERE initiatorId = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    return __db.getInvalidationTracker().createLiveData(new String[] {"swap_offers"}, false, new Callable<List<SwapOffer>>() {
      @Override
      @Nullable
      public List<SwapOffer> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNeedPostId = CursorUtil.getColumnIndexOrThrow(_cursor, "needPostId");
          final int _cursorIndexOfInitiatorId = CursorUtil.getColumnIndexOrThrow(_cursor, "initiatorId");
          final int _cursorIndexOfInitiatorName = CursorUtil.getColumnIndexOrThrow(_cursor, "initiatorName");
          final int _cursorIndexOfSkillOffered = CursorUtil.getColumnIndexOrThrow(_cursor, "skillOffered");
          final int _cursorIndexOfHoursOffered = CursorUtil.getColumnIndexOrThrow(_cursor, "hoursOffered");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfMyConfirmed = CursorUtil.getColumnIndexOrThrow(_cursor, "myConfirmed");
          final int _cursorIndexOfTheirConfirmed = CursorUtil.getColumnIndexOrThrow(_cursor, "theirConfirmed");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final List<SwapOffer> _result = new ArrayList<SwapOffer>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SwapOffer _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpNeedPostId;
            _tmpNeedPostId = _cursor.getInt(_cursorIndexOfNeedPostId);
            final int _tmpInitiatorId;
            _tmpInitiatorId = _cursor.getInt(_cursorIndexOfInitiatorId);
            final String _tmpInitiatorName;
            _tmpInitiatorName = _cursor.getString(_cursorIndexOfInitiatorName);
            final String _tmpSkillOffered;
            _tmpSkillOffered = _cursor.getString(_cursorIndexOfSkillOffered);
            final int _tmpHoursOffered;
            _tmpHoursOffered = _cursor.getInt(_cursorIndexOfHoursOffered);
            final String _tmpMessage;
            _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final boolean _tmpMyConfirmed;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfMyConfirmed);
            _tmpMyConfirmed = _tmp != 0;
            final boolean _tmpTheirConfirmed;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfTheirConfirmed);
            _tmpTheirConfirmed = _tmp_1 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _item = new SwapOffer(_tmpId,_tmpNeedPostId,_tmpInitiatorId,_tmpInitiatorName,_tmpSkillOffered,_tmpHoursOffered,_tmpMessage,_tmpStatus,_tmpMyConfirmed,_tmpTheirConfirmed,_tmpCreatedAt);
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
  public Object getOfferById(final int id, final Continuation<? super SwapOffer> $completion) {
    final String _sql = "SELECT * FROM swap_offers WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<SwapOffer>() {
      @Override
      @Nullable
      public SwapOffer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNeedPostId = CursorUtil.getColumnIndexOrThrow(_cursor, "needPostId");
          final int _cursorIndexOfInitiatorId = CursorUtil.getColumnIndexOrThrow(_cursor, "initiatorId");
          final int _cursorIndexOfInitiatorName = CursorUtil.getColumnIndexOrThrow(_cursor, "initiatorName");
          final int _cursorIndexOfSkillOffered = CursorUtil.getColumnIndexOrThrow(_cursor, "skillOffered");
          final int _cursorIndexOfHoursOffered = CursorUtil.getColumnIndexOrThrow(_cursor, "hoursOffered");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "status");
          final int _cursorIndexOfMyConfirmed = CursorUtil.getColumnIndexOrThrow(_cursor, "myConfirmed");
          final int _cursorIndexOfTheirConfirmed = CursorUtil.getColumnIndexOrThrow(_cursor, "theirConfirmed");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final SwapOffer _result;
          if (_cursor.moveToFirst()) {
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpNeedPostId;
            _tmpNeedPostId = _cursor.getInt(_cursorIndexOfNeedPostId);
            final int _tmpInitiatorId;
            _tmpInitiatorId = _cursor.getInt(_cursorIndexOfInitiatorId);
            final String _tmpInitiatorName;
            _tmpInitiatorName = _cursor.getString(_cursorIndexOfInitiatorName);
            final String _tmpSkillOffered;
            _tmpSkillOffered = _cursor.getString(_cursorIndexOfSkillOffered);
            final int _tmpHoursOffered;
            _tmpHoursOffered = _cursor.getInt(_cursorIndexOfHoursOffered);
            final String _tmpMessage;
            _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            final String _tmpStatus;
            _tmpStatus = _cursor.getString(_cursorIndexOfStatus);
            final boolean _tmpMyConfirmed;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfMyConfirmed);
            _tmpMyConfirmed = _tmp != 0;
            final boolean _tmpTheirConfirmed;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfTheirConfirmed);
            _tmpTheirConfirmed = _tmp_1 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            _result = new SwapOffer(_tmpId,_tmpNeedPostId,_tmpInitiatorId,_tmpInitiatorName,_tmpSkillOffered,_tmpHoursOffered,_tmpMessage,_tmpStatus,_tmpMyConfirmed,_tmpTheirConfirmed,_tmpCreatedAt);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
