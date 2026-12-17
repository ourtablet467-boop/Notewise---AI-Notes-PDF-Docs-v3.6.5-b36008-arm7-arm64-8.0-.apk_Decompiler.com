package pa;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i0 implements ne.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g0 f34755e = new g0(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f34756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f34757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f34758d;

    @Override // ne.a
    public /* bridge */ /* synthetic */ ne.a a(Class cls, me.c cVar) {
        ((HashMap) this.f34756b).put(cls, cVar);
        ((HashMap) this.f34757c).remove(cls);
        return this;
    }
}
