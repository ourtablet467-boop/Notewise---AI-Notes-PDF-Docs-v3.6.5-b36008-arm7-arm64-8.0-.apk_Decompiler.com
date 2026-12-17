package l60;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public interface j extends k0, ReadableByteChannel {
    void I0(long j11);

    h K();

    long O0();

    InputStream Q0();

    long R0(h hVar);

    byte[] U();

    boolean Y();

    String b0(long j11);

    int i0(x xVar);

    k l(long j11);

    void m(h hVar, long j11);

    String m0(Charset charset);

    String q0();

    int r0();

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    boolean request(long j11);

    void skip(long j11);

    short y0();
}
