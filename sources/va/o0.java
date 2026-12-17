package va;

import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends n1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public char f42755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f42756f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f42757g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m0 f42758h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m0 f42759i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m0 f42760j;
    public final m0 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final m0 f42761l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final m0 f42762m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final m0 f42763n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final m0 f42764o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final m0 f42765p;

    public o0(h1 h1Var) {
        super(h1Var);
        this.f42755e = (char) 0;
        this.f42756f = -1L;
        this.f42758h = new m0(this, 6, false, false);
        this.f42759i = new m0(this, 6, true, false);
        this.f42760j = new m0(this, 6, false, true);
        this.k = new m0(this, 5, false, false);
        this.f42761l = new m0(this, 5, true, false);
        this.f42762m = new m0(this, 5, false, true);
        this.f42763n = new m0(this, 4, false, false);
        this.f42764o = new m0(this, 3, false, false);
        this.f42765p = new m0(this, 2, false, false);
    }

    public static n0 N(String str) {
        if (str == null) {
            return null;
        }
        return new n0(str);
    }

    public static String Q(boolean z5, String str, Object obj, Object obj2, Object obj3) {
        String strR = R(obj, z5);
        String strR2 = R(obj2, z5);
        String strR3 = R(obj3, z5);
        StringBuilder sb2 = new StringBuilder();
        String str2 = "";
        if (str == null) {
            str = str2;
        }
        if (!TextUtils.isEmpty(str)) {
            sb2.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strR)) {
            sb2.append(str2);
            sb2.append(strR);
            str2 = str3;
        }
        if (TextUtils.isEmpty(strR2)) {
            str3 = str2;
        } else {
            sb2.append(str2);
            sb2.append(strR2);
        }
        if (!TextUtils.isEmpty(strR3)) {
            sb2.append(str3);
            sb2.append(strR3);
        }
        return sb2.toString();
    }

    public static String R(Object obj, boolean z5) {
        int iLastIndexOf;
        int iLastIndexOf2;
        Object objValueOf = obj;
        String str = "";
        if (objValueOf == null) {
            return str;
        }
        if (objValueOf instanceof Integer) {
            objValueOf = Long.valueOf(((Integer) objValueOf).intValue());
        }
        if (objValueOf instanceof Long) {
            if (!z5) {
                return objValueOf.toString();
            }
            Long l11 = (Long) objValueOf;
            if (Math.abs(l11.longValue()) < 100) {
                return objValueOf.toString();
            }
            char cCharAt = objValueOf.toString().charAt(0);
            String strValueOf = String.valueOf(Math.abs(l11.longValue()));
            long jRound = Math.round(Math.pow(10.0d, strValueOf.length() - 1));
            long jRound2 = Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
            int length = String.valueOf(jRound).length();
            str = cCharAt == '-' ? com.huawei.hms.network.ai.a0.f11194n : "";
            StringBuilder sb2 = new StringBuilder(str.length() + str.length() + length + 3 + String.valueOf(jRound2).length());
            sb2.append(str);
            sb2.append(jRound);
            sb2.append("...");
            sb2.append(str);
            sb2.append(jRound2);
            return sb2.toString();
        }
        if (objValueOf instanceof Boolean) {
            return objValueOf.toString();
        }
        if (!(objValueOf instanceof Throwable)) {
            if (objValueOf instanceof n0) {
                return ((n0) objValueOf).f42733a;
            }
            return z5 ? com.huawei.hms.network.ai.a0.f11194n : objValueOf.toString();
        }
        Throwable th2 = (Throwable) objValueOf;
        StringBuilder sb3 = new StringBuilder(z5 ? th2.getClass().getName() : th2.toString());
        String canonicalName = h1.class.getCanonicalName();
        String strSubstring = (TextUtils.isEmpty(canonicalName) || (iLastIndexOf = canonicalName.lastIndexOf(46)) == -1) ? str : canonicalName.substring(0, iLastIndexOf);
        for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod()) {
                String className = stackTraceElement.getClassName();
                if (className != null) {
                    if (((TextUtils.isEmpty(className) || (iLastIndexOf2 = className.lastIndexOf(46)) == -1) ? str : className.substring(0, iLastIndexOf2)).equals(strSubstring)) {
                        sb3.append(": ");
                        sb3.append(stackTraceElement);
                        break;
                    }
                }
            }
        }
        return sb3.toString();
    }

    @Override // va.n1
    public final boolean G() {
        return false;
    }

    public final m0 J() {
        return this.f42758h;
    }

    public final m0 K() {
        return this.k;
    }

    public final m0 L() {
        return this.f42764o;
    }

    public final m0 M() {
        return this.f42765p;
    }

    public final void O(int i11, boolean z5, boolean z11, String str, Object obj, Object obj2, Object obj3) {
        if (!z5 && Log.isLoggable(P(), i11)) {
            Log.println(i11, P(), Q(false, str, obj, obj2, obj3));
        }
        if (!z11 && i11 >= 5) {
            p9.e0.g(str);
            e1 e1Var = ((h1) this.f21090c).f42619h;
            if (e1Var == null) {
                Log.println(6, P(), "Scheduler not set. Not logging error/warn");
            } else if (!e1Var.f42734d) {
                Log.println(6, P(), "Scheduler not initialized. Not logging error/warn");
            } else {
                if (i11 >= 9) {
                    i11 = 8;
                }
                e1Var.O(new l0(this, i11, str, obj, obj2, obj3));
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String P() {
        String str;
        synchronized (this) {
            try {
                if (this.f42757g == null) {
                    ((h1) ((h1) this.f21090c).f42616e.f21090c).getClass();
                    this.f42757g = "FA";
                }
                p9.e0.g(this.f42757g);
                str = this.f42757g;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }
}
