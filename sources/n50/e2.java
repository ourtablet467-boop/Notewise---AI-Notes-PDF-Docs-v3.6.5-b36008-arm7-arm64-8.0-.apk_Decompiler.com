package n50;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e2 extends z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e2 f29812d = new e2();

    @Override // n50.z
    public final void j(t40.i iVar, Runnable runnable) {
        i2 i2Var = (i2) iVar.get(i2.f29831d);
        if (i2Var == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
        i2Var.f29832c = true;
    }

    @Override // n50.z
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
