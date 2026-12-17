package p2;

import java.io.InputStream;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends InputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f34110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f34111c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f34113e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f34114f = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f34112d = new byte[1];

    public g(f fVar, h hVar) {
        this.f34110b = fVar;
        this.f34111c = hVar;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (!this.f34114f) {
            this.f34110b.close();
            this.f34114f = true;
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        byte[] bArr = this.f34112d;
        if (read(bArr, 0, bArr.length) == -1) {
            return -1;
        }
        return bArr[0] & MessagePack.Code.EXT_TIMESTAMP;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) {
        tc.b.q(!this.f34114f);
        boolean z5 = this.f34113e;
        f fVar = this.f34110b;
        if (!z5) {
            fVar.m(this.f34111c);
            this.f34113e = true;
        }
        int i13 = fVar.read(bArr, i11, i12);
        if (i13 == -1) {
            return -1;
        }
        return i13;
    }
}
