package na;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class dh {
    public k2.h0 a(s3.a aVar) {
        ByteBuffer byteBuffer = aVar.f36107f;
        byteBuffer.getClass();
        tc.b.e(byteBuffer.position() == 0 && byteBuffer.hasArray() && byteBuffer.arrayOffset() == 0);
        return b(aVar, byteBuffer);
    }

    public abstract k2.h0 b(s3.a aVar, ByteBuffer byteBuffer);
}
