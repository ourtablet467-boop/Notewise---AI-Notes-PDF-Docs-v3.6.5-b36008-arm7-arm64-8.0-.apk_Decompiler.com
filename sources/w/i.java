package w;

import java.util.ConcurrentModificationException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f43696a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f43697b = new Object();

    public static final void a(l lVar) {
        int i11 = lVar.f43710e;
        int[] iArr = lVar.f43708c;
        Object[] objArr = lVar.f43709d;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            Object obj = objArr[i13];
            if (obj != f43697b) {
                if (i13 != i12) {
                    iArr[i12] = iArr[i13];
                    objArr[i12] = obj;
                    objArr[i13] = null;
                }
                i12++;
            }
        }
        lVar.f43707b = false;
        lVar.f43710e = i12;
    }

    public static final void b(f fVar, int i11) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        int[] iArr = new int[i11];
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        fVar.f43688b = iArr;
        Object[] objArr = new Object[i11];
        Intrinsics.checkNotNullParameter(objArr, "<set-?>");
        fVar.f43689c = objArr;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static final int c(f fVar, Object obj, int i11) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        int i12 = fVar.f43690d;
        if (i12 == 0) {
            return -1;
        }
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        try {
            int iA = x.a.a(fVar.f43688b, fVar.f43690d, i11);
            if (iA < 0 || Intrinsics.areEqual(obj, fVar.f43689c[iA])) {
                return iA;
            }
            int i13 = iA + 1;
            while (i13 < i12 && fVar.f43688b[i13] == i11) {
                if (Intrinsics.areEqual(obj, fVar.f43689c[i13])) {
                    return i13;
                }
                i13++;
            }
            for (int i14 = iA - 1; i14 >= 0 && fVar.f43688b[i14] == i11; i14--) {
                if (Intrinsics.areEqual(obj, fVar.f43689c[i14])) {
                    return i14;
                }
            }
            return ~i13;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
