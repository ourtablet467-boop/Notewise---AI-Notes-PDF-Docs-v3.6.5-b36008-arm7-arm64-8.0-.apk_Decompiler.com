package uc;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class v2 extends p1 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Set f41341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f1 f41342g;

    public v2(HashSet hashSet, f1 f1Var) {
        super(1);
        this.f41341f = hashSet;
        this.f41342g = f1Var;
    }

    @Override // uc.p1, uc.x0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f41341f.contains(obj);
    }

    @Override // uc.p1, uc.x0
    public final boolean f() {
        return false;
    }

    @Override // uc.p1
    public final Object get(int i11) {
        return this.f41342g.get(i11);
    }

    @Override // uc.p1, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f41342g.size();
    }
}
