package v7;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class z extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f42394c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(m7.e.f28560a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f42395b = 50;

    @Override // m7.e
    public final void a(MessageDigest messageDigest) {
        messageDigest.update(f42394c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f42395b).array());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // v7.d
    public final Bitmap c(p7.a aVar, Bitmap bitmap, int i11, int i12) {
        Paint paint = b0.f42310a;
        int i13 = this.f42395b;
        i8.f.a("roundingRadius must be greater than 0.", i13 > 0);
        Bitmap.Config config = Bitmap.Config.RGBA_F16;
        if (!config.equals(bitmap.getConfig())) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapC = b0.c(bitmap, aVar);
        Bitmap bitmapP = aVar.p(bitmapC.getWidth(), bitmapC.getHeight(), config);
        bitmapP.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmapC, tileMode, tileMode);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, bitmapP.getWidth(), bitmapP.getHeight());
        Lock lock = b0.f42313d;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapP);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            float f10 = i13;
            canvas.drawRoundRect(rectF, f10, f10, paint2);
            canvas.setBitmap(null);
            lock.unlock();
            if (!bitmapC.equals(bitmap)) {
                aVar.j(bitmapC);
            }
            return bitmapP;
        } catch (Throwable th2) {
            lock.unlock();
            throw th2;
        }
    }

    @Override // m7.e
    public final boolean equals(Object obj) {
        return (obj instanceof z) && this.f42395b == ((z) obj).f42395b;
    }

    @Override // m7.e
    public final int hashCode() {
        return i8.l.g(-569625254, i8.l.g(this.f42395b, 17));
    }
}
