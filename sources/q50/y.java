package q50;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public final class y extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l6.k f36626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f36627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l6.k f36629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f36630f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(l6.k kVar, t40.c cVar) {
        super(cVar);
        this.f36629e = kVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f36627c = obj;
        this.f36628d |= IntCompanionObject.MIN_VALUE;
        return this.f36629e.c(null, this);
    }
}
