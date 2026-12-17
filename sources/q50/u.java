package q50;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public final class u extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36608c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f36609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public o f36610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i f36611f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Throwable f36612g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f36613h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(o oVar, t40.c cVar) {
        super(cVar);
        this.f36609d = oVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f36607b = obj;
        this.f36608c |= IntCompanionObject.MIN_VALUE;
        return this.f36609d.a(null, this);
    }
}
