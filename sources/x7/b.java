package x7;

import android.graphics.ImageDecoder;
import android.os.Build;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import m7.i;
import m7.k;
import na.kb;
import o7.y;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f45099b;

    public /* synthetic */ b(c cVar, int i11) {
        this.f45098a = i11;
        this.f45099b = cVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // m7.k
    public final y a(Object obj, int i11, int i12, i iVar) {
        switch (this.f45098a) {
            case 0:
                return c.a(ImageDecoder.createSource((ByteBuffer) obj), i11, i12, iVar);
            default:
                return c.a(ImageDecoder.createSource(i8.b.b((InputStream) obj)), i11, i12, iVar);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // m7.k
    public final boolean b(Object obj, i iVar) throws IOException {
        switch (this.f45098a) {
            case 0:
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeC = kb.c(this.f45099b.f45100a, (ByteBuffer) obj);
                return imageHeaderParser$ImageTypeC == ImageHeaderParser$ImageType.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && imageHeaderParser$ImageTypeC == ImageHeaderParser$ImageType.ANIMATED_AVIF);
            default:
                c cVar = this.f45099b;
                ImageHeaderParser$ImageType imageHeaderParser$ImageTypeB = kb.b(cVar.f45100a, (InputStream) obj, cVar.f45101b);
                return imageHeaderParser$ImageTypeB == ImageHeaderParser$ImageType.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && imageHeaderParser$ImageTypeB == ImageHeaderParser$ImageType.ANIMATED_AVIF);
        }
    }
}
