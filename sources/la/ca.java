package la;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class ca {
    public static final boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && Intrinsics.areEqual(obj, obj2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static final List b(String name, List list) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(list, "list");
        boolean z5 = list instanceof hm.d;
        ?? r11 = list;
        if (z5) {
            r11 = ((hm.d) list).f22243c;
        }
        if (r11 == p40.s.f34277b || (r11 instanceof hm.a)) {
            return r11;
        }
        hm.a aVar = new hm.a(r11);
        if (aVar.contains(null)) {
            throw new IllegalArgumentException(name.concat(".contains(null)").toString());
        }
        return aVar;
    }

    public static final String c(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        StringBuilder sb2 = new StringBuilder(value.length());
        for (int i11 = 0; i11 < value.length(); i11++) {
            char cCharAt = value.charAt(i11);
            if (k50.r.g(",[]{}\\", cCharAt)) {
                sb2.append('\\');
            }
            sb2.append(cCharAt);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
