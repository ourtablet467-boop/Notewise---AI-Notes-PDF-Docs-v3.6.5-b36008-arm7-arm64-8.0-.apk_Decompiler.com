package q50;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public final class q extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f36595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public o f36596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i f36597f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(o oVar, t40.c cVar) {
        super(cVar);
        this.f36595d = oVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f36593b = obj;
        this.f36594c |= IntCompanionObject.MIN_VALUE;
        return this.f36595d.a(null, this);
    }
}
