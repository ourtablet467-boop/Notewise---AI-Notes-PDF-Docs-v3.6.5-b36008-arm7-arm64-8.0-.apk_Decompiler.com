package u50;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f40996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f40997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f40998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f40999e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, t40.c cVar) {
        super(cVar);
        this.f40998d = dVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f40997c = obj;
        this.f40999e |= IntCompanionObject.MIN_VALUE;
        return d.Z(this.f40998d, this);
    }
}
