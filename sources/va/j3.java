package va;

import android.content.SharedPreferences;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final uc.f1 f42665a = uc.f1.C("Version", "GoogleConsent", "VendorConsent", "VendorLegitimateInterest", "gdprApplies", "EnableAdvertiserConsentMode", "PolicyVersion", "PurposeConsents", "PurposeOneTreatment", "Purpose1", "Purpose3", "Purpose4", "Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics");

    public static String a(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    public static final boolean b(com.google.android.gms.internal.measurement.h0 h0Var, uc.l1 l1Var, uc.l1 l1Var2, uc.i2 i2Var, char[] cArr, int i11, int i12, int i13, String str, String str2, String str3, boolean z5, boolean z11) {
        i3 i3Var;
        char c8;
        int iC = c(h0Var);
        if (iC > 0 && (i12 != 1 || i11 != 1)) {
            cArr[iC] = '2';
        }
        if (g(h0Var, l1Var2) == com.google.android.gms.internal.measurement.i0.PURPOSE_RESTRICTION_NOT_ALLOWED) {
            c8 = '3';
        } else {
            if (h0Var == com.google.android.gms.internal.measurement.h0.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE && i13 == 1 && i2Var.f41214e.equals(str)) {
                if (iC > 0 && cArr[iC] != '2') {
                    cArr[iC] = '1';
                }
                return true;
            }
            if (l1Var.containsKey(h0Var) && (i3Var = (i3) l1Var.get(h0Var)) != null) {
                int iOrdinal = i3Var.ordinal();
                com.google.android.gms.internal.measurement.i0 i0Var = com.google.android.gms.internal.measurement.i0.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST;
                if (iOrdinal != 0) {
                    com.google.android.gms.internal.measurement.i0 i0Var2 = com.google.android.gms.internal.measurement.i0.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                    if (iOrdinal != 1) {
                        if (iOrdinal == 2) {
                            return g(h0Var, l1Var2) == i0Var ? f(h0Var, cArr, str3, z11) : e(h0Var, cArr, str2, z5);
                        }
                        if (iOrdinal == 3) {
                            return g(h0Var, l1Var2) == i0Var2 ? e(h0Var, cArr, str2, z5) : f(h0Var, cArr, str3, z11);
                        }
                        c8 = '0';
                    } else if (g(h0Var, l1Var2) != i0Var2) {
                        return f(h0Var, cArr, str3, z11);
                    }
                } else if (g(h0Var, l1Var2) != i0Var) {
                    return e(h0Var, cArr, str2, z5);
                }
                c8 = '8';
            } else {
                c8 = '0';
            }
        }
        if (iC > 0 && cArr[iC] != '2') {
            cArr[iC] = c8;
        }
        return false;
    }

    public static final int c(com.google.android.gms.internal.measurement.h0 h0Var) {
        if (h0Var == com.google.android.gms.internal.measurement.h0.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (h0Var == com.google.android.gms.internal.measurement.h0.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (h0Var == com.google.android.gms.internal.measurement.h0.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        return h0Var == com.google.android.gms.internal.measurement.h0.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE ? 4 : -1;
    }

    public static final String d(com.google.android.gms.internal.measurement.h0 h0Var, String str, String str2) {
        String strValueOf = "0";
        String strValueOf2 = (TextUtils.isEmpty(str) || str.length() < h0Var.zza()) ? strValueOf : String.valueOf(str.charAt(h0Var.zza() - 1));
        if (!TextUtils.isEmpty(str2) && str2.length() >= h0Var.zza()) {
            strValueOf = String.valueOf(str2.charAt(h0Var.zza() - 1));
        }
        return String.valueOf(strValueOf2).concat(String.valueOf(strValueOf));
    }

    public static final boolean e(com.google.android.gms.internal.measurement.h0 h0Var, char[] cArr, String str, boolean z5) {
        char c8;
        int iC = c(h0Var);
        boolean z11 = false;
        if (!z5) {
            c8 = '4';
        } else {
            if (str.length() >= h0Var.zza()) {
                char cCharAt = str.charAt(h0Var.zza() - 1);
                char c11 = '1';
                if (cCharAt == '1') {
                    z11 = true;
                }
                if (iC > 0 && cArr[iC] != '2') {
                    if (cCharAt != '1') {
                        c11 = '6';
                    }
                    cArr[iC] = c11;
                }
                return z11;
            }
            c8 = '0';
        }
        if (iC > 0 && cArr[iC] != '2') {
            cArr[iC] = c8;
        }
        return false;
    }

    public static final boolean f(com.google.android.gms.internal.measurement.h0 h0Var, char[] cArr, String str, boolean z5) {
        char c8;
        int iC = c(h0Var);
        boolean z11 = false;
        if (!z5) {
            c8 = '5';
        } else {
            if (str.length() >= h0Var.zza()) {
                char cCharAt = str.charAt(h0Var.zza() - 1);
                char c11 = '1';
                if (cCharAt == '1') {
                    z11 = true;
                }
                if (iC > 0 && cArr[iC] != '2') {
                    if (cCharAt != '1') {
                        c11 = '7';
                    }
                    cArr[iC] = c11;
                }
                return z11;
            }
            c8 = '0';
        }
        if (iC > 0 && cArr[iC] != '2') {
            cArr[iC] = c8;
        }
        return false;
    }

    public static final com.google.android.gms.internal.measurement.i0 g(com.google.android.gms.internal.measurement.h0 h0Var, uc.l1 l1Var) {
        Object obj = l1Var.get(h0Var);
        if (obj == null) {
            obj = com.google.android.gms.internal.measurement.i0.PURPOSE_RESTRICTION_UNDEFINED;
        }
        return (com.google.android.gms.internal.measurement.i0) obj;
    }
}
