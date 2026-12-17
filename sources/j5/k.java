package j5;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f24765b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24766c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public q50.i f24767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f24768e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, t40.c cVar) {
        super(cVar);
        this.f24768e = lVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f24765b = obj;
        this.f24766c |= IntCompanionObject.MIN_VALUE;
        return this.f24768e.c(null, this);
    }
}
