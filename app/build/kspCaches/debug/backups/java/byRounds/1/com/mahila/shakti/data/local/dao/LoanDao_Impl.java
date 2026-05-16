package com.mahila.shakti.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.mahila.shakti.data.local.entity.LoanEntity;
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
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class LoanDao_Impl implements LoanDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<LoanEntity> __insertionAdapterOfLoanEntity;

  private final EntityDeletionOrUpdateAdapter<LoanEntity> __deletionAdapterOfLoanEntity;

  public LoanDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfLoanEntity = new EntityInsertionAdapter<LoanEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `loans` (`id`,`memberId`,`amount`,`interestRate`,`startDate`,`durationMonths`,`amountRepaid`,`isRepaid`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final LoanEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getMemberId());
        statement.bindDouble(3, entity.getAmount());
        statement.bindDouble(4, entity.getInterestRate());
        statement.bindLong(5, entity.getStartDate());
        statement.bindLong(6, entity.getDurationMonths());
        statement.bindDouble(7, entity.getAmountRepaid());
        final int _tmp = entity.isRepaid() ? 1 : 0;
        statement.bindLong(8, _tmp);
      }
    };
    this.__deletionAdapterOfLoanEntity = new EntityDeletionOrUpdateAdapter<LoanEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `loans` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final LoanEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
  }

  @Override
  public Object insert(final LoanEntity loan, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfLoanEntity.insert(loan);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final LoanEntity loan, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfLoanEntity.handle(loan);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<LoanEntity>> getAllLoans() {
    final String _sql = "SELECT * FROM loans";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"loans"}, new Callable<List<LoanEntity>>() {
      @Override
      @NonNull
      public List<LoanEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfMemberId = CursorUtil.getColumnIndexOrThrow(_cursor, "memberId");
          final int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
          final int _cursorIndexOfInterestRate = CursorUtil.getColumnIndexOrThrow(_cursor, "interestRate");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "startDate");
          final int _cursorIndexOfDurationMonths = CursorUtil.getColumnIndexOrThrow(_cursor, "durationMonths");
          final int _cursorIndexOfAmountRepaid = CursorUtil.getColumnIndexOrThrow(_cursor, "amountRepaid");
          final int _cursorIndexOfIsRepaid = CursorUtil.getColumnIndexOrThrow(_cursor, "isRepaid");
          final List<LoanEntity> _result = new ArrayList<LoanEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final LoanEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpMemberId;
            _tmpMemberId = _cursor.getInt(_cursorIndexOfMemberId);
            final double _tmpAmount;
            _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
            final double _tmpInterestRate;
            _tmpInterestRate = _cursor.getDouble(_cursorIndexOfInterestRate);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            final int _tmpDurationMonths;
            _tmpDurationMonths = _cursor.getInt(_cursorIndexOfDurationMonths);
            final double _tmpAmountRepaid;
            _tmpAmountRepaid = _cursor.getDouble(_cursorIndexOfAmountRepaid);
            final boolean _tmpIsRepaid;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsRepaid);
            _tmpIsRepaid = _tmp != 0;
            _item = new LoanEntity(_tmpId,_tmpMemberId,_tmpAmount,_tmpInterestRate,_tmpStartDate,_tmpDurationMonths,_tmpAmountRepaid,_tmpIsRepaid);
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
  public Object getAllLoansOnce(final Continuation<? super List<LoanEntity>> $completion) {
    final String _sql = "SELECT * FROM loans";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<LoanEntity>>() {
      @Override
      @NonNull
      public List<LoanEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfMemberId = CursorUtil.getColumnIndexOrThrow(_cursor, "memberId");
          final int _cursorIndexOfAmount = CursorUtil.getColumnIndexOrThrow(_cursor, "amount");
          final int _cursorIndexOfInterestRate = CursorUtil.getColumnIndexOrThrow(_cursor, "interestRate");
          final int _cursorIndexOfStartDate = CursorUtil.getColumnIndexOrThrow(_cursor, "startDate");
          final int _cursorIndexOfDurationMonths = CursorUtil.getColumnIndexOrThrow(_cursor, "durationMonths");
          final int _cursorIndexOfAmountRepaid = CursorUtil.getColumnIndexOrThrow(_cursor, "amountRepaid");
          final int _cursorIndexOfIsRepaid = CursorUtil.getColumnIndexOrThrow(_cursor, "isRepaid");
          final List<LoanEntity> _result = new ArrayList<LoanEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final LoanEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpMemberId;
            _tmpMemberId = _cursor.getInt(_cursorIndexOfMemberId);
            final double _tmpAmount;
            _tmpAmount = _cursor.getDouble(_cursorIndexOfAmount);
            final double _tmpInterestRate;
            _tmpInterestRate = _cursor.getDouble(_cursorIndexOfInterestRate);
            final long _tmpStartDate;
            _tmpStartDate = _cursor.getLong(_cursorIndexOfStartDate);
            final int _tmpDurationMonths;
            _tmpDurationMonths = _cursor.getInt(_cursorIndexOfDurationMonths);
            final double _tmpAmountRepaid;
            _tmpAmountRepaid = _cursor.getDouble(_cursorIndexOfAmountRepaid);
            final boolean _tmpIsRepaid;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsRepaid);
            _tmpIsRepaid = _tmp != 0;
            _item = new LoanEntity(_tmpId,_tmpMemberId,_tmpAmount,_tmpInterestRate,_tmpStartDate,_tmpDurationMonths,_tmpAmountRepaid,_tmpIsRepaid);
            _result.add(_item);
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
