package g1;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v40.i f19759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n50.u f19760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m1 f19761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t40.i f19762d;

    /* JADX WARN: Multi-variable type inference failed */
    public r0(d50.b transform, n50.u ack, m1 m1Var, t40.i callerContext) {
        Intrinsics.checkNotNullParameter(transform, "transform");
        Intrinsics.checkNotNullParameter(ack, "ack");
        Intrinsics.checkNotNullParameter(callerContext, "callerContext");
        this.f19759a = (v40.i) transform;
        this.f19760b = ack;
        this.f19761c = m1Var;
        this.f19762d = callerContext;
    }
}
