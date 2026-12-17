package w50;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e f43977e;

    static {
        int i11 = k.f43985c;
        int i12 = k.f43986d;
        long j11 = k.f43987e;
        String str = k.f43983a;
        e eVar = new e();
        eVar.f43979d = new c(i11, i12, j11, str);
        f43977e = eVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // n50.z
    public final String toString() {
        return "Dispatchers.Default";
    }
}
