package com.thesis.babycryapp.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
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
public final class RecordingDao_Impl implements RecordingDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<RecordingEntity> __insertionAdapterOfRecordingEntity;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<RecordingEntity> __deletionAdapterOfRecordingEntity;

  private final EntityDeletionOrUpdateAdapter<RecordingEntity> __updateAdapterOfRecordingEntity;

  private final SharedSQLiteStatement __preparedStmtOfUpdateUploadStatus;

  private final SharedSQLiteStatement __preparedStmtOfUpdateUploadStatusOnly;

  private final SharedSQLiteStatement __preparedStmtOfIncrementRetryCount;

  private final SharedSQLiteStatement __preparedStmtOfUpdateAnnotation;

  private final SharedSQLiteStatement __preparedStmtOfDeleteUploadedLocalFiles;

  public RecordingDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfRecordingEntity = new EntityInsertionAdapter<RecordingEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `recordings` (`cryId`,`timestamp`,`durationSeconds`,`deviceModel`,`androidVersion`,`sampleRate`,`backgroundNoiseDb`,`filePath`,`fileSize`,`annotation`,`customNote`,`uploadStatus`,`driveFileId`,`retryCount`,`energyThresholdUsed`,`preBufferSeconds`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final RecordingEntity entity) {
        if (entity.getCryId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getCryId());
        }
        statement.bindLong(2, entity.getTimestamp());
        statement.bindDouble(3, entity.getDurationSeconds());
        if (entity.getDeviceModel() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getDeviceModel());
        }
        statement.bindLong(5, entity.getAndroidVersion());
        statement.bindLong(6, entity.getSampleRate());
        statement.bindDouble(7, entity.getBackgroundNoiseDb());
        if (entity.getFilePath() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getFilePath());
        }
        statement.bindLong(9, entity.getFileSize());
        final String _tmp = __converters.fromCryType(entity.getAnnotation());
        if (_tmp == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, _tmp);
        }
        if (entity.getCustomNote() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getCustomNote());
        }
        final String _tmp_1 = __converters.fromUploadStatus(entity.getUploadStatus());
        if (_tmp_1 == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, _tmp_1);
        }
        if (entity.getDriveFileId() == null) {
          statement.bindNull(13);
        } else {
          statement.bindString(13, entity.getDriveFileId());
        }
        statement.bindLong(14, entity.getRetryCount());
        statement.bindDouble(15, entity.getEnergyThresholdUsed());
        statement.bindDouble(16, entity.getPreBufferSeconds());
      }
    };
    this.__deletionAdapterOfRecordingEntity = new EntityDeletionOrUpdateAdapter<RecordingEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `recordings` WHERE `cryId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final RecordingEntity entity) {
        if (entity.getCryId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getCryId());
        }
      }
    };
    this.__updateAdapterOfRecordingEntity = new EntityDeletionOrUpdateAdapter<RecordingEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `recordings` SET `cryId` = ?,`timestamp` = ?,`durationSeconds` = ?,`deviceModel` = ?,`androidVersion` = ?,`sampleRate` = ?,`backgroundNoiseDb` = ?,`filePath` = ?,`fileSize` = ?,`annotation` = ?,`customNote` = ?,`uploadStatus` = ?,`driveFileId` = ?,`retryCount` = ?,`energyThresholdUsed` = ?,`preBufferSeconds` = ? WHERE `cryId` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final RecordingEntity entity) {
        if (entity.getCryId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getCryId());
        }
        statement.bindLong(2, entity.getTimestamp());
        statement.bindDouble(3, entity.getDurationSeconds());
        if (entity.getDeviceModel() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getDeviceModel());
        }
        statement.bindLong(5, entity.getAndroidVersion());
        statement.bindLong(6, entity.getSampleRate());
        statement.bindDouble(7, entity.getBackgroundNoiseDb());
        if (entity.getFilePath() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getFilePath());
        }
        statement.bindLong(9, entity.getFileSize());
        final String _tmp = __converters.fromCryType(entity.getAnnotation());
        if (_tmp == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, _tmp);
        }
        if (entity.getCustomNote() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getCustomNote());
        }
        final String _tmp_1 = __converters.fromUploadStatus(entity.getUploadStatus());
        if (_tmp_1 == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, _tmp_1);
        }
        if (entity.getDriveFileId() == null) {
          statement.bindNull(13);
        } else {
          statement.bindString(13, entity.getDriveFileId());
        }
        statement.bindLong(14, entity.getRetryCount());
        statement.bindDouble(15, entity.getEnergyThresholdUsed());
        statement.bindDouble(16, entity.getPreBufferSeconds());
        if (entity.getCryId() == null) {
          statement.bindNull(17);
        } else {
          statement.bindString(17, entity.getCryId());
        }
      }
    };
    this.__preparedStmtOfUpdateUploadStatus = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE recordings SET uploadStatus = ?, driveFileId = ? WHERE cryId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateUploadStatusOnly = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE recordings SET uploadStatus = ? WHERE cryId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfIncrementRetryCount = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE recordings SET retryCount = retryCount + 1 WHERE cryId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateAnnotation = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE recordings SET annotation = ?, customNote = ? WHERE cryId = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteUploadedLocalFiles = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM recordings WHERE uploadStatus = 'UPLOADED' AND filePath IS NOT NULL";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final RecordingEntity recording,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfRecordingEntity.insert(recording);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final RecordingEntity recording,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfRecordingEntity.handle(recording);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final RecordingEntity recording,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfRecordingEntity.handle(recording);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateUploadStatus(final String id, final UploadStatus status, final String fileId,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateUploadStatus.acquire();
        int _argIndex = 1;
        final String _tmp = __converters.fromUploadStatus(status);
        if (_tmp == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, _tmp);
        }
        _argIndex = 2;
        if (fileId == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, fileId);
        }
        _argIndex = 3;
        if (id == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, id);
        }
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
          __preparedStmtOfUpdateUploadStatus.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateUploadStatusOnly(final String id, final UploadStatus status,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateUploadStatusOnly.acquire();
        int _argIndex = 1;
        final String _tmp = __converters.fromUploadStatus(status);
        if (_tmp == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, _tmp);
        }
        _argIndex = 2;
        if (id == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, id);
        }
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
          __preparedStmtOfUpdateUploadStatusOnly.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object incrementRetryCount(final String id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfIncrementRetryCount.acquire();
        int _argIndex = 1;
        if (id == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, id);
        }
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
          __preparedStmtOfIncrementRetryCount.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateAnnotation(final String id, final CryType annotation, final String customNote,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateAnnotation.acquire();
        int _argIndex = 1;
        final String _tmp = __converters.fromCryType(annotation);
        if (_tmp == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, _tmp);
        }
        _argIndex = 2;
        if (customNote == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, customNote);
        }
        _argIndex = 3;
        if (id == null) {
          _stmt.bindNull(_argIndex);
        } else {
          _stmt.bindString(_argIndex, id);
        }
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
          __preparedStmtOfUpdateAnnotation.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteUploadedLocalFiles(final Continuation<? super Integer> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteUploadedLocalFiles.acquire();
        try {
          __db.beginTransaction();
          try {
            final Integer _result = _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return _result;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteUploadedLocalFiles.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<RecordingEntity>> getAllRecordings() {
    final String _sql = "SELECT * FROM recordings ORDER BY timestamp DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"recordings"}, new Callable<List<RecordingEntity>>() {
      @Override
      @NonNull
      public List<RecordingEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfCryId = CursorUtil.getColumnIndexOrThrow(_cursor, "cryId");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfDurationSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "durationSeconds");
          final int _cursorIndexOfDeviceModel = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceModel");
          final int _cursorIndexOfAndroidVersion = CursorUtil.getColumnIndexOrThrow(_cursor, "androidVersion");
          final int _cursorIndexOfSampleRate = CursorUtil.getColumnIndexOrThrow(_cursor, "sampleRate");
          final int _cursorIndexOfBackgroundNoiseDb = CursorUtil.getColumnIndexOrThrow(_cursor, "backgroundNoiseDb");
          final int _cursorIndexOfFilePath = CursorUtil.getColumnIndexOrThrow(_cursor, "filePath");
          final int _cursorIndexOfFileSize = CursorUtil.getColumnIndexOrThrow(_cursor, "fileSize");
          final int _cursorIndexOfAnnotation = CursorUtil.getColumnIndexOrThrow(_cursor, "annotation");
          final int _cursorIndexOfCustomNote = CursorUtil.getColumnIndexOrThrow(_cursor, "customNote");
          final int _cursorIndexOfUploadStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "uploadStatus");
          final int _cursorIndexOfDriveFileId = CursorUtil.getColumnIndexOrThrow(_cursor, "driveFileId");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfEnergyThresholdUsed = CursorUtil.getColumnIndexOrThrow(_cursor, "energyThresholdUsed");
          final int _cursorIndexOfPreBufferSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "preBufferSeconds");
          final List<RecordingEntity> _result = new ArrayList<RecordingEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final RecordingEntity _item;
            final String _tmpCryId;
            if (_cursor.isNull(_cursorIndexOfCryId)) {
              _tmpCryId = null;
            } else {
              _tmpCryId = _cursor.getString(_cursorIndexOfCryId);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final float _tmpDurationSeconds;
            _tmpDurationSeconds = _cursor.getFloat(_cursorIndexOfDurationSeconds);
            final String _tmpDeviceModel;
            if (_cursor.isNull(_cursorIndexOfDeviceModel)) {
              _tmpDeviceModel = null;
            } else {
              _tmpDeviceModel = _cursor.getString(_cursorIndexOfDeviceModel);
            }
            final int _tmpAndroidVersion;
            _tmpAndroidVersion = _cursor.getInt(_cursorIndexOfAndroidVersion);
            final int _tmpSampleRate;
            _tmpSampleRate = _cursor.getInt(_cursorIndexOfSampleRate);
            final float _tmpBackgroundNoiseDb;
            _tmpBackgroundNoiseDb = _cursor.getFloat(_cursorIndexOfBackgroundNoiseDb);
            final String _tmpFilePath;
            if (_cursor.isNull(_cursorIndexOfFilePath)) {
              _tmpFilePath = null;
            } else {
              _tmpFilePath = _cursor.getString(_cursorIndexOfFilePath);
            }
            final long _tmpFileSize;
            _tmpFileSize = _cursor.getLong(_cursorIndexOfFileSize);
            final CryType _tmpAnnotation;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfAnnotation)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfAnnotation);
            }
            _tmpAnnotation = __converters.toCryType(_tmp);
            final String _tmpCustomNote;
            if (_cursor.isNull(_cursorIndexOfCustomNote)) {
              _tmpCustomNote = null;
            } else {
              _tmpCustomNote = _cursor.getString(_cursorIndexOfCustomNote);
            }
            final UploadStatus _tmpUploadStatus;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfUploadStatus)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfUploadStatus);
            }
            _tmpUploadStatus = __converters.toUploadStatus(_tmp_1);
            final String _tmpDriveFileId;
            if (_cursor.isNull(_cursorIndexOfDriveFileId)) {
              _tmpDriveFileId = null;
            } else {
              _tmpDriveFileId = _cursor.getString(_cursorIndexOfDriveFileId);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final float _tmpEnergyThresholdUsed;
            _tmpEnergyThresholdUsed = _cursor.getFloat(_cursorIndexOfEnergyThresholdUsed);
            final float _tmpPreBufferSeconds;
            _tmpPreBufferSeconds = _cursor.getFloat(_cursorIndexOfPreBufferSeconds);
            _item = new RecordingEntity(_tmpCryId,_tmpTimestamp,_tmpDurationSeconds,_tmpDeviceModel,_tmpAndroidVersion,_tmpSampleRate,_tmpBackgroundNoiseDb,_tmpFilePath,_tmpFileSize,_tmpAnnotation,_tmpCustomNote,_tmpUploadStatus,_tmpDriveFileId,_tmpRetryCount,_tmpEnergyThresholdUsed,_tmpPreBufferSeconds);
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
  public Object getPendingUploads(final Continuation<? super List<RecordingEntity>> $completion) {
    final String _sql = "SELECT * FROM recordings WHERE uploadStatus = 'PENDING' OR uploadStatus = 'FAILED' ORDER BY timestamp ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<RecordingEntity>>() {
      @Override
      @NonNull
      public List<RecordingEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfCryId = CursorUtil.getColumnIndexOrThrow(_cursor, "cryId");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfDurationSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "durationSeconds");
          final int _cursorIndexOfDeviceModel = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceModel");
          final int _cursorIndexOfAndroidVersion = CursorUtil.getColumnIndexOrThrow(_cursor, "androidVersion");
          final int _cursorIndexOfSampleRate = CursorUtil.getColumnIndexOrThrow(_cursor, "sampleRate");
          final int _cursorIndexOfBackgroundNoiseDb = CursorUtil.getColumnIndexOrThrow(_cursor, "backgroundNoiseDb");
          final int _cursorIndexOfFilePath = CursorUtil.getColumnIndexOrThrow(_cursor, "filePath");
          final int _cursorIndexOfFileSize = CursorUtil.getColumnIndexOrThrow(_cursor, "fileSize");
          final int _cursorIndexOfAnnotation = CursorUtil.getColumnIndexOrThrow(_cursor, "annotation");
          final int _cursorIndexOfCustomNote = CursorUtil.getColumnIndexOrThrow(_cursor, "customNote");
          final int _cursorIndexOfUploadStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "uploadStatus");
          final int _cursorIndexOfDriveFileId = CursorUtil.getColumnIndexOrThrow(_cursor, "driveFileId");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfEnergyThresholdUsed = CursorUtil.getColumnIndexOrThrow(_cursor, "energyThresholdUsed");
          final int _cursorIndexOfPreBufferSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "preBufferSeconds");
          final List<RecordingEntity> _result = new ArrayList<RecordingEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final RecordingEntity _item;
            final String _tmpCryId;
            if (_cursor.isNull(_cursorIndexOfCryId)) {
              _tmpCryId = null;
            } else {
              _tmpCryId = _cursor.getString(_cursorIndexOfCryId);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final float _tmpDurationSeconds;
            _tmpDurationSeconds = _cursor.getFloat(_cursorIndexOfDurationSeconds);
            final String _tmpDeviceModel;
            if (_cursor.isNull(_cursorIndexOfDeviceModel)) {
              _tmpDeviceModel = null;
            } else {
              _tmpDeviceModel = _cursor.getString(_cursorIndexOfDeviceModel);
            }
            final int _tmpAndroidVersion;
            _tmpAndroidVersion = _cursor.getInt(_cursorIndexOfAndroidVersion);
            final int _tmpSampleRate;
            _tmpSampleRate = _cursor.getInt(_cursorIndexOfSampleRate);
            final float _tmpBackgroundNoiseDb;
            _tmpBackgroundNoiseDb = _cursor.getFloat(_cursorIndexOfBackgroundNoiseDb);
            final String _tmpFilePath;
            if (_cursor.isNull(_cursorIndexOfFilePath)) {
              _tmpFilePath = null;
            } else {
              _tmpFilePath = _cursor.getString(_cursorIndexOfFilePath);
            }
            final long _tmpFileSize;
            _tmpFileSize = _cursor.getLong(_cursorIndexOfFileSize);
            final CryType _tmpAnnotation;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfAnnotation)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfAnnotation);
            }
            _tmpAnnotation = __converters.toCryType(_tmp);
            final String _tmpCustomNote;
            if (_cursor.isNull(_cursorIndexOfCustomNote)) {
              _tmpCustomNote = null;
            } else {
              _tmpCustomNote = _cursor.getString(_cursorIndexOfCustomNote);
            }
            final UploadStatus _tmpUploadStatus;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfUploadStatus)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfUploadStatus);
            }
            _tmpUploadStatus = __converters.toUploadStatus(_tmp_1);
            final String _tmpDriveFileId;
            if (_cursor.isNull(_cursorIndexOfDriveFileId)) {
              _tmpDriveFileId = null;
            } else {
              _tmpDriveFileId = _cursor.getString(_cursorIndexOfDriveFileId);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final float _tmpEnergyThresholdUsed;
            _tmpEnergyThresholdUsed = _cursor.getFloat(_cursorIndexOfEnergyThresholdUsed);
            final float _tmpPreBufferSeconds;
            _tmpPreBufferSeconds = _cursor.getFloat(_cursorIndexOfPreBufferSeconds);
            _item = new RecordingEntity(_tmpCryId,_tmpTimestamp,_tmpDurationSeconds,_tmpDeviceModel,_tmpAndroidVersion,_tmpSampleRate,_tmpBackgroundNoiseDb,_tmpFilePath,_tmpFileSize,_tmpAnnotation,_tmpCustomNote,_tmpUploadStatus,_tmpDriveFileId,_tmpRetryCount,_tmpEnergyThresholdUsed,_tmpPreBufferSeconds);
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

  @Override
  public Object getById(final String id, final Continuation<? super RecordingEntity> $completion) {
    final String _sql = "SELECT * FROM recordings WHERE cryId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (id == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, id);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<RecordingEntity>() {
      @Override
      @Nullable
      public RecordingEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfCryId = CursorUtil.getColumnIndexOrThrow(_cursor, "cryId");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfDurationSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "durationSeconds");
          final int _cursorIndexOfDeviceModel = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceModel");
          final int _cursorIndexOfAndroidVersion = CursorUtil.getColumnIndexOrThrow(_cursor, "androidVersion");
          final int _cursorIndexOfSampleRate = CursorUtil.getColumnIndexOrThrow(_cursor, "sampleRate");
          final int _cursorIndexOfBackgroundNoiseDb = CursorUtil.getColumnIndexOrThrow(_cursor, "backgroundNoiseDb");
          final int _cursorIndexOfFilePath = CursorUtil.getColumnIndexOrThrow(_cursor, "filePath");
          final int _cursorIndexOfFileSize = CursorUtil.getColumnIndexOrThrow(_cursor, "fileSize");
          final int _cursorIndexOfAnnotation = CursorUtil.getColumnIndexOrThrow(_cursor, "annotation");
          final int _cursorIndexOfCustomNote = CursorUtil.getColumnIndexOrThrow(_cursor, "customNote");
          final int _cursorIndexOfUploadStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "uploadStatus");
          final int _cursorIndexOfDriveFileId = CursorUtil.getColumnIndexOrThrow(_cursor, "driveFileId");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfEnergyThresholdUsed = CursorUtil.getColumnIndexOrThrow(_cursor, "energyThresholdUsed");
          final int _cursorIndexOfPreBufferSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "preBufferSeconds");
          final RecordingEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpCryId;
            if (_cursor.isNull(_cursorIndexOfCryId)) {
              _tmpCryId = null;
            } else {
              _tmpCryId = _cursor.getString(_cursorIndexOfCryId);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final float _tmpDurationSeconds;
            _tmpDurationSeconds = _cursor.getFloat(_cursorIndexOfDurationSeconds);
            final String _tmpDeviceModel;
            if (_cursor.isNull(_cursorIndexOfDeviceModel)) {
              _tmpDeviceModel = null;
            } else {
              _tmpDeviceModel = _cursor.getString(_cursorIndexOfDeviceModel);
            }
            final int _tmpAndroidVersion;
            _tmpAndroidVersion = _cursor.getInt(_cursorIndexOfAndroidVersion);
            final int _tmpSampleRate;
            _tmpSampleRate = _cursor.getInt(_cursorIndexOfSampleRate);
            final float _tmpBackgroundNoiseDb;
            _tmpBackgroundNoiseDb = _cursor.getFloat(_cursorIndexOfBackgroundNoiseDb);
            final String _tmpFilePath;
            if (_cursor.isNull(_cursorIndexOfFilePath)) {
              _tmpFilePath = null;
            } else {
              _tmpFilePath = _cursor.getString(_cursorIndexOfFilePath);
            }
            final long _tmpFileSize;
            _tmpFileSize = _cursor.getLong(_cursorIndexOfFileSize);
            final CryType _tmpAnnotation;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfAnnotation)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfAnnotation);
            }
            _tmpAnnotation = __converters.toCryType(_tmp);
            final String _tmpCustomNote;
            if (_cursor.isNull(_cursorIndexOfCustomNote)) {
              _tmpCustomNote = null;
            } else {
              _tmpCustomNote = _cursor.getString(_cursorIndexOfCustomNote);
            }
            final UploadStatus _tmpUploadStatus;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfUploadStatus)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfUploadStatus);
            }
            _tmpUploadStatus = __converters.toUploadStatus(_tmp_1);
            final String _tmpDriveFileId;
            if (_cursor.isNull(_cursorIndexOfDriveFileId)) {
              _tmpDriveFileId = null;
            } else {
              _tmpDriveFileId = _cursor.getString(_cursorIndexOfDriveFileId);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final float _tmpEnergyThresholdUsed;
            _tmpEnergyThresholdUsed = _cursor.getFloat(_cursorIndexOfEnergyThresholdUsed);
            final float _tmpPreBufferSeconds;
            _tmpPreBufferSeconds = _cursor.getFloat(_cursorIndexOfPreBufferSeconds);
            _result = new RecordingEntity(_tmpCryId,_tmpTimestamp,_tmpDurationSeconds,_tmpDeviceModel,_tmpAndroidVersion,_tmpSampleRate,_tmpBackgroundNoiseDb,_tmpFilePath,_tmpFileSize,_tmpAnnotation,_tmpCustomNote,_tmpUploadStatus,_tmpDriveFileId,_tmpRetryCount,_tmpEnergyThresholdUsed,_tmpPreBufferSeconds);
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

  @Override
  public Flow<Integer> getTotalCount() {
    final String _sql = "SELECT COUNT(*) FROM recordings";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"recordings"}, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
          } else {
            _result = null;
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
  public Flow<Integer> getUploadedCount() {
    final String _sql = "SELECT COUNT(*) FROM recordings WHERE uploadStatus = 'UPLOADED'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"recordings"}, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
          } else {
            _result = null;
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
  public Object getLatestUnannotated(final Continuation<? super RecordingEntity> $completion) {
    final String _sql = "SELECT * FROM recordings WHERE annotation IS NULL ORDER BY timestamp DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<RecordingEntity>() {
      @Override
      @Nullable
      public RecordingEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfCryId = CursorUtil.getColumnIndexOrThrow(_cursor, "cryId");
          final int _cursorIndexOfTimestamp = CursorUtil.getColumnIndexOrThrow(_cursor, "timestamp");
          final int _cursorIndexOfDurationSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "durationSeconds");
          final int _cursorIndexOfDeviceModel = CursorUtil.getColumnIndexOrThrow(_cursor, "deviceModel");
          final int _cursorIndexOfAndroidVersion = CursorUtil.getColumnIndexOrThrow(_cursor, "androidVersion");
          final int _cursorIndexOfSampleRate = CursorUtil.getColumnIndexOrThrow(_cursor, "sampleRate");
          final int _cursorIndexOfBackgroundNoiseDb = CursorUtil.getColumnIndexOrThrow(_cursor, "backgroundNoiseDb");
          final int _cursorIndexOfFilePath = CursorUtil.getColumnIndexOrThrow(_cursor, "filePath");
          final int _cursorIndexOfFileSize = CursorUtil.getColumnIndexOrThrow(_cursor, "fileSize");
          final int _cursorIndexOfAnnotation = CursorUtil.getColumnIndexOrThrow(_cursor, "annotation");
          final int _cursorIndexOfCustomNote = CursorUtil.getColumnIndexOrThrow(_cursor, "customNote");
          final int _cursorIndexOfUploadStatus = CursorUtil.getColumnIndexOrThrow(_cursor, "uploadStatus");
          final int _cursorIndexOfDriveFileId = CursorUtil.getColumnIndexOrThrow(_cursor, "driveFileId");
          final int _cursorIndexOfRetryCount = CursorUtil.getColumnIndexOrThrow(_cursor, "retryCount");
          final int _cursorIndexOfEnergyThresholdUsed = CursorUtil.getColumnIndexOrThrow(_cursor, "energyThresholdUsed");
          final int _cursorIndexOfPreBufferSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "preBufferSeconds");
          final RecordingEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpCryId;
            if (_cursor.isNull(_cursorIndexOfCryId)) {
              _tmpCryId = null;
            } else {
              _tmpCryId = _cursor.getString(_cursorIndexOfCryId);
            }
            final long _tmpTimestamp;
            _tmpTimestamp = _cursor.getLong(_cursorIndexOfTimestamp);
            final float _tmpDurationSeconds;
            _tmpDurationSeconds = _cursor.getFloat(_cursorIndexOfDurationSeconds);
            final String _tmpDeviceModel;
            if (_cursor.isNull(_cursorIndexOfDeviceModel)) {
              _tmpDeviceModel = null;
            } else {
              _tmpDeviceModel = _cursor.getString(_cursorIndexOfDeviceModel);
            }
            final int _tmpAndroidVersion;
            _tmpAndroidVersion = _cursor.getInt(_cursorIndexOfAndroidVersion);
            final int _tmpSampleRate;
            _tmpSampleRate = _cursor.getInt(_cursorIndexOfSampleRate);
            final float _tmpBackgroundNoiseDb;
            _tmpBackgroundNoiseDb = _cursor.getFloat(_cursorIndexOfBackgroundNoiseDb);
            final String _tmpFilePath;
            if (_cursor.isNull(_cursorIndexOfFilePath)) {
              _tmpFilePath = null;
            } else {
              _tmpFilePath = _cursor.getString(_cursorIndexOfFilePath);
            }
            final long _tmpFileSize;
            _tmpFileSize = _cursor.getLong(_cursorIndexOfFileSize);
            final CryType _tmpAnnotation;
            final String _tmp;
            if (_cursor.isNull(_cursorIndexOfAnnotation)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getString(_cursorIndexOfAnnotation);
            }
            _tmpAnnotation = __converters.toCryType(_tmp);
            final String _tmpCustomNote;
            if (_cursor.isNull(_cursorIndexOfCustomNote)) {
              _tmpCustomNote = null;
            } else {
              _tmpCustomNote = _cursor.getString(_cursorIndexOfCustomNote);
            }
            final UploadStatus _tmpUploadStatus;
            final String _tmp_1;
            if (_cursor.isNull(_cursorIndexOfUploadStatus)) {
              _tmp_1 = null;
            } else {
              _tmp_1 = _cursor.getString(_cursorIndexOfUploadStatus);
            }
            _tmpUploadStatus = __converters.toUploadStatus(_tmp_1);
            final String _tmpDriveFileId;
            if (_cursor.isNull(_cursorIndexOfDriveFileId)) {
              _tmpDriveFileId = null;
            } else {
              _tmpDriveFileId = _cursor.getString(_cursorIndexOfDriveFileId);
            }
            final int _tmpRetryCount;
            _tmpRetryCount = _cursor.getInt(_cursorIndexOfRetryCount);
            final float _tmpEnergyThresholdUsed;
            _tmpEnergyThresholdUsed = _cursor.getFloat(_cursorIndexOfEnergyThresholdUsed);
            final float _tmpPreBufferSeconds;
            _tmpPreBufferSeconds = _cursor.getFloat(_cursorIndexOfPreBufferSeconds);
            _result = new RecordingEntity(_tmpCryId,_tmpTimestamp,_tmpDurationSeconds,_tmpDeviceModel,_tmpAndroidVersion,_tmpSampleRate,_tmpBackgroundNoiseDb,_tmpFilePath,_tmpFileSize,_tmpAnnotation,_tmpCustomNote,_tmpUploadStatus,_tmpDriveFileId,_tmpRetryCount,_tmpEnergyThresholdUsed,_tmpPreBufferSeconds);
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
