package y2;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends q2.d {
    public long k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f45867l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f45868m;

    @Override // q2.d
    public final void s() {
        super.s();
        this.f45867l = 0;
    }

    public final boolean w(q2.d dVar) {
        ByteBuffer byteBuffer;
        tc.b.e(!dVar.f(1073741824));
        tc.b.e(!dVar.f(268435456));
        tc.b.e(!dVar.f(4));
        if (x()) {
            if (this.f45867l < this.f45868m) {
                ByteBuffer byteBuffer2 = dVar.f36107f;
                if (byteBuffer2 != null && (byteBuffer = this.f36107f) != null) {
                    if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    }
                }
            }
            return false;
        }
        int i11 = this.f45867l;
        this.f45867l = i11 + 1;
        if (i11 == 0) {
            this.f36109h = dVar.f36109h;
            if (dVar.f(1)) {
                this.f26237c = 1;
            }
        }
        ByteBuffer byteBuffer3 = dVar.f36107f;
        if (byteBuffer3 != null) {
            u(byteBuffer3.remaining());
            this.f36107f.put(byteBuffer3);
        }
        this.k = dVar.f36109h;
        return true;
    }

    public final boolean x() {
        return this.f45867l > 0;
    }
}
