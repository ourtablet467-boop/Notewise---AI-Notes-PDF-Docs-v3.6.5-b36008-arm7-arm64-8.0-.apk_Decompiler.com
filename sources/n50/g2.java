package n50;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g2 implements t40.g, t40.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g2 f29826b = new g2();

    @Override // t40.i
    public final Object fold(Object obj, d50.b operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return operation.invoke(obj, this);
    }

    @Override // t40.i
    public final t40.g get(t40.h hVar) {
        return oa.y.a(this, hVar);
    }

    @Override // t40.i
    public final t40.i minusKey(t40.h hVar) {
        return oa.y.b(this, hVar);
    }

    @Override // t40.i
    public final t40.i plus(t40.i iVar) {
        return oa.y.c(this, iVar);
    }

    @Override // t40.g
    public final t40.h getKey() {
        return this;
    }
}
