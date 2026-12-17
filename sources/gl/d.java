package gl;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e f20621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f20622c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f20623d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f20624e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, v40.c cVar) {
        super(cVar);
        this.f20623d = eVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f20622c = obj;
        this.f20624e |= IntCompanionObject.MIN_VALUE;
        return this.f20623d.a(this);
    }
}
