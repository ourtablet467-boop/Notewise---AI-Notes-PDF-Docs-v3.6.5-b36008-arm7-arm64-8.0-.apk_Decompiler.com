package r50;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f37725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f37726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f37727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f37728e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f37729f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, t40.c cVar) {
        super(cVar);
        this.f37728e = hVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f37727d = obj;
        this.f37729f |= IntCompanionObject.MIN_VALUE;
        return this.f37728e.c(null, this);
    }
}
