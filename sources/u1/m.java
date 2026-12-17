package u1;

import android.hardware.HardwareBuffer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m {
    public final boolean a(long j11) {
        return HardwareBuffer.isSupported(1, 1, 1, 1, j11 | 2816);
    }

    public final long b() {
        return a(4294967296L) ? 4294970112L : 2864L;
    }
}
