package uc;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Set;
import java.util.SortedMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k3 extends b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient j3 f41234i;

    @Override // uc.q, uc.u
    public final Map d() {
        Map map = this.f41291g;
        if (map instanceof NavigableMap) {
            return new h(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new k(this, (SortedMap) map) : new f(this, map);
    }

    @Override // uc.q, uc.u
    public final Set f() {
        Map map = this.f41291g;
        if (map instanceof NavigableMap) {
            return new i(this, (NavigableMap) map);
        }
        return map instanceof SortedMap ? new l(this, (SortedMap) map) : new g(this, map);
    }

    @Override // uc.q
    public final Collection l() {
        return (List) this.f41234i.get();
    }
}
