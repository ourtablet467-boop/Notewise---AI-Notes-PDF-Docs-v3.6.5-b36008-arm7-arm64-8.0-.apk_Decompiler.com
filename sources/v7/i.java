package v7;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f42335b = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(m7.e.f28560a);

    @Override // m7.e
    public final void a(MessageDigest messageDigest) {
        messageDigest.update(f42335b);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // v7.d
    public final Bitmap c(p7.a aVar, Bitmap bitmap, int i11, int i12) {
        Paint paint = b0.f42310a;
        int iMin = Math.min(i11, i12);
        float f10 = iMin;
        float f11 = f10 / 2.0f;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float fMax = Math.max(f10 / width, f10 / height);
        float f12 = width * fMax;
        float f13 = fMax * height;
        float f14 = (f10 - f12) / 2.0f;
        float f15 = (f10 - f13) / 2.0f;
        RectF rectF = new RectF(f14, f15, f12 + f14, f13 + f15);
        Bitmap bitmapC = b0.c(bitmap, aVar);
        Bitmap.Config config = Bitmap.Config.RGBA_F16;
        if (!config.equals(bitmap.getConfig())) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapP = aVar.p(iMin, iMin, config);
        bitmapP.setHasAlpha(true);
        Lock lock = b0.f42313d;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapP);
            canvas.drawCircle(f11, f11, f11, b0.f42311b);
            canvas.drawBitmap(bitmapC, (Rect) null, rectF, b0.f42312c);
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
        return obj instanceof i;
    }

    @Override // m7.e
    public final int hashCode() {
        return 1101716364;
    }
}
