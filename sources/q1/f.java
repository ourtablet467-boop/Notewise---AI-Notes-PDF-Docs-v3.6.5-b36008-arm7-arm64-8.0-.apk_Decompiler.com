package q1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends b {
    public f(byte[] bArr) {
        super(bArr);
        this.f36056b.mark(Integer.MAX_VALUE);
    }

    public final void j(long j11) throws IOException {
        int i11 = this.f36058d;
        if (i11 > j11) {
            this.f36058d = 0;
            this.f36056b.reset();
        } else {
            j11 -= (long) i11;
        }
        i((int) j11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public f(InputStream inputStream) {
        super(inputStream);
        if (!inputStream.markSupported()) {
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
        this.f36056b.mark(Integer.MAX_VALUE);
    }
}
