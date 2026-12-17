package uc;

import java.math.RoundingMode;
import java.util.AbstractList;
import java.util.List;
import oa.yb;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class x2 extends AbstractList {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f41353b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f41354c;

    public x2(int i11, List list) {
        this.f41353b = list;
        this.f41354c = i11;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i11) {
        tc.b.h(i11, size());
        int i12 = this.f41354c;
        int i13 = i11 * i12;
        List list = this.f41353b;
        return list.subList(i13, Math.min(i12 + i13, list.size()));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f41353b.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        int size = this.f41353b.size();
        RoundingMode roundingMode = RoundingMode.CEILING;
        return yb.b(size, this.f41354c);
    }
}
