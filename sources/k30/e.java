package k30;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements c30.b, e30.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f25774b = new e(e30.d.f17706a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f25775a;

    public e(List list) {
        this.f25775a = list;
        e30.d.a(list);
        list.stream().mapToDouble(new e30.c(0)).toArray();
    }

    @Override // e30.b
    public final boolean a(g30.b bVar) {
        int iOrdinal = bVar.f19866e.ordinal();
        return iOrdinal == 0 || iOrdinal == 2;
    }

    public final String toString() {
        return "ExplicitBucketHistogramAggregation(" + this.f25775a.toString() + ")";
    }
}
