package l60;

import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public interface i extends i0, WritableByteChannel {
    h K();

    OutputStream L0();

    h O();

    i T(long j11);

    i X(int i11);

    i Z(k kVar);

    @Override // l60.i0, java.io.Flushable
    void flush();

    i j0(String str);

    i o0(long j11);

    i write(byte[] bArr);

    i write(byte[] bArr, int i11, int i12);

    i writeByte(int i11);

    i writeInt(int i11);

    i writeShort(int i11);
}
