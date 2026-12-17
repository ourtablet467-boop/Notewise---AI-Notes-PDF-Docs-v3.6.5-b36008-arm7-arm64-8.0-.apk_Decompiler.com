package y2;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import xq.z0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public interface l {
    void a(Bundle bundle);

    void b(long j11, int i11, int i12, int i13);

    void d(int i11, q2.b bVar, long j11, int i12);

    void e(int i11);

    void f(h3.j jVar, Handler handler);

    void flush();

    MediaFormat g();

    default boolean h(sd.d dVar) {
        return false;
    }

    void i();

    void j(int i11, long j11);

    int k();

    int l(MediaCodec.BufferInfo bufferInfo);

    void m(int i11);

    ByteBuffer n(int i11);

    void o(Surface surface);

    ByteBuffer p(int i11);

    default void q(z0 z0Var) {
        z0Var.run();
    }

    void r(ArrayList arrayList);

    void release();

    void s(ArrayList arrayList);
}
