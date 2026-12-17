package k30;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements c30.b, e30.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f25778a = new h();

    @Override // e30.b
    public final boolean a(g30.b bVar) {
        int iOrdinal = bVar.f19866e.ordinal();
        return iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4;
    }

    public final String toString() {
        return "SumAggregation";
    }
}
