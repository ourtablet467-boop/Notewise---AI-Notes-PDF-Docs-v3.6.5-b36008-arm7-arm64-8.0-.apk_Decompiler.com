package dl;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class n extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f17016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h10.i f17017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b10.a f17018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f17019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f17020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17021g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o oVar, v40.c cVar) {
        super(cVar);
        this.f17020f = oVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f17019e = obj;
        this.f17021g |= IntCompanionObject.MIN_VALUE;
        return this.f17020f.a(null, null, null, null, null, null, this);
    }
}
