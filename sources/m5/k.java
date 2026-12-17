package m5;

import java.util.Collection;
import k50.r;
import kotlin.jvm.internal.Intrinsics;
import p40.p;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static final boolean a(String current, String str) {
        Intrinsics.checkNotNullParameter(current, "current");
        if (Intrinsics.areEqual(current, str)) {
            return true;
        }
        if (current.length() != 0) {
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                if (i11 >= current.length()) {
                    if (i12 != 0) {
                        break;
                    }
                    String strSubstring = current.substring(1, current.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    return Intrinsics.areEqual(r.R(strSubstring).toString(), str);
                }
                char cCharAt = current.charAt(i11);
                int i14 = i13 + 1;
                if (i13 == 0 && cCharAt != '(') {
                    break;
                }
                if (cCharAt != '(') {
                    if (cCharAt == ')') {
                        i12--;
                        if (i12 == 0 && i13 != current.length() - 1) {
                            break;
                        }
                    }
                    i11++;
                    i13 = i14;
                } else {
                    i12++;
                }
                i11++;
                i13 = i14;
            }
        }
        return false;
    }

    public static final String b(Collection collection) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        if (collection.isEmpty()) {
            return " }";
        }
        return k50.k.b(p.D(collection, ",\n", "\n", "\n", null, 56)) + "},";
    }

    public static final String c(Collection collection) {
        return k50.k.b(p.D(collection, ",", null, null, null, 62)) + k50.k.b(" }");
    }

    public static final String d(Collection collection) {
        return k50.k.b(p.D(collection, ",", null, null, null, 62)) + k50.k.b("},");
    }
}
