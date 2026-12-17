package cg;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.android.billingclient.api.BillingResult;
import com.google.android.gms.internal.measurement.u1;
import com.google.android.gms.internal.measurement.z0;
import com.google.android.gms.internal.mlkit_vision_digital_ink.hn;
import com.google.android.gms.internal.p000firebaseauthapi.f6;
import com.google.android.gms.internal.p000firebaseauthapi.g1;
import com.google.android.gms.internal.p000firebaseauthapi.r1;
import com.google.android.gms.internal.play_billing.n3;
import com.google.android.recaptcha.internal.zzln;
import com.huawei.hms.support.log.HMSLog;
import com.revenuecat.purchases.LogHandler;
import com.revenuecat.purchases.LogLevel;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class i {
    public static int A(int i11, int i12, int i13) {
        return n3.f0(i11) + i12 + i13;
    }

    public static int B(int i11, int i12, int i13) {
        return zzln.zzA(i11) + i12 + i13;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static /* synthetic */ String C(int i11) {
        switch (i11) {
            case 1:
                return "CLIENT_UPLOAD_ELIGIBILITY_UNKNOWN";
            case 2:
                return "CLIENT_UPLOAD_ELIGIBLE";
            case 3:
                return "MEASUREMENT_SERVICE_NOT_ENABLED";
            case 4:
                return "ANDROID_TOO_OLD";
            case 5:
                return "NON_PLAY_MODE";
            case 6:
                return "SDK_TOO_OLD";
            case 7:
                return "MISSING_JOB_SCHEDULER";
            case 8:
                return "NOT_ENABLED_IN_MANIFEST";
            case 9:
                return "CLIENT_FLAG_OFF";
            case 10:
                return "SERVICE_FLAG_OFF";
            case 11:
                return "PINNED_TO_SERVICE_UPLOAD";
            case 12:
                return "MISSING_SGTM_SERVER_URL";
            default:
                throw null;
        }
    }

    public static /* synthetic */ boolean a(int i11) {
        return i11 != 1 ? c(i11) : f(i11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static /* synthetic */ int b(Object obj) {
        if (obj instanceof String) {
            return 2;
        }
        if (obj instanceof Boolean) {
            return 1;
        }
        if (obj instanceof Long) {
            return 3;
        }
        if (obj instanceof Double) {
            return 4;
        }
        throw new AssertionError("invalid tag type: ".concat(String.valueOf(obj.getClass())));
    }

    public static final boolean c(int i11) {
        Boolean bool;
        if (f6.a()) {
            try {
                bool = (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
            } catch (Exception unused) {
                f6.f5153a.logp(Level.INFO, "com.google.crypto.tink.config.internal.TinkFipsUtil", "checkConscryptIsAvailableAndUsesFipsBoringSsl", "Conscrypt is not available or does not support checking for FIPS build.");
                bool = Boolean.FALSE;
            }
            if (!bool.booleanValue()) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static final int d(int i11) {
        if (i11 == 5) {
            r1.c();
            throw null;
        }
        int i12 = 1;
        if (i11 == 1) {
            i12 = 0;
        } else if (i11 != 2) {
            i12 = 3;
            if (i11 == 3) {
                return 2;
            }
            if (i11 != 4) {
                if (i11 == 5) {
                    return -1;
                }
                throw null;
            }
        }
        return i12;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static /* bridge */ /* synthetic */ int e(Object obj) {
        if (obj instanceof String) {
            return 2;
        }
        if (obj instanceof Boolean) {
            return 1;
        }
        if (obj instanceof Long) {
            return 3;
        }
        if (obj instanceof Double) {
            return 4;
        }
        throw new AssertionError("invalid tag type: ".concat(String.valueOf(obj.getClass())));
    }

    public static final boolean f(int i11) {
        return !f6.a();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static int g(int i11) {
        switch (i11) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            default:
                switch (i11) {
                    case 20:
                        return 10;
                    case 21:
                        return 11;
                    case 22:
                        return 12;
                    default:
                        return 0;
                }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static /* synthetic */ long h(int i11) {
        if (i11 == 1) {
            return 1099511627776L;
        }
        if (i11 == 2) {
            return 1073741824L;
        }
        if (i11 == 3) {
            return 1048576L;
        }
        if (i11 == 4) {
            return 1024L;
        }
        if (i11 == 5) {
            return 1L;
        }
        throw null;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static /* synthetic */ int i(int i11) {
        switch (i11) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            case 7:
                return 6;
            case 8:
                return 7;
            case 9:
                return 8;
            case 10:
                return 20;
            case 11:
                return 21;
            case 12:
                return 22;
            default:
                throw null;
        }
    }

    public static int j(int i11, int i12, int i13) {
        return g1.b0(i11) + i12 + i13;
    }

    public static int k(int i11, int i12, int i13, int i14) {
        return z0.p(i11) + i12 + i13 + i14;
    }

    public static int l(int i11, int i12, int i13, int i14, int i15) {
        return Math.max(((i11 * i12) / i13) + i14, i15);
    }

    public static long m(long j11, long j12, long j13, long j14) {
        return ((j11 * j12) + j13) * j14;
    }

    public static View n(ViewGroup viewGroup, int i11, ViewGroup viewGroup2, boolean z5) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i11, viewGroup2, z5);
    }

    public static BillingResult o(int i11, String str) {
        BillingResult.Builder builderNewBuilder = BillingResult.newBuilder();
        builderNewBuilder.setResponseCode(i11);
        builderNewBuilder.setDebugMessage(str);
        return builderNewBuilder.build();
    }

    public static u1 p(u1 u1Var) {
        int size = u1Var.size();
        return u1Var.zzg(size + size);
    }

    public static ClassCastException q(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    public static String r(LogLevel logLevel, StringBuilder sb2) {
        sb2.append(logLevel.name());
        return sb2.toString();
    }

    public static void s(int i11, String str, String str2) {
        HMSLog.i(str2, str + i11);
    }

    public static void t(LogLevel logLevel, StringBuilder sb2, LogHandler logHandler, String str) {
        sb2.append(logLevel.name());
        logHandler.d(sb2.toString(), str);
    }

    public static void u(Exception exc, StringBuilder sb2, String str) {
        sb2.append(exc.getMessage());
        HMSLog.e(str, sb2.toString());
    }

    public static int v(int i11, int i12, int i13) {
        return z0.p(i11) + i12 + i13;
    }

    public static int w(int i11, int i12, int i13, int i14) {
        return hn.y(i11) + i12 + i13 + i14;
    }

    public static int x(int i11, int i12, int i13) {
        int i14 = i11 / i12;
        return i14 + i14 + i13;
    }

    public static int y(int i11, int i12, int i13, int i14) {
        return n3.f0(i11) + i12 + i13 + i14;
    }

    public static int z(int i11, int i12, int i13) {
        return hn.y(i11) + i12 + i13;
    }
}
