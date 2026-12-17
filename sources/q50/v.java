package q50;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class v extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w f36614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f36615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f36616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f36617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36618f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, t40.c cVar) {
        super(cVar);
        this.f36617e = wVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f36616d = obj;
        this.f36618f |= IntCompanionObject.MIN_VALUE;
        return this.f36617e.c(null, this);
    }
}
