package x2;

import android.content.Context;
import android.graphics.Point;
import androidx.media3.common.ParserException;
import androidx.media3.decoder.DecoderException;
import androidx.media3.exoplayer.image.ImageDecoderException;
import java.io.IOException;
import java.nio.ByteBuffer;
import k2.t;
import n2.d0;
import na.ce;
import q2.f;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends f {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Context f44841n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f44842o;

    public b(Context context) {
        super(new q2.d[1], new a[1]);
        this.f44841n = context;
        this.f44842o = -1;
    }

    @Override // q2.f
    public final q2.d f() {
        return new q2.d(1);
    }

    @Override // q2.f
    public final q2.e g() {
        return new a(this);
    }

    @Override // q2.f
    public final DecoderException h(Throwable th2) {
        return new ImageDecoderException("Unexpected decode error", th2);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e A[PHI: r3
      0x005e: PHI (r3v1 int) = (r3v0 int), (r3v3 int) binds: [B:13:0x0045, B:18:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // q2.f
    public final DecoderException i(q2.d dVar, q2.e eVar, boolean z5) {
        a aVar = (a) eVar;
        ByteBuffer byteBuffer = dVar.f36107f;
        byteBuffer.getClass();
        tc.b.q(byteBuffer.hasArray());
        tc.b.e(byteBuffer.arrayOffset() == 0);
        try {
            int iMax = this.f44842o;
            if (iMax == -1) {
                Context context = this.f44841n;
                if (context != null) {
                    Point pointS = d0.s(context);
                    int i11 = pointS.x;
                    int i12 = pointS.y;
                    t tVar = dVar.f36105d;
                    if (tVar != null) {
                        int i13 = tVar.N;
                        if (i13 != -1) {
                            i11 *= i13;
                        }
                        int i14 = tVar.O;
                        if (i14 != -1) {
                            i12 *= i14;
                        }
                    }
                    iMax = (Math.max(i11, i12) * 2) - 1;
                } else {
                    iMax = 4096;
                }
            }
            aVar.f44839f = ce.a(byteBuffer.array(), byteBuffer.remaining(), iMax);
            aVar.f36112d = dVar.f36109h;
            return null;
        } catch (ParserException e10) {
            return new ImageDecoderException("Could not decode image data with BitmapFactory.", e10);
        } catch (IOException e11) {
            return new ImageDecoderException(e11);
        }
    }
}
