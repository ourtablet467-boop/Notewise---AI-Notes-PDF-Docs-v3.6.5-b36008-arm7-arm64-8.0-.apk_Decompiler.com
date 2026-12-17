package q2;

import androidx.media3.decoder.DecoderInputBuffer$InsufficientCapacityException;
import java.nio.ByteBuffer;
import k2.d0;
import k2.t;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class d extends kb.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public t f36105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f36106e = new b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ByteBuffer f36107f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f36108g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f36109h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ByteBuffer f36110i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f36111j;

    static {
        d0.a("media3.decoder");
    }

    public d(int i11) {
        this.f36111j = i11;
    }

    public void s() {
        this.f26237c = 0;
        ByteBuffer byteBuffer = this.f36107f;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f36110i;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f36108g = false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final ByteBuffer t(int i11) {
        int i12 = this.f36111j;
        if (i12 == 1) {
            return ByteBuffer.allocate(i11);
        }
        if (i12 == 2) {
            return ByteBuffer.allocateDirect(i11);
        }
        ByteBuffer byteBuffer = this.f36107f;
        throw new DecoderInputBuffer$InsufficientCapacityException("Buffer too small (" + (byteBuffer == null ? 0 : byteBuffer.capacity()) + " < " + i11 + ")");
    }

    public final void u(int i11) {
        ByteBuffer byteBuffer = this.f36107f;
        if (byteBuffer == null) {
            this.f36107f = t(i11);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i12 = i11 + iPosition;
        if (iCapacity >= i12) {
            this.f36107f = byteBuffer;
            return;
        }
        ByteBuffer byteBufferT = t(i12);
        byteBufferT.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferT.put(byteBuffer);
        }
        this.f36107f = byteBufferT;
    }

    public final void v() {
        ByteBuffer byteBuffer = this.f36107f;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f36110i;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}
