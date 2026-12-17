package ae;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k extends InputStream {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f328b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f329c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f330d;

    public k(m mVar, j jVar) {
        this.f330d = mVar;
        this.f328b = mVar.D(jVar.f326a + 4);
        this.f329c = jVar.f327b;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) throws IOException {
        if (bArr == null) {
            throw new NullPointerException("buffer");
        }
        if ((i11 | i12) < 0 || i12 > bArr.length - i11) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i13 = this.f329c;
        if (i13 <= 0) {
            return -1;
        }
        if (i12 > i13) {
            i12 = i13;
        }
        int i14 = this.f328b;
        m mVar = this.f330d;
        mVar.z(i14, bArr, i11, i12);
        this.f328b = mVar.D(this.f328b + i12);
        this.f329c -= i12;
        return i12;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.f329c == 0) {
            return -1;
        }
        m mVar = this.f330d;
        mVar.f332b.seek(this.f328b);
        int i11 = mVar.f332b.read();
        this.f328b = mVar.D(this.f328b + 1);
        this.f329c--;
        return i11;
    }
}
