package k1;

import g1.h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f25437a;

    public c(h delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f25437a = delegate;
    }

    @Override // g1.h
    public final Object a(d50.b bVar, v40.c cVar) {
        return this.f25437a.a(new b(bVar, null, 0), cVar);
    }

    @Override // g1.h
    public final q50.h getData() {
        return this.f25437a.getData();
    }
}
