package v7;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f42326b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(m7.e.f28560a);

    @Override // m7.e
    public final void a(MessageDigest messageDigest) {
        messageDigest.update(f42326b);
    }

    @Override // v7.d
    public final Bitmap c(p7.a aVar, Bitmap bitmap, int i11, int i12) {
        float width;
        float height;
        Paint paint = b0.f42310a;
        if (bitmap.getWidth() == i11 && bitmap.getHeight() == i12) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width2 = 0.0f;
        if (bitmap.getWidth() * i12 > bitmap.getHeight() * i11) {
            width = i12 / bitmap.getHeight();
            width2 = (i11 - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i11 / bitmap.getWidth();
            height = (i12 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmapP = aVar.p(i11, i12, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        bitmapP.setHasAlpha(bitmap.hasAlpha());
        b0.a(bitmap, bitmapP, matrix);
        return bitmapP;
    }

    @Override // m7.e
    public final boolean equals(Object obj) {
        return obj instanceof g;
    }

    @Override // m7.e
    public final int hashCode() {
        return -599754482;
    }
}
