package j3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public interface g0 {
    void a(long j11, int i11, int i12, int i13, f0 f0Var);

    default void b(int i11, n2.r rVar) {
        g(rVar, i11, 0);
    }

    void c(k2.t tVar);

    default void d(long j11) {
    }

    int e(k2.k kVar, int i11, boolean z5);

    default int f(k2.k kVar, int i11, boolean z5) {
        return e(kVar, i11, z5);
    }

    void g(n2.r rVar, int i11, int i12);
}
