package dc;

import android.graphics.RectF;
import android.os.SystemClock;
import com.huawei.hms.network.embedded.p9;
import g1.d1;
import g1.o1;
import io.realm.internal.TableQuery;
import io.realm.internal.objectstore.OsKeyPathMapping;
import io.realm.p0;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.Provider;
import java.security.Signature;
import org.json.JSONException;
import org.json.JSONObject;
import pa.mg;
import pa.wg;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class f implements f2.b, b8.g, bd.h, c9.a, d1, e5.c, ge.c, s7.s, j8.c, q8.e, mg, com.google.common.util.concurrent.a0, nc.g, sd.e {
    public static i00.t g(int i11) {
        return new i00.t(new l60.h(), Math.min(1048576, Math.max(p9.b.k, i11)));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void h(TableQuery tableQuery, OsKeyPathMapping osKeyPathMapping, String str, p0... p0VarArr) {
        long[] jArr = new long[p0VarArr.length];
        for (int i11 = 0; i11 < p0VarArr.length; i11++) {
            try {
                jArr[i11] = p0VarArr[i11].a();
            } catch (IllegalStateException e10) {
                throw new IllegalArgumentException("Unmanaged Realm objects are not valid query arguments", e10);
            }
        }
        tableQuery.j(osKeyPathMapping, str, jArr);
    }

    public static im.b r(int i11) {
        switch (i11) {
            case -1:
                return im.b.UNKNOWN;
            case 0:
                return im.b.NONE;
            case 1:
                return im.b.FILE_NOT_CREATED;
            case 2:
                return im.b.CONNECTION_TIMED_OUT;
            case 3:
                return im.b.UNKNOWN_HOST;
            case 4:
                return im.b.HTTP_NOT_FOUND;
            case 5:
                return im.b.WRITE_PERMISSION_DENIED;
            case 6:
                return im.b.NO_STORAGE_SPACE;
            case 7:
                return im.b.NO_NETWORK_CONNECTION;
            case 8:
                return im.b.EMPTY_RESPONSE_FROM_SERVER;
            case 9:
                return im.b.REQUEST_ALREADY_EXIST;
            case 10:
                return im.b.DOWNLOAD_NOT_FOUND;
            case 11:
                return im.b.FETCH_DATABASE_ERROR;
            case 13:
                return im.b.REQUEST_WITH_ID_ALREADY_EXIST;
            case 15:
                return im.b.REQUEST_NOT_SUCCESSFUL;
            case 16:
                return im.b.UNKNOWN_IO_ERROR;
            case 17:
                return im.b.FILE_NOT_FOUND;
            case 19:
                return im.b.FETCH_FILE_SERVER_URL_INVALID;
            case 20:
                return im.b.INVALID_CONTENT_HASH;
            case 21:
                return im.b.FAILED_TO_UPDATE_REQUEST;
            case 22:
                return im.b.FAILED_TO_ADD_COMPLETED_DOWNLOAD;
            case 23:
                return im.b.FETCH_FILE_SERVER_INVALID_RESPONSE;
            case 24:
                return im.b.REQUEST_DOES_NOT_EXIST;
            case 25:
                return im.b.ENQUEUE_NOT_SUCCESSFUL;
            case 26:
                return im.b.COMPLETED_NOT_ADDED_SUCCESSFULLY;
            case 27:
                return im.b.ENQUEUED_REQUESTS_ARE_NOT_DISTINCT;
            case 28:
                return im.b.FAILED_TO_RENAME_INCOMPLETE_DOWNLOAD_FILE;
            case 29:
                return im.b.FAILED_TO_RENAME_FILE;
            case 30:
                return im.b.FILE_ALLOCATION_FAILED;
            case 31:
                return im.b.HTTP_CONNECTION_NOT_ALLOWED;
        }
        return im.b.UNKNOWN;
    }

    @Override // s7.s
    public s7.r A(s7.x xVar) {
        return new fp.c(1);
    }

    @Override // nc.g
    public boolean a(l0.a aVar) {
        return aVar.f26853d > aVar.f26855f;
    }

    @Override // q8.e
    public Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // b8.g
    public void b(b8.i iVar) {
    }

    @Override // b8.g
    public void c(b8.i iVar) {
        iVar.onStart();
    }

    @Override // g1.d1
    public Object d() {
        return dq.b.n();
    }

    @Override // j8.c
    public void e(Object obj) {
    }

    @Override // sd.e
    public Object f(lo.z zVar) {
        return new nh.g((yg.g) zVar.a(yg.g.class));
    }

    @Override // c9.a
    public long getTime() {
        return SystemClock.elapsedRealtime();
    }

    @Override // g1.d1
    public Object i(Object obj, o1 o1Var) {
        try {
            ((dq.b) obj).writeTo(o1Var);
        } catch (IOException e10) {
            xm.c.m(e10);
        }
        return null;
    }

    @Override // e5.c
    public void j(int i11, Object obj) {
    }

    @Override // g1.d1
    public Object k(FileInputStream fileInputStream) {
        try {
            return dq.b.r(fileInputStream);
        } catch (Throwable th2) {
            xm.c.m(th2);
            return dq.b.n();
        }
    }

    @Override // nc.g
    public l0.a l(float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        float fD = nc.p.d(f13, f15, f11, f12, f10, true);
        float f17 = fD / f13;
        float f18 = fD / f15;
        return new l0.a(f17, f18, fD, f14 * f17, fD, f16 * f18);
    }

    @Override // nc.g
    public void m(RectF rectF, float f10, l0.a aVar) {
        rectF.bottom -= Math.abs(aVar.f26855f - aVar.f26853d) * f10;
    }

    public boolean n() {
        return this instanceof g;
    }

    public void o(float f10, float f11, float f12, y yVar) {
        yVar.c(f10, 0.0f);
    }

    @Override // com.google.common.util.concurrent.a0
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
    }

    public int p(int i11) {
        return i11 == 7 ? 6 : 3;
    }

    @Override // bd.h
    public Object q(Provider provider) {
        return provider == null ? Signature.getInstance("SHA-512") : Signature.getInstance("SHA-512", provider);
    }

    @Override // ge.c
    public ge.b t(uo.d dVar, JSONObject jSONObject) throws JSONException {
        long jCurrentTimeMillis;
        jSONObject.optInt("settings_version", 0);
        int iOptInt = jSONObject.optInt("cache_duration", 3600);
        double dOptDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double dOptDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int iOptInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        aa.k kVar = jSONObject.has("session") ? new aa.k(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8), 5, (byte) 0) : new aa.k(new JSONObject().optInt("max_custom_exception_events", 8), 5, (byte) 0);
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        d4.e eVar = new d4.e(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false));
        long j11 = iOptInt;
        if (jSONObject.has("expires_at")) {
            jCurrentTimeMillis = jSONObject.optLong("expires_at");
        } else {
            jCurrentTimeMillis = (j11 * 1000) + System.currentTimeMillis();
        }
        return new ge.b(jCurrentTimeMillis, kVar, eVar, dOptDouble, dOptDouble2, iOptInt2);
    }

    @Override // com.google.common.util.concurrent.a0
    public void y(Throwable th2) {
    }

    @Override // pa.mg
    public Object zza(Object obj) {
        return new lh.d((wg) obj);
    }
}
