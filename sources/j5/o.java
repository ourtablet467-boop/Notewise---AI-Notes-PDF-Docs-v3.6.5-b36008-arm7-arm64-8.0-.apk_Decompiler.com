package j5;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f24779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f24780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f24781e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(s sVar, v40.c cVar) {
        super(cVar);
        this.f24780d = sVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f24779c = obj;
        this.f24781e |= IntCompanionObject.MIN_VALUE;
        return this.f24780d.e(null, null, this);
    }
}
