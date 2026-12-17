package h00;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class s4 extends w4 {
    @Override // h00.w4
    public final boolean r(t4 t4Var) {
        synchronized (t4Var) {
            try {
                if (t4Var.f21435d != 0) {
                    return false;
                }
                t4Var.f21435d = -1;
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // h00.w4
    public final void s(t4 t4Var) {
        synchronized (t4Var) {
            t4Var.f21435d = 0;
        }
    }
}
