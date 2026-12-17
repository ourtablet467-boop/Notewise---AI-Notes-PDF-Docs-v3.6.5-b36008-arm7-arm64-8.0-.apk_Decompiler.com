package kg;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u0 extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f26443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v0 f26444c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f26445d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(v0 v0Var, v40.c cVar) {
        super(cVar);
        this.f26444c = v0Var;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f26443b = obj;
        this.f26445d |= IntCompanionObject.MIN_VALUE;
        return v0.a(this.f26444c, this);
    }
}
