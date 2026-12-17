package na;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class of {
    public static final String a(Object[] objArr, int i11, int i12, p40.e eVar) {
        StringBuilder sb2 = new StringBuilder((i12 * 3) + 2);
        sb2.append("[");
        for (int i13 = 0; i13 < i12; i13++) {
            if (i13 > 0) {
                sb2.append(", ");
            }
            Object obj = objArr[i11 + i13];
            if (obj == eVar) {
                sb2.append("(this Collection)");
            } else {
                sb2.append(obj);
            }
        }
        sb2.append("]");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final void b(int i11, int i12, Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        while (i11 < i12) {
            Intrinsics.checkNotNullParameter(objArr, "<this>");
            objArr[i11] = null;
            i11++;
        }
    }
}
