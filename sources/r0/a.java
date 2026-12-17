package r0;

import android.os.Build;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    static {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 30) {
            h.e.b(30);
        }
        if (i11 >= 30) {
            h.e.b(31);
        }
        if (i11 >= 30) {
            h.e.b(33);
        }
        if (i11 >= 30) {
            h.e.b(1000000);
        }
    }

    public static final boolean a() {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 35) {
            if (i11 >= 34) {
                String buildCodename = Build.VERSION.CODENAME;
                Intrinsics.checkNotNullExpressionValue(buildCodename, "CODENAME");
                Intrinsics.checkNotNullParameter("VanillaIceCream", "codename");
                Intrinsics.checkNotNullParameter(buildCodename, "buildCodename");
                if (!Intrinsics.areEqual("REL", buildCodename)) {
                    Locale locale = Locale.ROOT;
                    String upperCase = buildCodename.toUpperCase(locale);
                    Intrinsics.checkNotNullExpressionValue(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                    String upperCase2 = "VanillaIceCream".toUpperCase(locale);
                    Intrinsics.checkNotNullExpressionValue(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                    if (upperCase.compareTo(upperCase2) >= 0) {
                    }
                }
            }
            return false;
        }
        return true;
    }
}
