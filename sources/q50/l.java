package q50;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f36566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f36567d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f36568e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public i f36569f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar, t40.c cVar) {
        super(cVar);
        this.f36567d = mVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f36565b = obj;
        this.f36566c |= IntCompanionObject.MIN_VALUE;
        return this.f36567d.a(null, this);
    }
}
