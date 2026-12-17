package kg;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class y extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f26466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f26467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f26468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26469e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(q qVar, v40.c cVar) {
        super(cVar);
        this.f26468d = qVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f26467c = obj;
        this.f26469e |= IntCompanionObject.MIN_VALUE;
        return this.f26468d.a(null, this);
    }
}
