package s1;

import java.io.Writer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n1 extends Writer {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringBuilder f38729b = new StringBuilder(128);

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        s();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        s();
    }

    public final void s() {
        StringBuilder sb2 = this.f38729b;
        if (sb2.length() > 0) {
            sb2.toString();
            sb2.delete(0, sb2.length());
        }
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            char c8 = cArr[i11 + i13];
            if (c8 == '\n') {
                s();
            } else {
                this.f38729b.append(c8);
            }
        }
    }
}
