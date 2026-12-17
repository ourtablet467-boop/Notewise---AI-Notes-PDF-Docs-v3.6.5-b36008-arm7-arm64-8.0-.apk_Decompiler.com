package na;

import kotlin.jvm.internal.Intrinsics;
import lr.JO.FNWFiOIt;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class jb {
    public static final void a(long j11, byte[] dst, int i11, int i12, int i13) {
        Intrinsics.checkNotNullParameter(dst, "dst");
        Intrinsics.checkNotNullParameter(dst, "dst");
        int i14 = 7 - i12;
        int i15 = 8 - i13;
        if (i15 > i14) {
            return;
        }
        while (true) {
            int i16 = k50.d.f25833a[(int) ((j11 >> (i14 << 3)) & 255)];
            int i17 = i11 + 1;
            dst[i11] = (byte) (i16 >> 8);
            i11 += 2;
            dst[i17] = (byte) i16;
            if (i14 == i15) {
                return;
            } else {
                i14--;
            }
        }
    }

    public static final void b(int i11, String inputString, String str) {
        Intrinsics.checkNotNullParameter(inputString, "inputString");
        Intrinsics.checkNotNullParameter(str, FNWFiOIt.gLDRkyH);
        StringBuilder sbN = a2.b.n(i11, "Expected ", str, " at index ", ", but was '");
        sbN.append(inputString.charAt(i11));
        sbN.append('\'');
        throw new IllegalArgumentException(sbN.toString());
    }
}
