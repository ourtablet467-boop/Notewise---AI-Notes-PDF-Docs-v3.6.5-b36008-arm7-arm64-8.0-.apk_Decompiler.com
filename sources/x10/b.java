package x10;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import u20.c;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f44832b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a20.a f44833c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f44835e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final FileOutputStream f44836f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f44838h;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f44837g = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f44834d = c.f40811a;

    public b(File file, long j11, a20.a aVar) {
        this.f44832b = file;
        this.f44833c = aVar;
        this.f44835e = j11 + aVar.f53a;
        this.f44838h = (int) file.length();
        this.f44836f = new FileOutputStream(file);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f44837g.compareAndSet(false, true)) {
            this.f44836f.close();
        }
    }

    public final String toString() {
        return "WritableFile{file=" + this.f44832b + '}';
    }
}
