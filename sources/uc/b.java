package uc;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends q implements w2 {
    @Override // uc.q, uc.i3
    /* JADX INFO: renamed from: get */
    public final Collection n(Object obj) {
        return (List) super.n(obj);
    }

    @Override // uc.q
    public final Collection m(Object obj, Collection collection) {
        List list = (List) collection;
        return list instanceof RandomAccess ? new j(this, obj, list, null) : new o(this, obj, list, null);
    }

    @Override // uc.q, uc.i3
    /* JADX INFO: renamed from: get */
    public final List n(Object obj) {
        return (List) super.n(obj);
    }
}
