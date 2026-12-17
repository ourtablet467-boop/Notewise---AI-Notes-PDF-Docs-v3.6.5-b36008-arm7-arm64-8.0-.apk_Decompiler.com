package q50;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p50.q f36507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f36508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f36509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36510e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, v40.c cVar2) {
        super(cVar2);
        this.f36509d = cVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f36508c = obj;
        this.f36510e |= IntCompanionObject.MIN_VALUE;
        return this.f36509d.c(null, this);
    }
}
