package oa;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    public static t40.g a(t40.g gVar, t40.h key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!Intrinsics.areEqual(gVar.getKey(), key)) {
            return null;
        }
        Intrinsics.checkNotNull(gVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
        return gVar;
    }

    public static t40.i b(t40.g gVar, t40.h key) {
        t40.g gVar2 = gVar;
        Intrinsics.checkNotNullParameter(key, "key");
        boolean zAreEqual = Intrinsics.areEqual(gVar2.getKey(), key);
        t40.i iVar = gVar2;
        if (zAreEqual) {
            iVar = t40.j.f39952b;
        }
        return iVar;
    }

    public static t40.i c(t40.g gVar, t40.i context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(context, "context");
        return context == t40.j.f39952b ? gVar : (t40.i) context.fold(gVar, new g1.j(9));
    }
}
