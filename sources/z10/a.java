package z10;

import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends InputStream {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f47328d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RandomAccessFile f47329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FileChannel f47330c;

    public a(RandomAccessFile randomAccessFile, FileChannel fileChannel) {
        this.f47329b = randomAccessFile;
        this.f47330c = fileChannel;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f47330c.close();
        this.f47329b.close();
    }

    @Override // java.io.InputStream
    public final int read() {
        return this.f47329b.read();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return this.f47329b.read(bArr);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i11, int i12) {
        return this.f47329b.read(bArr, i11, i12);
    }
}
