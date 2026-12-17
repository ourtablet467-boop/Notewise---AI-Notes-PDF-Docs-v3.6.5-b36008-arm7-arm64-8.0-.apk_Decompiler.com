package w10;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.time.Clock;
import java.time.Instant;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final File f43754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a20.a f43755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public x10.a f43756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public x10.b f43757e;

    public b(File file, a20.a aVar) {
        this.f43754b = file;
        this.f43755c = aVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            try {
                x10.a aVar = this.f43756d;
                if (aVar != null) {
                    aVar.close();
                }
                x10.b bVar = this.f43757e;
                if (bVar != null) {
                    bVar.close();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final File s() {
        x10.b bVar;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        Instant instant = Clock.systemUTC().instant();
        long millis = timeUnit.toMillis(TimeUnit.SECONDS.toNanos(instant.getEpochSecond()) + ((long) instant.getNano()));
        File[] fileArrListFiles = this.f43754b.listFiles();
        File file = null;
        if (fileArrListFiles != null) {
            long j11 = 0;
            for (File file2 : fileArrListFiles) {
                long j12 = Long.parseLong(file2.getName());
                a20.a aVar = this.f43755c;
                if (millis >= aVar.f54b + j12 && millis <= aVar.f55c + j12 && (file == null || j12 < j11)) {
                    file = file2;
                    j11 = j12;
                }
            }
        }
        if (file != null && (bVar = this.f43757e) != null && file.equals(bVar.f44832b)) {
            this.f43757e.close();
        }
        return file;
    }

    public final void t(File[] fileArr) throws IOException {
        if (fileArr.length > 0) {
            int length = 0;
            for (File file : fileArr) {
                length += (int) file.length();
            }
            if (length + 1048576 > 10485760) {
                File file2 = null;
                for (File file3 : fileArr) {
                    if (file2 == null || file3.getName().compareTo(file2.getName()) < 0) {
                        file2 = file3;
                    }
                }
                Objects.requireNonNull(file2);
                x10.a aVar = this.f43756d;
                if (aVar != null && file2.equals(aVar.f44826b)) {
                    this.f43756d.close();
                }
                if (file2.delete()) {
                    return;
                }
                throw new IOException("Could not delete the file: " + file2);
            }
        }
    }
}
