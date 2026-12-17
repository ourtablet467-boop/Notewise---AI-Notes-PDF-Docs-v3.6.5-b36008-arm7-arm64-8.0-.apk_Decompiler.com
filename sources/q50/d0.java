package q50;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public final class d0 extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36522c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l6.k f36523d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f36524e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i f36525f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(l6.k kVar, t40.c cVar) {
        super(cVar);
        this.f36523d = kVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f36521b = obj;
        this.f36522c |= IntCompanionObject.MIN_VALUE;
        return this.f36523d.c(null, this);
    }
}
