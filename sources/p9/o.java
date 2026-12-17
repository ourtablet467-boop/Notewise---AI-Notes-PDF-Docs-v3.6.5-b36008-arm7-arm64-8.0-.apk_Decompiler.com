package p9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o implements b, c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static o f34547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p f34548d = new p(0, false, false, 0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f34549b;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized o a() {
        try {
            if (f34547c == null) {
                f34547c = new o();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f34547c;
    }

    @Override // p9.b
    public void onConnected() {
        ((com.google.android.gms.common.api.j) this.f34549b).onConnected(null);
    }

    @Override // p9.c
    public void onConnectionFailed(n9.b bVar) {
        ((com.google.android.gms.common.api.k) this.f34549b).onConnectionFailed(bVar);
    }

    @Override // p9.b
    public void onConnectionSuspended(int i11) {
        ((com.google.android.gms.common.api.j) this.f34549b).onConnectionSuspended(i11);
    }
}
