package j5;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f24782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d50.a f24783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f24784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f24785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24786f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(s sVar, v40.c cVar) {
        super(cVar);
        this.f24785e = sVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f24784d = obj;
        this.f24786f |= IntCompanionObject.MIN_VALUE;
        return this.f24785e.a(null, null, this);
    }
}
