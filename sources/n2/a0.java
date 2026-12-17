package n2;

import android.os.Handler;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ArrayList f29631b = new ArrayList(50);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f29632a;

    public a0(Handler handler) {
        this.f29632a = handler;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static z d() {
        z zVar;
        ArrayList arrayList = f29631b;
        synchronized (arrayList) {
            try {
                zVar = arrayList.isEmpty() ? new z() : (z) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return zVar;
    }

    public final z a(int i11) {
        z zVarD = d();
        zVarD.f29747a = this.f29632a.obtainMessage(i11);
        return zVarD;
    }

    public final z b(int i11, int i12, int i13) {
        z zVarD = d();
        zVarD.f29747a = this.f29632a.obtainMessage(i11, i12, i13);
        return zVarD;
    }

    public final z c(int i11, Object obj) {
        z zVarD = d();
        zVarD.f29747a = this.f29632a.obtainMessage(i11, obj);
        return zVarD;
    }

    public final boolean e(Runnable runnable) {
        return this.f29632a.post(runnable);
    }

    public final void f(int i11) {
        tc.b.e(i11 != 0);
        this.f29632a.removeMessages(i11);
    }

    public final boolean g(int i11) {
        return this.f29632a.sendEmptyMessage(i11);
    }
}
