package m7;

import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public interface d {
    ImageHeaderParser$ImageType a(ByteBuffer byteBuffer);

    int b(InputStream inputStream, p7.f fVar);

    boolean c(InputStream inputStream, p7.f fVar);

    ImageHeaderParser$ImageType d(InputStream inputStream);

    int e(ByteBuffer byteBuffer, p7.f fVar);

    boolean f(ByteBuffer byteBuffer, p7.f fVar);
}
