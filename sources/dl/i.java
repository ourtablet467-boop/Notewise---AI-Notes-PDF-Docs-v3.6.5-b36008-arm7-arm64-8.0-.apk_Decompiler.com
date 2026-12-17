package dl;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f17002b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f17003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f17004d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17005e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, v40.c cVar) {
        super(cVar);
        this.f17004d = jVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f17003c = obj;
        this.f17005e |= IntCompanionObject.MIN_VALUE;
        return this.f17004d.e(this);
    }
}
