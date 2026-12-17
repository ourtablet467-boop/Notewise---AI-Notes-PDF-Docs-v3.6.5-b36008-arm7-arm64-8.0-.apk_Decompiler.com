package x10;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.concurrent.atomic.AtomicBoolean;
import u20.c;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f44826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z10.a f44827c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c7.a f44828d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f44830f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f44831g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f44829e = c.f40811a;

    public a(File file, long j11, a20.a aVar) throws IOException {
        this.f44826b = file;
        this.f44830f = j11 + aVar.f55c;
        int i11 = z10.a.f47328d;
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rwd");
        FileChannel channel = randomAccessFile.getChannel();
        channel.force(false);
        z10.a aVar2 = new z10.a(randomAccessFile, channel);
        this.f44827c = aVar2;
        this.f44828d = new c7.a(aVar2, 1);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f44831g.compareAndSet(false, true)) {
            this.f44828d.close();
        }
    }

    public final synchronized void s() {
        close();
        if (!this.f44826b.delete()) {
            throw new IOException("Could not delete file: " + this.f44826b);
        }
    }

    public final synchronized void t() {
        z10.a aVar = this.f44827c;
        FileChannel fileChannel = aVar.f47330c;
        RandomAccessFile randomAccessFile = aVar.f47329b;
        long filePointer = randomAccessFile.getFilePointer();
        if (filePointer != 0) {
            long size = fileChannel.size() - filePointer;
            if (size > 0) {
                byte[] bArr = new byte[(int) size];
                randomAccessFile.read(bArr);
                randomAccessFile.seek(0L);
                fileChannel.truncate(size);
                randomAccessFile.write(bArr);
                randomAccessFile.seek(0L);
            } else {
                fileChannel.truncate(0L);
            }
        }
        if (this.f44827c.f47330c.size() == 0) {
            s();
        }
    }

    public final String toString() {
        return "ReadableFile{file=" + this.f44826b + '}';
    }
}
