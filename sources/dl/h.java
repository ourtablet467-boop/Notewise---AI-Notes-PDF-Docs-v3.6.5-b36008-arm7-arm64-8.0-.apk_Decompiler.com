package dl;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f16998b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f16999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f17000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17001e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, v40.c cVar) {
        super(cVar);
        this.f17000d = jVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f16999c = obj;
        this.f17001e |= IntCompanionObject.MIN_VALUE;
        return j.d(this.f17000d, this);
    }
}
