package u4;

import android.net.Uri;
import android.os.Bundle;
import com.onesignal.common.IVU.hoJsJDhUUYm;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import na.ac;
import na.bc;
import na.dc;
import w70.kPhI.mpuninjbYrVp;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends p0 {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f40842r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(int i11, boolean z5) {
        super(z5);
        this.f40842r = i11;
    }

    @Override // u4.p0
    public final String b() {
        switch (this.f40842r) {
            case 0:
                return "boolean";
            case 1:
                return "float";
            case 2:
                return "integer";
            case 3:
                return "long";
            case 4:
                return "reference";
            default:
                return "string";
        }
    }

    @Override // u4.p0
    public final Object d(String value) {
        boolean z5;
        int i11;
        String strSubstring;
        long j11;
        int i12;
        switch (this.f40842r) {
            case 0:
                Intrinsics.checkNotNullParameter(value, "value");
                if (Intrinsics.areEqual(value, "true")) {
                    z5 = true;
                } else {
                    if (!Intrinsics.areEqual(value, "false")) {
                        throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
                    }
                    z5 = false;
                }
                return Boolean.valueOf(z5);
            case 1:
                Intrinsics.checkNotNullParameter(value, "value");
                return Float.valueOf(Float.parseFloat(value));
            case 2:
                Intrinsics.checkNotNullParameter(value, "value");
                if (k50.r.J(value, "0x", false)) {
                    String strSubstring2 = value.substring(2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    na.t0.a(16);
                    i11 = Integer.parseInt(strSubstring2, 16);
                } else {
                    i11 = Integer.parseInt(value);
                }
                return Integer.valueOf(i11);
            case 3:
                Intrinsics.checkNotNullParameter(value, "value");
                if (k50.r.i(value, "L", false)) {
                    strSubstring = value.substring(0, value.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                } else {
                    strSubstring = value;
                }
                if (k50.r.J(value, "0x", false)) {
                    String strSubstring3 = strSubstring.substring(2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                    na.t0.a(16);
                    j11 = Long.parseLong(strSubstring3, 16);
                } else {
                    j11 = Long.parseLong(strSubstring);
                }
                return Long.valueOf(j11);
            case 4:
                Intrinsics.checkNotNullParameter(value, "value");
                if (k50.r.J(value, "0x", false)) {
                    String strSubstring4 = value.substring(2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring4, "substring(...)");
                    na.t0.a(16);
                    i12 = Integer.parseInt(strSubstring4, 16);
                } else {
                    i12 = Integer.parseInt(value);
                }
                return Integer.valueOf(i12);
            default:
                Intrinsics.checkNotNullParameter(value, "value");
                if (Intrinsics.areEqual(value, "null")) {
                    return null;
                }
                return value;
        }
    }

    @Override // u4.p0
    public String f(Object obj) {
        switch (this.f40842r) {
            case 5:
                String s4 = (String) obj;
                if (s4 != null) {
                    Intrinsics.checkNotNullParameter(s4, "s");
                    String strEncode = Uri.encode(s4, null);
                    Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
                    if (strEncode != null) {
                        return strEncode;
                    }
                }
                return "null";
            default:
                return super.f(obj);
        }
    }

    @Override // u4.p0
    public final Object a(Bundle source, String key) {
        switch (this.f40842r) {
            case 0:
                Intrinsics.checkNotNullParameter(source, "bundle");
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(source, "source");
                if (!ac.a(source, key) || ac.e(source, key)) {
                    return null;
                }
                Intrinsics.checkNotNullParameter(key, "key");
                boolean z5 = source.getBoolean(key, false);
                if (z5 || !source.getBoolean(key, true)) {
                    return Boolean.valueOf(z5);
                }
                bc.a(key);
                throw null;
            case 1:
                Intrinsics.checkNotNullParameter(source, "bundle");
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(key, "key");
                float f10 = source.getFloat(key, Float.MIN_VALUE);
                if (f10 != Float.MIN_VALUE || source.getFloat(key, Float.MAX_VALUE) != Float.MAX_VALUE) {
                    return Float.valueOf(f10);
                }
                bc.a(key);
                throw null;
            case 2:
                Intrinsics.checkNotNullParameter(source, "bundle");
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(source, "source");
                return Integer.valueOf(ac.b(source, key));
            case 3:
                Intrinsics.checkNotNullParameter(source, "bundle");
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(key, "key");
                long j11 = source.getLong(key, Long.MIN_VALUE);
                if (j11 != Long.MIN_VALUE || source.getLong(key, LongCompanionObject.MAX_VALUE) != LongCompanionObject.MAX_VALUE) {
                    return Long.valueOf(j11);
                }
                bc.a(key);
                throw null;
            case 4:
                Intrinsics.checkNotNullParameter(source, "bundle");
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(source, "source");
                return Integer.valueOf(ac.b(source, key));
            default:
                Intrinsics.checkNotNullParameter(source, "bundle");
                String str = hoJsJDhUUYm.wNX;
                Intrinsics.checkNotNullParameter(key, str);
                Intrinsics.checkNotNullParameter(source, "source");
                if (!ac.a(source, key) || ac.e(source, key)) {
                    return null;
                }
                Intrinsics.checkNotNullParameter(key, str);
                String string = source.getString(key);
                if (string != null) {
                    return string;
                }
                bc.a(key);
                throw null;
        }
    }

    @Override // u4.p0
    public final void e(String key, Bundle bundle, Object obj) {
        switch (this.f40842r) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(bundle, mpuninjbYrVp.jNrjecEX);
                Intrinsics.checkNotNullParameter(key, "key");
                bundle.putBoolean(key, zBooleanValue);
                break;
            case 1:
                float fFloatValue = ((Number) obj).floatValue();
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(bundle, "source");
                Intrinsics.checkNotNullParameter(key, "key");
                bundle.putFloat(key, fFloatValue);
                break;
            case 2:
                int iIntValue = ((Number) obj).intValue();
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(bundle, "source");
                Intrinsics.checkNotNullParameter(key, "key");
                bundle.putInt(key, iIntValue);
                break;
            case 3:
                long jLongValue = ((Number) obj).longValue();
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(bundle, "source");
                Intrinsics.checkNotNullParameter(key, "key");
                bundle.putLong(key, jLongValue);
                break;
            case 4:
                int iIntValue2 = ((Number) obj).intValue();
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(bundle, "source");
                Intrinsics.checkNotNullParameter(key, "key");
                bundle.putInt(key, iIntValue2);
                break;
            default:
                String value = (String) obj;
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(bundle, "source");
                if (value == null) {
                    dc.a(bundle, key);
                } else {
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(value, "value");
                    bundle.putString(key, value);
                }
                break;
        }
    }
}
