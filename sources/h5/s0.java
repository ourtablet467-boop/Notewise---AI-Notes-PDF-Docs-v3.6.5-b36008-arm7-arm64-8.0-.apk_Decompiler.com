package h5;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s0 extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f21954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f21955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f21956d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21957e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(t0 t0Var, t40.c cVar) {
        super(cVar);
        this.f21956d = t0Var;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f21955c = obj;
        this.f21957e |= IntCompanionObject.MIN_VALUE;
        return this.f21956d.c(null, this);
    }
}
