package k30;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements c30.b, e30.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f25770a = new b();

    @Override // e30.b
    public final boolean a(g30.b bVar) {
        int iOrdinal = bVar.f19866e.ordinal();
        return iOrdinal == 0 || iOrdinal == 2;
    }

    public final String toString() {
        return "Base2ExponentialHistogramAggregation{maxBuckets=160,maxScale=20}";
    }
}
