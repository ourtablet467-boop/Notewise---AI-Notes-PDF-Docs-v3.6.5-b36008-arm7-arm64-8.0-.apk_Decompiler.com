package nx;

import a9.l;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import at.n0;
import com.google.android.gms.internal.mlkit_vision_digital_ink.qw;
import com.yygg.note.app.jni.pdfiumutility.PdfiumUtilityJNI;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import pn.g;
import t8.i;
import td.f;
import ww.h;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements g, f, b9.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f31066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f31067c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f31068d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f31069e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f31070f;

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, long j11, int i11) {
        this.f31066b = i11;
        this.f31068d = obj;
        this.f31069e = obj2;
        this.f31070f = obj3;
        this.f31067c = j11;
    }

    @Override // td.f
    public ScheduledFuture a(rt.a aVar) {
        switch (this.f31066b) {
            case 1:
                td.e eVar = (td.e) this.f31068d;
                Runnable runnable = (Runnable) this.f31069e;
                return eVar.f40250c.schedule(new td.d(eVar, runnable, aVar, 1), this.f31067c, (TimeUnit) this.f31070f);
            default:
                td.e eVar2 = (td.e) this.f31068d;
                Callable callable = (Callable) this.f31069e;
                return eVar2.f40250c.schedule(new n0(eVar2, callable, aVar, 22), this.f31067c, (TimeUnit) this.f31070f);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // pn.g
    public void d(int i11, h hVar) {
        boolean zHasTextOnPage;
        ArrayList arrayList = (ArrayList) this.f31068d;
        String str = (String) this.f31069e;
        String str2 = (String) this.f31070f;
        long j11 = this.f31067c;
        hVar.getClass();
        synchronized (PdfiumUtilityJNI.f15017a) {
            try {
                tc.b.e(!hVar.f44749d);
                zHasTextOnPage = PdfiumUtilityJNI.hasTextOnPage(hVar.f44748c);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!zHasTextOnPage) {
            arrayList.add(new eo.d(iy.a.b(), str, str2, Integer.valueOf(i11), j11 + ((long) i11), px.d.QUEUE_ITEM_STATE_PENDING));
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // b9.a
    public Object execute() {
        qw qwVar = (qw) this.f31068d;
        Iterable iterable = (Iterable) this.f31069e;
        i iVar = (i) this.f31070f;
        l lVar = (l) ((a9.d) qwVar.f7925c);
        lVar.getClass();
        if (iterable.iterator().hasNext()) {
            String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + l.B(iterable);
            SQLiteDatabase sQLiteDatabaseS = lVar.s();
            sQLiteDatabaseS.beginTransaction();
            try {
                sQLiteDatabaseS.compileStatement(str).execute();
                Cursor cursorRawQuery = sQLiteDatabaseS.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (cursorRawQuery.moveToNext()) {
                    try {
                        lVar.z(cursorRawQuery.getInt(0), w8.c.MAX_RETRIES_REACHED, cursorRawQuery.getString(1));
                    } catch (Throwable th2) {
                        cursorRawQuery.close();
                        throw th2;
                    }
                }
                cursorRawQuery.close();
                sQLiteDatabaseS.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                sQLiteDatabaseS.setTransactionSuccessful();
                sQLiteDatabaseS.endTransaction();
            } catch (Throwable th3) {
                sQLiteDatabaseS.endTransaction();
                throw th3;
            }
        }
        lVar.u(new a9.h(((c9.a) qwVar.f7929g).getTime() + this.f31067c, iVar));
        return null;
    }

    public /* synthetic */ b(td.e eVar, Object obj, long j11, TimeUnit timeUnit, int i11) {
        this.f31066b = i11;
        this.f31068d = eVar;
        this.f31069e = obj;
        this.f31067c = j11;
        this.f31070f = timeUnit;
    }
}
