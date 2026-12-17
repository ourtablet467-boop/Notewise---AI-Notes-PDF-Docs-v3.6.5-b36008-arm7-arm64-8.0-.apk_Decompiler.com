package r50;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f37739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l f37740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37741d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, t40.c cVar) {
        super(cVar);
        this.f37740c = lVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f37739b = obj;
        this.f37741d |= IntCompanionObject.MIN_VALUE;
        return this.f37740c.c(null, this);
    }
}
