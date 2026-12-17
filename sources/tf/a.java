package tf;

import com.google.firebase.perf.config.RemoteConfigManager;
import oa.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final vf.a f40355d = vf.a.d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile a f40356e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RemoteConfigManager f40357a = RemoteConfigManager.getInstance();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public cg.c f40358b = new cg.c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f40359c = w.b();

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized a e() {
        try {
            if (f40356e == null) {
                f40356e = new a();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f40356e;
    }

    public static boolean k(long j11) {
        return j11 >= 0;
    }

    public static boolean l(String str) {
        if (!str.trim().isEmpty()) {
            for (String str2 : str.split(";")) {
                if (str2.trim().equals("22.0.5")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean m(long j11) {
        return j11 >= 0;
    }

    public static boolean o(double d11) {
        return 0.0d <= d11 && d11 <= 1.0d;
    }

    public final cg.d a(e0 e0Var) {
        w wVar = this.f40359c;
        String strA = e0Var.a();
        if (strA == null) {
            wVar.getClass();
            w.f40381c.a();
            return new cg.d();
        }
        if (wVar.f40383a == null) {
            wVar.c(w.a());
            if (wVar.f40383a == null) {
                return new cg.d();
            }
        }
        if (!wVar.f40383a.contains(strA)) {
            return new cg.d();
        }
        try {
            return new cg.d(Boolean.valueOf(wVar.f40383a.getBoolean(strA, false)));
        } catch (ClassCastException e10) {
            w.f40381c.b("Key %s from sharedPreferences has type other than long: %s", strA, e10.getMessage());
            return new cg.d();
        }
    }

    public final cg.d b(e0 e0Var) {
        w wVar = this.f40359c;
        String strA = e0Var.a();
        if (strA == null) {
            wVar.getClass();
            w.f40381c.a();
            return new cg.d();
        }
        if (wVar.f40383a == null) {
            wVar.c(w.a());
            if (wVar.f40383a == null) {
                return new cg.d();
            }
        }
        if (!wVar.f40383a.contains(strA)) {
            return new cg.d();
        }
        try {
            try {
                return new cg.d(Double.valueOf(Double.longBitsToDouble(wVar.f40383a.getLong(strA, 0L))));
            } catch (ClassCastException e10) {
                w.f40381c.b("Key %s from sharedPreferences has type other than double: %s", strA, e10.getMessage());
                return new cg.d();
            }
        } catch (ClassCastException unused) {
            return new cg.d(Double.valueOf(Float.valueOf(wVar.f40383a.getFloat(strA, 0.0f)).doubleValue()));
        }
    }

    public final cg.d c(e0 e0Var) {
        w wVar = this.f40359c;
        String strA = e0Var.a();
        if (strA == null) {
            wVar.getClass();
            w.f40381c.a();
            return new cg.d();
        }
        if (wVar.f40383a == null) {
            wVar.c(w.a());
            if (wVar.f40383a == null) {
                return new cg.d();
            }
        }
        if (!wVar.f40383a.contains(strA)) {
            return new cg.d();
        }
        try {
            return new cg.d(Long.valueOf(wVar.f40383a.getLong(strA, 0L)));
        } catch (ClassCastException e10) {
            w.f40381c.b("Key %s from sharedPreferences has type other than long: %s", strA, e10.getMessage());
            return new cg.d();
        }
    }

    public final cg.d d(e0 e0Var) {
        w wVar = this.f40359c;
        String strA = e0Var.a();
        if (strA == null) {
            wVar.getClass();
            w.f40381c.a();
            return new cg.d();
        }
        if (wVar.f40383a == null) {
            wVar.c(w.a());
            if (wVar.f40383a == null) {
                return new cg.d();
            }
        }
        if (!wVar.f40383a.contains(strA)) {
            return new cg.d();
        }
        try {
            return new cg.d(wVar.f40383a.getString(strA, ""));
        } catch (ClassCastException e10) {
            w.f40381c.b("Key %s from sharedPreferences has type other than String: %s", strA, e10.getMessage());
            return new cg.d();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final Boolean f() {
        b bVar;
        c cVar;
        synchronized (b.class) {
            try {
                if (b.f40360a == null) {
                    b.f40360a = new b();
                }
                bVar = b.f40360a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        cg.d dVarG = g(bVar);
        if ((dVarG.b() ? (Boolean) dVarG.a() : Boolean.FALSE).booleanValue()) {
            return Boolean.FALSE;
        }
        synchronized (c.class) {
            try {
                if (c.f40361a == null) {
                    c.f40361a = new c();
                }
                cVar = c.f40361a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        cg.d dVarA = a(cVar);
        if (dVarA.b()) {
            return (Boolean) dVarA.a();
        }
        cg.d dVarG2 = g(cVar);
        if (dVarG2.b()) {
            return (Boolean) dVarG2.a();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    /* JADX WARN: Code duplicated, block: B:15:0x003b A[Catch: ClassCastException -> 0x004c, TryCatch #0 {ClassCastException -> 0x004c, blocks: (B:13:0x002d, B:15:0x003b, B:17:0x0044), top: B:22:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0044 A[Catch: ClassCastException -> 0x004c, TRY_LEAVE, TryCatch #0 {ClassCastException -> 0x004c, blocks: (B:13:0x002d, B:15:0x003b, B:17:0x0044), top: B:22:0x002d }] */
    public final cg.d g(e0 e0Var) {
        boolean z5;
        cg.c cVar = this.f40358b;
        String strB = e0Var.b();
        if (strB != null) {
            if (cVar.f4265a.containsKey(strB)) {
                z5 = true;
            }
            if (!z5) {
                return new cg.d();
            }
            try {
                Boolean bool = (Boolean) cVar.f4265a.get(strB);
                return bool == null ? new cg.d() : new cg.d(bool);
            } catch (ClassCastException e10) {
                cg.c.f4264b.b("Metadata key %s contains type other than boolean: %s", strB, e10.getMessage());
                return new cg.d();
            }
        }
        cVar.getClass();
        z5 = false;
        if (!z5) {
            return new cg.d();
        }
        Boolean bool2 = (Boolean) cVar.f4265a.get(strB);
        if (bool2 == null) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    /* JADX WARN: Code duplicated, block: B:18:0x0046  */
    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0061  */
    /* JADX WARN: Code duplicated, block: B:24:0x006d  */
    public final cg.d h(e0 e0Var) {
        boolean z5;
        Object obj;
        cg.c cVar = this.f40358b;
        String strB = e0Var.b();
        if (strB != null) {
            if (cVar.f4265a.containsKey(strB)) {
                z5 = true;
            }
            if (!z5) {
                return new cg.d();
            }
            obj = cVar.f4265a.get(strB);
            if (obj == null) {
                return new cg.d();
            }
            if (obj instanceof Float) {
                return new cg.d(Double.valueOf(((Float) obj).doubleValue()));
            }
            if (obj instanceof Double) {
                return new cg.d((Double) obj);
            }
            cg.c.f4264b.b("Metadata key %s contains type other than double: %s", strB);
            return new cg.d();
        }
        cVar.getClass();
        z5 = false;
        if (!z5) {
            return new cg.d();
        }
        obj = cVar.f4265a.get(strB);
        if (obj == null) {
            return new cg.d();
        }
        if (obj instanceof Float) {
            return new cg.d(Double.valueOf(((Float) obj).doubleValue()));
        }
        if (obj instanceof Double) {
            return new cg.d((Double) obj);
        }
        cg.c.f4264b.b("Metadata key %s contains type other than double: %s", strB);
        return new cg.d();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Code duplicated, block: B:14:0x003b A[Catch: ClassCastException -> 0x004e, TryCatch #0 {ClassCastException -> 0x004e, blocks: (B:12:0x002d, B:14:0x003b, B:15:0x0045), top: B:25:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0045 A[Catch: ClassCastException -> 0x004e, TRY_LEAVE, TryCatch #0 {ClassCastException -> 0x004e, blocks: (B:12:0x002d, B:14:0x003b, B:15:0x0045), top: B:25:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0071  */
    /* JADX WARN: Code duplicated, block: B:22:0x008e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.os.BaseBundle, android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r1v4, types: [android.os.BaseBundle, android.os.Bundle] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v13, types: [cg.d] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4, types: [cg.d] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [cg.d] */
    public final cg.d i(e0 e0Var) {
        boolean z5;
        Integer num;
        cg.c cVar = this.f40358b;
        ?? B = e0Var.b();
        if (B != 0) {
            if (cVar.f4265a.containsKey(B)) {
                z5 = true;
            }
            if (z5) {
                try {
                    num = (Integer) cVar.f4265a.get(B);
                    if (num == null) {
                        B = new cg.d();
                    } else {
                        B = new cg.d(num);
                    }
                } catch (ClassCastException e10) {
                    cg.c.f4264b.b("Metadata key %s contains type other than int: %s", B, e10.getMessage());
                    B = new cg.d();
                }
            } else {
                B = new cg.d();
            }
            return B.b() ? new cg.d(Long.valueOf(((Integer) B.a()).intValue())) : new cg.d();
        }
        cVar.getClass();
        z5 = false;
        if (z5) {
            B = new cg.d();
        } else {
            num = (Integer) cVar.f4265a.get(B);
            if (num == null) {
                B = new cg.d();
            } else {
                B = new cg.d(num);
            }
        }
        if (B.b()) {
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final long j() {
        k kVar;
        synchronized (k.class) {
            try {
                if (k.f40369a == null) {
                    k.f40369a = new k();
                }
                kVar = k.f40369a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        RemoteConfigManager remoteConfigManager = this.f40357a;
        kVar.getClass();
        cg.d dVar = remoteConfigManager.getLong("fpr_rl_time_limit_sec");
        if (dVar.b() && ((Long) dVar.a()).longValue() > 0) {
            this.f40359c.e("com.google.firebase.perf.TimeLimitSec", ((Long) dVar.a()).longValue());
            return ((Long) dVar.a()).longValue();
        }
        cg.d dVarC = c(kVar);
        if (!dVarC.b() || ((Long) dVarC.a()).longValue() <= 0) {
            return 600L;
        }
        return ((Long) dVarC.a()).longValue();
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0135  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final boolean n() {
        m mVar;
        boolean zBooleanValue;
        boolean z5;
        l lVar;
        boolean zL;
        Boolean boolF = f();
        if (boolF == null || boolF.booleanValue()) {
            synchronized (m.class) {
                try {
                    if (m.f40371a == null) {
                        m.f40371a = new m();
                    }
                    mVar = m.f40371a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            cg.d dVarA = a(mVar);
            cg.d dVar = this.f40357a.getBoolean("fpr_enabled");
            if (!dVar.b()) {
                zBooleanValue = dVarA.b() ? ((Boolean) dVarA.a()).booleanValue() : true;
            } else if (this.f40357a.isLastFetchFailed()) {
                zBooleanValue = false;
            } else {
                Boolean bool = (Boolean) dVar.a();
                if (!dVarA.b() || dVarA.a() != bool) {
                    this.f40359c.g("com.google.firebase.perf.SdkEnabled", bool.booleanValue());
                }
                zBooleanValue = bool.booleanValue();
            }
            if (zBooleanValue) {
                synchronized (l.class) {
                    try {
                        if (l.f40370a == null) {
                            l.f40370a = new l();
                        }
                        lVar = l.f40370a;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                cg.d dVarD = d(lVar);
                cg.d string = this.f40357a.getString("fpr_disabled_android_versions");
                if (string.b()) {
                    String str = (String) string.a();
                    if (!dVarD.b() || !((String) dVarD.a()).equals(str)) {
                        this.f40359c.f("com.google.firebase.perf.SdkDisabledVersions", str);
                    }
                    zL = l(str);
                } else {
                    zL = dVarD.b() ? l((String) dVarD.a()) : l("");
                }
                if (zL) {
                    z5 = false;
                } else {
                    z5 = true;
                }
            } else {
                z5 = false;
            }
            if (z5) {
                return true;
            }
        }
        return false;
    }
}
