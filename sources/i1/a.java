package i1;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f22870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f22871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f22872d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, v40.c cVar) {
        super(cVar);
        this.f22871c = bVar;
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f22870b = obj;
        this.f22872d |= IntCompanionObject.MIN_VALUE;
        return this.f22871c.a(null, this);
    }
}
