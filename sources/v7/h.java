package v7;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f42327b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(m7.e.f28560a);

    @Override // m7.e
    public final void a(MessageDigest messageDigest) {
        messageDigest.update(f42327b);
    }

    @Override // v7.d
    public final Bitmap c(p7.a aVar, Bitmap bitmap, int i11, int i12) {
        Paint paint = b0.f42310a;
        if (bitmap.getWidth() > i11 || bitmap.getHeight() > i12) {
            Log.isLoggable("TransformationUtils", 2);
            return b0.b(aVar, bitmap, i11, i12);
        }
        Log.isLoggable("TransformationUtils", 2);
        return bitmap;
    }

    @Override // m7.e
    public final boolean equals(Object obj) {
        return obj instanceof h;
    }

    @Override // m7.e
    public final int hashCode() {
        return -670243078;
    }
}
