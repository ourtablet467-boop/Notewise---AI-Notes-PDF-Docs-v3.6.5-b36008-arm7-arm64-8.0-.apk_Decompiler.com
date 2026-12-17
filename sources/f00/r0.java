package f00;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class r0 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i11;
        q0 q0Var = (q0) obj2;
        ((i00.h) ((q0) obj)).getClass();
        int i12 = 3;
        try {
            Class.forName("android.app.Application", false, i00.h.class.getClassLoader());
            i11 = 8;
        } catch (Exception unused) {
            i11 = 3;
        }
        ((i00.h) q0Var).getClass();
        try {
            Class.forName("android.app.Application", false, i00.h.class.getClassLoader());
            i12 = 8;
        } catch (Exception unused2) {
        }
        return i11 - i12;
    }
}
