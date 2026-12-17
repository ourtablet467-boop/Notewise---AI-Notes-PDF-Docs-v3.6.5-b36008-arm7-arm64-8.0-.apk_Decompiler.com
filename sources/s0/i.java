package s0;

import android.os.Process;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i extends Thread {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f38514b;

    public i(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.f38514b = 10;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f38514b);
        super.run();
    }
}
