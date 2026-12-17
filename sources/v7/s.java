package v7;

import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s implements m7.d {
    @Override // m7.d
    public final ImageHeaderParser$ImageType a(ByteBuffer byteBuffer) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    @Override // m7.d
    public final int b(InputStream inputStream, p7.f fVar) {
        int iC = new q1.g(inputStream).c();
        if (iC == 0) {
            iC = -1;
        }
        return iC;
    }

    @Override // m7.d
    public final boolean c(InputStream inputStream, p7.f fVar) {
        return false;
    }

    @Override // m7.d
    public final ImageHeaderParser$ImageType d(InputStream inputStream) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    @Override // m7.d
    public final int e(ByteBuffer byteBuffer, p7.f fVar) {
        AtomicReference atomicReference = i8.b.f23163a;
        return b(new i8.a(byteBuffer), fVar);
    }

    @Override // m7.d
    public final boolean f(ByteBuffer byteBuffer, p7.f fVar) {
        return false;
    }
}
