package u0;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f40618d;

    public e(int i11) {
        super(i11);
        this.f40618d = new Object();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // u0.d, u0.c
    public final boolean d(Object instance) {
        boolean zD;
        Intrinsics.checkNotNullParameter(instance, "instance");
        synchronized (this.f40618d) {
            try {
                zD = super.d(instance);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zD;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // u0.d, u0.c
    public final Object j() {
        Object objJ;
        synchronized (this.f40618d) {
            try {
                objJ = super.j();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return objJ;
    }
}
