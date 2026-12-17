package q50;

import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f36532b;

    public g(h hVar) {
        this.f36532b = hVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, g60.v] */
    @Override // q50.h
    public final Object a(i iVar, t40.c cVar) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = r50.b.f37719b;
        Object objA = this.f36532b.a(new f(this, objectRef, iVar), cVar);
        return objA == u40.a.f40975b ? objA : o40.w.f31517a;
    }
}
