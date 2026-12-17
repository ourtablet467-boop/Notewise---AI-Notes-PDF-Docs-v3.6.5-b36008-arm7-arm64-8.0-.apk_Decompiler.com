package ve;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteProgram;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import oa.ba;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e0 extends ba {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f43138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final sd.d f43139c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k0 f43140d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final lo.e0 f43141e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j6.d f43142f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c0 f43143g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SQLiteDatabase f43144h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f43145i;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public e0(Context context, String str, we.f fVar, sd.d dVar, j3.q qVar) {
        try {
            d0 d0Var = new d0(context, dVar, "firestore." + URLEncoder.encode(str, "utf-8") + "." + URLEncoder.encode(fVar.f44202b, "utf-8") + "." + URLEncoder.encode(fVar.f44203c, "utf-8"));
            this.f43143g = new c0(this);
            this.f43138b = d0Var;
            this.f43139c = dVar;
            this.f43140d = new k0(this, dVar);
            this.f43141e = new lo.e0(this, dVar);
            j6.d dVar2 = new j6.d();
            dVar2.f24880b = -1L;
            dVar2.f24881c = this;
            dVar2.f24883e = new m(dVar2, qVar);
            this.f43142f = dVar2;
        } catch (UnsupportedEncodingException e10) {
            throw new AssertionError(e10);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void l(SQLiteProgram sQLiteProgram, Object[] objArr) {
        for (int i11 = 0; i11 < objArr.length; i11++) {
            Object obj = objArr[i11];
            if (obj == null) {
                sQLiteProgram.bindNull(i11 + 1);
            } else if (obj instanceof String) {
                sQLiteProgram.bindString(i11 + 1, (String) obj);
            } else if (obj instanceof Integer) {
                sQLiteProgram.bindLong(i11 + 1, ((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                sQLiteProgram.bindLong(i11 + 1, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                sQLiteProgram.bindDouble(i11 + 1, ((Double) obj).doubleValue());
            } else {
                if (!(obj instanceof byte[])) {
                    la.y.a("Unknown argument %s of type %s", obj, obj.getClass());
                    throw null;
                }
                sQLiteProgram.bindBlob(i11 + 1, (byte[]) obj);
            }
        }
    }

    @Override // oa.ba
    public final a a(se.e eVar) {
        ko.k0 k0Var = new ko.k0();
        k0Var.f26596b = this;
        k0Var.f26597c = this.f43139c;
        String str = eVar.f39298a;
        if (str == null) {
            str = "";
        }
        k0Var.f26598d = str;
        return k0Var;
    }

    @Override // oa.ba
    public final e b(se.e eVar) {
        return new z(this, this.f43139c, eVar);
    }

    @Override // oa.ba
    public final r c(se.e eVar, e eVar2) {
        return new g5.b(this, this.f43139c, eVar, eVar2);
    }

    @Override // oa.ba
    public final s d() {
        return new s5.e(this, 13);
    }

    @Override // oa.ba
    public final v e() {
        return this.f43142f;
    }

    @Override // oa.ba
    public final w f() {
        return this.f43141e;
    }

    @Override // oa.ba
    public final m0 g() {
        return this.f43140d;
    }

    @Override // oa.ba
    public final boolean h() {
        return this.f43145i;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // oa.ba
    public final Object i(String str, cf.t tVar) {
        la.z.a(1, "ba", "Starting transaction: %s", str);
        this.f43144h.beginTransactionWithListener(this.f43143g);
        try {
            Object obj = tVar.get();
            this.f43144h.setTransactionSuccessful();
            this.f43144h.endTransaction();
            return obj;
        } catch (Throwable th2) {
            this.f43144h.endTransaction();
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // oa.ba
    public final void j(Runnable runnable, String str) {
        la.z.a(1, "ba", "Starting transaction: %s", str);
        this.f43144h.beginTransactionWithListener(this.f43143g);
        try {
            runnable.run();
            this.f43144h.setTransactionSuccessful();
            this.f43144h.endTransaction();
        } catch (Throwable th2) {
            this.f43144h.endTransaction();
            throw th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // oa.ba
    public final void k() {
        boolean z5;
        boolean z11 = true;
        la.y.b(!this.f43145i, "SQLitePersistence double-started!", new Object[0]);
        this.f43145i = true;
        try {
            this.f43144h = this.f43138b.getWritableDatabase();
            k0 k0Var = this.f43140d;
            ko.h hVarN = k0Var.f43189a.n("SELECT highest_target_id, highest_listen_sequence_number, last_remote_snapshot_version_seconds, last_remote_snapshot_version_nanos, target_count FROM target_globals LIMIT 1");
            y yVar = new y(k0Var, 2);
            Cursor cursorL = hVarN.l();
            try {
                if (cursorL.moveToFirst()) {
                    yVar.accept(cursorL);
                    cursorL.close();
                    z5 = true;
                } else {
                    cursorL.close();
                    z5 = false;
                }
                if (!z5) {
                    z11 = false;
                }
                la.y.b(z11, "Missing target_globals entry", new Object[0]);
                long j11 = k0Var.f43192d;
                j6.d dVar = this.f43142f;
                dVar.getClass();
                j3.q qVar = new j3.q();
                qVar.f24637a = j11;
                dVar.f24882d = qVar;
            } catch (Throwable th2) {
                if (cursorL != null) {
                    try {
                        cursorL.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
                throw th2;
            }
        } catch (SQLiteDatabaseLockedException e10) {
            throw new RuntimeException("Failed to gain exclusive lock to the Cloud Firestore client's offline persistence. This generally means you are using Cloud Firestore from multiple processes in your app. Keep in mind that multi-process Android apps execute the code in your Application class in all processes, so you may need to avoid initializing Cloud Firestore in your Application class. If you are intentionally using Cloud Firestore from multiple processes, you can only enable offline persistence (that is, call setPersistenceEnabled(true)) in one of them.", e10);
        }
    }

    public final void m(String str, Object... objArr) {
        this.f43144h.execSQL(str, objArr);
    }

    public final ko.h n(String str) {
        return new ko.h(this.f43144h, str);
    }
}
