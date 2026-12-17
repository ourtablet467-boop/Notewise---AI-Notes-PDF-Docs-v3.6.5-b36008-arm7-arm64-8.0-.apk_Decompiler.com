package r;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f37201f = new HashMap();

    @Override // r.f
    public final c a(Object obj) {
        return (c) this.f37201f.get(obj);
    }

    @Override // r.f
    public final Object b(Object obj) {
        Object objB = super.b(obj);
        this.f37201f.remove(obj);
        return objB;
    }
}
