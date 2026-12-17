package m60;

import kotlin.jvm.internal.Intrinsics;
import l60.h0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d {
    /* JADX WARN: Code duplicated, block: B:11:0x0029 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x002a  */
    public static final int a(h0 h0Var, int i11) {
        int i12;
        Intrinsics.checkNotNullParameter(h0Var, "<this>");
        int[] iArr = h0Var.f27199g;
        int i13 = i11 + 1;
        int length = h0Var.f27198f.length;
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        int i14 = length - 1;
        int i15 = 0;
        while (i15 <= i14) {
            i12 = (i15 + i14) >>> 1;
            int i16 = iArr[i12];
            if (i16 < i13) {
                i15 = i12 + 1;
            } else {
                if (i16 <= i13) {
                    if (i12 >= 0) {
                        return i12;
                    }
                    return ~i12;
                }
                i14 = i12 - 1;
            }
        }
        i12 = (-i15) - 1;
        if (i12 >= 0) {
            return i12;
        }
        return ~i12;
    }
}
