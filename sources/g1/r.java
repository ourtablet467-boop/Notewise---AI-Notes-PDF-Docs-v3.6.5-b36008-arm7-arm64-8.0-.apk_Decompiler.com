package g1;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public final class r extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f19756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f19758d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(s sVar, t40.c cVar) {
        super(cVar);
        this.f19758d = sVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f19756b = obj;
        this.f19757c |= IntCompanionObject.MIN_VALUE;
        return this.f19758d.c(null, this);
    }
}
