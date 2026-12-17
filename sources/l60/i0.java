package l60;

import java.io.Closeable;
import java.io.Flushable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public interface i0 extends Closeable, Flushable {
    void B0(h hVar, long j11);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    void flush();

    m0 timeout();
}
