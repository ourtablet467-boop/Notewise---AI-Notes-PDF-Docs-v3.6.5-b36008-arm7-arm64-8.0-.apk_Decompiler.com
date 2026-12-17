package q50;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class s extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public t f36601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f36602c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f36603d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36604e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, t40.c cVar) {
        super(cVar);
        this.f36603d = tVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f36602c = obj;
        this.f36604e |= IntCompanionObject.MIN_VALUE;
        return this.f36603d.c(null, this);
    }
}
