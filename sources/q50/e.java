package q50;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f36527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36528d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, t40.c cVar) {
        super(cVar);
        this.f36527c = fVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f36526b = obj;
        this.f36528d |= IntCompanionObject.MIN_VALUE;
        return this.f36527c.c(null, this);
    }
}
