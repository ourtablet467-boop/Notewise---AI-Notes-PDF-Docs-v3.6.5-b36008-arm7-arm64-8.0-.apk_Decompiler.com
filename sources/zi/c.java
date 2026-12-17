package zi;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.SystemClock;
import be.s1;
import c3.lLkm.QMGcFKCmWznq;
import com.onesignal.session.internal.outcomes.impl.o;
import com.onesignal.user.internal.operations.impl.executors.jQz.pXMeoIIoiRI;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import k50.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lr.JO.FNWFiOIt;
import xh.ILq.ctspoNwSI;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class c extends SQLiteOpenHelper implements yi.c {
    private static final String COMMA_SEP = ",";
    private static final String DATABASE_NAME = "OneSignal.db";
    private static final int DB_OPEN_RETRY_BACKOFF = 400;
    private static final int DB_OPEN_RETRY_MAX = 5;
    private static final int DB_VERSION = 9;
    public static final int DEFAULT_TTL_IF_NOT_IN_PAYLOAD = 259200;
    private static final String FLOAT_TYPE = " FLOAT";
    private static final String INTEGER_PRIMARY_KEY_TYPE = " INTEGER PRIMARY KEY";
    private static final String INT_TYPE = " INTEGER";
    private static final String SQL_CREATE_ENTRIES = "CREATE TABLE notification (_id INTEGER PRIMARY KEY,notification_id TEXT,android_notification_id INTEGER,group_id TEXT,collapse_id TEXT,is_summary INTEGER DEFAULT 0,opened INTEGER DEFAULT 0,dismissed INTEGER DEFAULT 0,title TEXT,message TEXT,full_data TEXT,created_time TIMESTAMP DEFAULT (strftime('%s', 'now')),expire_time TIMESTAMP);";
    private static final String SQL_CREATE_IN_APP_MESSAGE_ENTRIES = "CREATE TABLE in_app_message (_id INTEGER PRIMARY KEY,display_quantity INTEGER,last_display INTEGER,message_id TEXT,displayed_in_session INTEGER,click_ids TEXT);";
    private static final String TEXT_TYPE = " TEXT";
    private static final String TIMESTAMP_TYPE = " TIMESTAMP";
    private final o _outcomeTableProvider;
    public static final a Companion = new a(null);
    private static final Object LOCK = new Object();
    private static final String[] SQL_INDEX_ENTRIES = {"CREATE INDEX notification_notification_id_idx ON notification(notification_id); ", "CREATE INDEX notification_android_notification_id_idx ON notification(android_notification_id); ", "CREATE INDEX notification_group_id_idx ON notification(group_id); ", "CREATE INDEX notification_collapse_id_idx ON notification(collapse_id); ", "CREATE INDEX notification_created_time_idx ON notification(created_time); ", "CREATE INDEX notification_expire_time_idx ON notification(expire_time); "};

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ c(o oVar, Context context, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(oVar, context, (i12 & 4) != 0 ? 9 : i11);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    private final SQLiteDatabase getSQLiteDatabase() {
        SQLiteDatabase writableDatabase;
        synchronized (LOCK) {
            try {
                try {
                    try {
                        writableDatabase = getWritableDatabase();
                        Intrinsics.checkNotNull(writableDatabase);
                    } catch (SQLiteCantOpenDatabaseException e10) {
                        throw e10;
                    }
                } catch (SQLiteDatabaseLockedException e11) {
                    throw e11;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return writableDatabase;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    private final SQLiteDatabase getSQLiteDatabaseWithRetries() {
        SQLiteDatabase sQLiteDatabase;
        synchronized (LOCK) {
            int i11 = 0;
            while (true) {
                try {
                    try {
                        sQLiteDatabase = getSQLiteDatabase();
                    } catch (SQLiteCantOpenDatabaseException e10) {
                        i11++;
                        if (i11 >= 5) {
                            throw e10;
                        }
                        SystemClock.sleep(i11 * 400);
                    }
                } catch (SQLiteDatabaseLockedException e11) {
                    i11++;
                    if (i11 >= 5) {
                        throw e11;
                    }
                    try {
                        SystemClock.sleep(i11 * 400);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        return sQLiteDatabase;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private final synchronized void internalOnUpgrade(SQLiteDatabase sQLiteDatabase, int i11, int i12) {
        if (i11 < 2 && i12 >= 2) {
            try {
                upgradeToV2(sQLiteDatabase);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (i11 < 3 && i12 >= 3) {
            upgradeToV3(sQLiteDatabase);
        }
        if (i11 < 4 && i12 >= 4) {
            upgradeToV4(sQLiteDatabase);
        }
        if (i11 < 5 && i12 >= 5) {
            upgradeToV5(sQLiteDatabase);
        }
        if (i11 == 5 && i12 >= 6) {
            upgradeFromV5ToV6(sQLiteDatabase);
        }
        if (i11 < 7 && i12 >= 7) {
            upgradeToV7(sQLiteDatabase);
        }
        if (i11 < 8 && i12 >= 8) {
            upgradeToV8(sQLiteDatabase);
        }
        if (i11 < 9 && i12 >= 9) {
            upgradeToV9(sQLiteDatabase);
        }
    }

    private final void safeExecSQL(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.execSQL(str);
        } catch (SQLiteException e10) {
            e10.printStackTrace();
        }
    }

    private final void upgradeFromV5ToV6(SQLiteDatabase sQLiteDatabase) {
        this._outcomeTableProvider.upgradeOutcomeTableRevision1To2(sQLiteDatabase);
    }

    private final void upgradeToV2(SQLiteDatabase sQLiteDatabase) {
        safeExecSQL(sQLiteDatabase, "ALTER TABLE notification ADD COLUMN collapse_id TEXT;");
        safeExecSQL(sQLiteDatabase, "CREATE INDEX notification_group_id_idx ON notification(group_id); ");
    }

    private final void upgradeToV3(SQLiteDatabase sQLiteDatabase) {
        safeExecSQL(sQLiteDatabase, "ALTER TABLE notification ADD COLUMN expire_time TIMESTAMP;");
        safeExecSQL(sQLiteDatabase, "UPDATE notification SET expire_time = created_time + 259200;");
        safeExecSQL(sQLiteDatabase, "CREATE INDEX notification_expire_time_idx ON notification(expire_time); ");
    }

    private final void upgradeToV4(SQLiteDatabase sQLiteDatabase) {
        safeExecSQL(sQLiteDatabase, "CREATE TABLE outcome (_id INTEGER PRIMARY KEY,notification_ids TEXT,name TEXT,session TEXT,params TEXT,timestamp TIMESTAMP);");
    }

    private final void upgradeToV5(SQLiteDatabase sQLiteDatabase) {
        safeExecSQL(sQLiteDatabase, "CREATE TABLE cached_unique_outcome_notification (_id INTEGER PRIMARY KEY,notification_id TEXT,name TEXT);");
        upgradeFromV5ToV6(sQLiteDatabase);
    }

    private final void upgradeToV7(SQLiteDatabase sQLiteDatabase) {
        safeExecSQL(sQLiteDatabase, SQL_CREATE_IN_APP_MESSAGE_ENTRIES);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private final synchronized void upgradeToV8(SQLiteDatabase sQLiteDatabase) {
        try {
            this._outcomeTableProvider.upgradeOutcomeTableRevision2To3(sQLiteDatabase);
            this._outcomeTableProvider.upgradeCacheOutcomeTableRevision1To2(sQLiteDatabase);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private final void upgradeToV9(SQLiteDatabase sQLiteDatabase) {
        this._outcomeTableProvider.upgradeOutcomeTableRevision3To4(sQLiteDatabase);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // yi.c
    public void delete(String table, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(table, "table");
        synchronized (LOCK) {
            try {
                SQLiteDatabase sQLiteDatabaseWithRetries = getSQLiteDatabaseWithRetries();
                try {
                    try {
                        try {
                            sQLiteDatabaseWithRetries.beginTransaction();
                            sQLiteDatabaseWithRetries.delete(table, str, strArr);
                            sQLiteDatabaseWithRetries.setTransactionSuccessful();
                        } catch (Throwable th2) {
                            try {
                                sQLiteDatabaseWithRetries.endTransaction();
                            } catch (SQLiteException e10) {
                                com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e10);
                            } catch (IllegalStateException e11) {
                                com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e11);
                            }
                            throw th2;
                        }
                    } catch (IllegalStateException e12) {
                        com.onesignal.debug.internal.logging.b.error("Error under delete transaction under table: " + table + " with whereClause: " + str + " and whereArgs: " + strArr, e12);
                    }
                } catch (SQLiteException e13) {
                    com.onesignal.debug.internal.logging.b.error("Error deleting on table: " + table + " with whereClause: " + str + " and whereArgs: " + strArr, e13);
                }
                try {
                    try {
                        sQLiteDatabaseWithRetries.endTransaction();
                    } catch (IllegalStateException e14) {
                        com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e14);
                    }
                } catch (SQLiteException e15) {
                    com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e15);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // yi.c
    public void insertOrThrow(String table, String str, ContentValues contentValues) throws SQLException {
        Intrinsics.checkNotNullParameter(table, "table");
        synchronized (LOCK) {
            try {
                SQLiteDatabase sQLiteDatabaseWithRetries = getSQLiteDatabaseWithRetries();
                try {
                    try {
                        try {
                            sQLiteDatabaseWithRetries.beginTransaction();
                            sQLiteDatabaseWithRetries.insertOrThrow(table, str, contentValues);
                            sQLiteDatabaseWithRetries.setTransactionSuccessful();
                        } catch (Throwable th2) {
                            try {
                                sQLiteDatabaseWithRetries.endTransaction();
                            } catch (SQLiteException e10) {
                                com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e10);
                            } catch (IllegalStateException e11) {
                                com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e11);
                            }
                            throw th2;
                        }
                    } catch (IllegalStateException e12) {
                        com.onesignal.debug.internal.logging.b.error("Error under inserting or throw transaction under table: " + table + " with nullColumnHack: " + str + " and values: " + contentValues, e12);
                    }
                } catch (SQLiteException e13) {
                    com.onesignal.debug.internal.logging.b.error("Error inserting or throw on table: " + table + " with nullColumnHack: " + str + " and values: " + contentValues, e13);
                }
                try {
                    try {
                        sQLiteDatabaseWithRetries.endTransaction();
                    } catch (IllegalStateException e14) {
                        com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e14);
                    }
                } catch (SQLiteException e15) {
                    com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e15);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase db2) {
        Intrinsics.checkNotNullParameter(db2, "db");
        db2.execSQL(SQL_CREATE_ENTRIES);
        db2.execSQL("CREATE TABLE outcome (_id INTEGER PRIMARY KEY,notification_influence_type TEXT,iam_influence_type TEXT,notification_ids TEXT,iam_ids TEXT,name TEXT,timestamp TIMESTAMP,weight FLOAT,session_time INTEGER);");
        db2.execSQL("CREATE TABLE cached_unique_outcome (_id INTEGER PRIMARY KEY,channel_influence_id TEXT,channel_type TEXT,name TEXT);");
        db2.execSQL(SQL_CREATE_IN_APP_MESSAGE_ENTRIES);
        for (String str : SQL_INDEX_ENTRIES) {
            db2.execSQL(str);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase db2, int i11, int i12) throws IllegalAccessException, IOException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(db2, "db");
        com.onesignal.debug.internal.logging.b.warn$default("SDK version rolled back! Clearing OneSignal.db as it could be in an unexpected state.", null, 2, null);
        Cursor cursorRawQuery = db2.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null);
        try {
            ArrayList arrayList = new ArrayList(cursorRawQuery.getCount());
            while (cursorRawQuery.moveToNext()) {
                String string = cursorRawQuery.getString(0);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                arrayList.add(string);
            }
            int size = arrayList.size();
            int i13 = 0;
            while (true) {
                while (true) {
                    if (i13 >= size) {
                        cursorRawQuery.close();
                        onCreate(db2);
                        return;
                    }
                    Object obj = arrayList.get(i13);
                    i13++;
                    String str = (String) obj;
                    if (!r.J(str, "sqlite_", false)) {
                        db2.execSQL("DROP TABLE IF EXISTS " + str);
                    }
                }
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                s1.a(cursorRawQuery, th2);
                throw th3;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase db2, int i11, int i12) {
        Intrinsics.checkNotNullParameter(db2, "db");
        com.onesignal.debug.internal.logging.b.debug$default("OneSignal Database onUpgrade from: " + i11 + " to: " + i12, null, 2, null);
        try {
            internalOnUpgrade(db2, i11, i12);
        } catch (SQLiteException e10) {
            com.onesignal.debug.internal.logging.b.error("Error in upgrade, migration may have already run! Skipping!", e10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(o _outcomeTableProvider, Context context, int i11) {
        super(context, DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, i11);
        Intrinsics.checkNotNullParameter(_outcomeTableProvider, "_outcomeTableProvider");
        this._outcomeTableProvider = _outcomeTableProvider;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // yi.c
    public void insert(String table, String str, ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(table, "table");
        synchronized (LOCK) {
            try {
                SQLiteDatabase sQLiteDatabaseWithRetries = getSQLiteDatabaseWithRetries();
                try {
                    try {
                        try {
                            sQLiteDatabaseWithRetries.beginTransaction();
                            sQLiteDatabaseWithRetries.insert(table, str, contentValues);
                            sQLiteDatabaseWithRetries.setTransactionSuccessful();
                        } catch (Throwable th2) {
                            try {
                                try {
                                    sQLiteDatabaseWithRetries.endTransaction();
                                } catch (IllegalStateException e10) {
                                    com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e10);
                                }
                            } catch (SQLiteException e11) {
                                com.onesignal.debug.internal.logging.b.error(QMGcFKCmWznq.CadjkoD, e11);
                            }
                            throw th2;
                        }
                    } catch (IllegalStateException e12) {
                        com.onesignal.debug.internal.logging.b.error("Error under inserting transaction under table: " + table + " with nullColumnHack: " + str + FNWFiOIt.wINmg + contentValues, e12);
                    }
                } catch (SQLiteException e13) {
                    com.onesignal.debug.internal.logging.b.error("Error inserting on table: " + table + " with nullColumnHack: " + str + " and values: " + contentValues, e13);
                }
                try {
                    try {
                        sQLiteDatabaseWithRetries.endTransaction();
                    } catch (SQLiteException e14) {
                        com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e14);
                    }
                } catch (IllegalStateException e15) {
                    com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e15);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // yi.c
    public void query(String table, String[] strArr, String str, String[] strArr2, String str2, String str3, String str4, String str5, d50.a action) throws IllegalAccessException, IOException, InvocationTargetException {
        Cursor cursorQuery;
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(action, "action");
        synchronized (LOCK) {
            try {
                if (str5 == null) {
                    cursorQuery = getSQLiteDatabaseWithRetries().query(table, strArr, str, strArr2, str2, str3, str4);
                    Intrinsics.checkNotNullExpressionValue(cursorQuery, "query(...)");
                } else {
                    cursorQuery = getSQLiteDatabaseWithRetries().query(table, strArr, str, strArr2, str2, str3, str4, str5);
                    Intrinsics.checkNotNullExpressionValue(cursorQuery, pXMeoIIoiRI.jlznzjhLAkY);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        try {
            action.invoke(new zi.a(cursorQuery));
            s1.a(cursorQuery, null);
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                s1.a(cursorQuery, th3);
                throw th4;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // yi.c
    public int update(String table, ContentValues values, String str, String[] strArr) {
        String str2 = ctspoNwSI.zWqTabbtpsKc;
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(values, "values");
        String string = values.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        int iUpdate = 0;
        if (string.length() == 0) {
            return 0;
        }
        synchronized (LOCK) {
            try {
                SQLiteDatabase sQLiteDatabaseWithRetries = getSQLiteDatabaseWithRetries();
                try {
                    try {
                        sQLiteDatabaseWithRetries.beginTransaction();
                        iUpdate = sQLiteDatabaseWithRetries.update(table, values, str, strArr);
                        sQLiteDatabaseWithRetries.setTransactionSuccessful();
                    } catch (Throwable th2) {
                        try {
                            try {
                                sQLiteDatabaseWithRetries.endTransaction();
                            } catch (IllegalStateException e10) {
                                com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e10);
                            }
                        } catch (SQLiteException e11) {
                            com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e11);
                        }
                        throw th2;
                    }
                } catch (SQLiteException e12) {
                    com.onesignal.debug.internal.logging.b.error("Error updating on table: " + table + " with whereClause: " + str + " and whereArgs: " + strArr, e12);
                } catch (IllegalStateException e13) {
                    com.onesignal.debug.internal.logging.b.error(str2 + table + " with whereClause: " + str + " and whereArgs: " + strArr, e13);
                }
                try {
                    sQLiteDatabaseWithRetries.endTransaction();
                } catch (SQLiteException e14) {
                    com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e14);
                } catch (IllegalStateException e15) {
                    com.onesignal.debug.internal.logging.b.error("Error closing transaction! ", e15);
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return iUpdate;
    }
}
