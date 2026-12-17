package y1;

import android.hardware.HardwareBuffer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public interface c extends AutoCloseable {
    c E(d dVar, boolean z5);

    c G0(d dVar, HardwareBuffer hardwareBuffer, a2.i iVar, d50.a aVar);

    void commit();

    c q(d dVar);

    c s0(d dVar);

    c u0(d dVar, d dVar2);

    c y(d dVar, int i11);
}
