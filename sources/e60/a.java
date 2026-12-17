package e60;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements a60.a {
    public abstract Object a();

    public abstract int b(Object obj);

    public abstract Iterator c(Object obj);

    public abstract int d(Object obj);

    @Override // a60.a
    public Object deserialize(d60.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        return e(decoder);
    }

    public final Object e(d60.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        Object objA = a();
        int iB = b(objA);
        d60.a aVarA = decoder.a(getDescriptor());
        while (true) {
            int iC = aVarA.C(getDescriptor());
            if (iC == -1) {
                aVarA.c(getDescriptor());
                return h(objA);
            }
            f(aVarA, iC + iB, objA);
        }
    }

    public abstract void f(d60.a aVar, int i11, Object obj);

    public abstract Object g(Object obj);

    public abstract Object h(Object obj);
}
