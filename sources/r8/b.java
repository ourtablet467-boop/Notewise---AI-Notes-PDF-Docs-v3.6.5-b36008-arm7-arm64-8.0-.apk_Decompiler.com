package r8;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.internal.measurement.vf;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import j.p;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import oe.d;
import s8.a0;
import s8.b0;
import s8.c;
import s8.c0;
import s8.d0;
import s8.e;
import s8.e0;
import s8.f0;
import s8.g;
import s8.g0;
import s8.h;
import s8.h0;
import s8.i;
import s8.i0;
import s8.j;
import s8.k;
import s8.l;
import s8.m;
import s8.n;
import s8.o;
import s8.q;
import s8.r;
import s8.s;
import s8.t;
import s8.v;
import s8.w;
import s8.y;
import u8.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p f37970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConnectivityManager f37971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f37972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final URL f37973d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c9.a f37974e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c9.a f37975f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f37976g;

    public b(Context context, c9.a aVar, c9.a aVar2) {
        d dVar = new d();
        c cVar = c.f39080a;
        dVar.a(w.class, cVar);
        dVar.a(m.class, cVar);
        j jVar = j.f39109a;
        dVar.a(f0.class, jVar);
        dVar.a(t.class, jVar);
        s8.d dVar2 = s8.d.f39082a;
        dVar.a(y.class, dVar2);
        dVar.a(n.class, dVar2);
        s8.b bVar = s8.b.f39068a;
        dVar.a(s8.a.class, bVar);
        dVar.a(l.class, bVar);
        i iVar = i.f39099a;
        dVar.a(e0.class, iVar);
        dVar.a(s.class, iVar);
        e eVar = e.f39085a;
        dVar.a(a0.class, eVar);
        dVar.a(o.class, eVar);
        h hVar = h.f39095a;
        dVar.a(d0.class, hVar);
        dVar.a(r.class, hVar);
        g gVar = g.f39091a;
        dVar.a(c0.class, gVar);
        dVar.a(q.class, gVar);
        k kVar = k.f39119a;
        dVar.a(i0.class, kVar);
        dVar.a(v.class, kVar);
        s8.f fVar = s8.f.f39088a;
        dVar.a(b0.class, fVar);
        dVar.a(s8.p.class, fVar);
        dVar.f32545e = true;
        this.f37970a = new p(dVar, 15);
        this.f37972c = context;
        this.f37971b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f37973d = b(a.f37964c);
        this.f37974e = aVar2;
        this.f37975f = aVar;
        this.f37976g = 130000;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e10) {
            throw new IllegalArgumentException(df.f.k("Invalid url: ", str), e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:26:0x0136  */
    /* JADX WARN: Code duplicated, block: B:27:0x0138  */
    /* JADX WARN: Code duplicated, block: B:34:0x0178  */
    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    public final t8.h a(t8.h hVar) {
        int type;
        int subtype;
        HashMap map;
        String simOperator;
        NetworkInfo activeNetworkInfo = this.f37971b.getActiveNetworkInfo();
        vf vfVarC = hVar.c();
        int i11 = Build.VERSION.SDK_INT;
        HashMap map2 = (HashMap) vfVarC.f6721g;
        if (map2 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map2.put("sdk-version", String.valueOf(i11));
        vfVarC.a("model", Build.MODEL);
        vfVarC.a("hardware", Build.HARDWARE);
        vfVarC.a("device", Build.DEVICE);
        vfVarC.a("product", Build.PRODUCT);
        vfVarC.a("os-uild", Build.ID);
        vfVarC.a("manufacturer", Build.MANUFACTURER);
        vfVarC.a(HiAnalyticsConstant.HaKey.BI_KEY_FINGERPRINT, Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
        HashMap map3 = (HashMap) vfVarC.f6721g;
        if (map3 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map3.put("tz-offset", String.valueOf(offset));
        int i12 = -1;
        if (activeNetworkInfo == null) {
            SparseArray sparseArray = h0.f39097b;
            type = i12;
        } else {
            type = activeNetworkInfo.getType();
        }
        HashMap map4 = (HashMap) vfVarC.f6721g;
        if (map4 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map4.put("net-type", String.valueOf(type));
        if (activeNetworkInfo != null) {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == i12) {
                SparseArray sparseArray2 = g0.f39093b;
                subtype = 100;
            } else if (((g0) g0.f39093b.get(subtype)) != null) {
            }
            map = (HashMap) vfVarC.f6721g;
            if (map != null) {
                throw new IllegalStateException("Property \"autoMetadata\" has not been set");
            }
            map.put("mobile-subtype", String.valueOf(subtype));
            vfVarC.a("country", Locale.getDefault().getCountry());
            vfVarC.a("locale", Locale.getDefault().getLanguage());
            Context context = this.f37972c;
            simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
            if (simOperator != null) {
                simOperator = "";
            }
            vfVarC.a("mcc_mnc", simOperator);
            try {
                i12 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 6);
            }
            vfVarC.a("application_build", Integer.toString(i12));
            return vfVarC.b();
        }
        SparseArray sparseArray3 = g0.f39093b;
        subtype = 0;
        map = (HashMap) vfVarC.f6721g;
        if (map != null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map.put("mobile-subtype", String.valueOf(subtype));
        vfVarC.a("country", Locale.getDefault().getCountry());
        vfVarC.a("locale", Locale.getDefault().getLanguage());
        Context context2 = this.f37972c;
        simOperator = ((TelephonyManager) context2.getSystemService("phone")).getSimOperator();
        if (simOperator != null) {
            simOperator = "";
        }
        vfVarC.a("mcc_mnc", simOperator);
        i12 = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode;
        vfVarC.a("application_build", Integer.toString(i12));
        return vfVarC.b();
    }
}
