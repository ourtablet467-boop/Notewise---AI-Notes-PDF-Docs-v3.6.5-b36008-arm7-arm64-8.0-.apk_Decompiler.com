package jj;

import android.os.Process;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements ij.a {
    @Override // ij.a
    public long getCurrentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // ij.a
    public long getProcessUptimeMillis() {
        return SystemClock.uptimeMillis() - Process.getStartUptimeMillis();
    }
}
