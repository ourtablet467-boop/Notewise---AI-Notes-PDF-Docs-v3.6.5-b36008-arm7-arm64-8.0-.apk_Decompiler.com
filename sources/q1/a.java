package q1;

import android.media.MediaDataSource;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends MediaDataSource {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f36052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f36053c;

    public a(f fVar) {
        this.f36053c = fVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j11, byte[] bArr, int i11, int i12) {
        if (i12 == 0) {
            return 0;
        }
        if (j11 < 0) {
            return -1;
        }
        try {
            long j12 = this.f36052b;
            f fVar = this.f36053c;
            if (j12 != j11) {
                if (j12 >= 0 && j11 >= j12 + ((long) fVar.f36056b.available())) {
                    return -1;
                }
                fVar.j(j11);
                this.f36052b = j11;
            }
            if (i12 > fVar.f36056b.available()) {
                i12 = fVar.f36056b.available();
            }
            int i13 = fVar.read(bArr, i11, i12);
            if (i13 >= 0) {
                this.f36052b += (long) i13;
                return i13;
            }
        } catch (IOException unused) {
        }
        this.f36052b = -1L;
        return -1;
    }
}
