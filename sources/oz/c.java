package oz;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f33655a = {90, 80, 70, 60, 50, 40, 30};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ColorMatrixColorFilter f33656b = new ColorMatrixColorFilter(new ColorMatrix(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));

    /* JADX WARN: Code duplicated, block: B:38:0x0080  */
    public static byte[] a(Bitmap bitmap, int i11) {
        if (bitmap.getWidth() <= 0 || bitmap.getHeight() <= 0) {
            return null;
        }
        byte[] bArr = null;
        do {
            for (int i12 = 0; i12 < 7; i12++) {
                int i13 = f33655a[i12];
                Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] byteArray = !bitmap.compress(compressFormat, i13, byteArrayOutputStream) ? null : byteArrayOutputStream.toByteArray();
                if (byteArray != null && byteArray.length != 0) {
                    if (bArr == null || byteArray.length < bArr.length) {
                        bArr = byteArray;
                    }
                    if (byteArray.length <= i11) {
                        return byteArray;
                    }
                }
            }
            if (bitmap.getWidth() <= 64 || bitmap.getHeight() <= 64) {
                bitmap = null;
            } else {
                int iMax = Math.max(64, Math.round(bitmap.getWidth() * 0.85f));
                int iMax2 = Math.max(64, Math.round(bitmap.getHeight() * 0.85f));
                if (iMax >= bitmap.getWidth() || iMax2 >= bitmap.getHeight()) {
                    bitmap = null;
                } else {
                    bitmap = Bitmap.createScaledBitmap(bitmap, iMax, iMax2, true);
                }
            }
        } while (bitmap != null);
        return bArr;
    }

    public static Matrix b(float f10, float f11, int i11) {
        Matrix matrix = new Matrix();
        float f12 = f10 / 2.0f;
        float f13 = f11 / 2.0f;
        switch (i11) {
            case 2:
                matrix.postScale(-1.0f, 1.0f, f12, f13);
                break;
            case 3:
                matrix.postRotate(180.0f, f12, f13);
                break;
            case 4:
                matrix.postScale(1.0f, -1.0f, f12, f13);
                break;
            case 5:
                matrix.postRotate(270.0f, f12, f13);
                matrix.postScale(1.0f, -1.0f, f12, f13);
                break;
            case 6:
                matrix.postRotate(90.0f, f12, f13);
                break;
            case 7:
                matrix.postRotate(90.0f, f12, f13);
                matrix.postScale(1.0f, -1.0f, f12, f13);
                break;
            case 8:
                matrix.postRotate(270.0f, f12, f13);
                break;
        }
        return matrix;
    }

    public static Bitmap c(BitmapRegionDecoder bitmapRegionDecoder, Rect rect) {
        if (rect.isEmpty()) {
            return null;
        }
        int iWidth = rect.width();
        int iHeight = rect.height();
        int iMax = (iWidth <= 0 || iHeight <= 0) ? 1 : Math.max(1, (int) Math.ceil((((long) iWidth) * ((long) iHeight)) / 7500000));
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.ARGB_8888;
        options.inSampleSize = Math.max(1, iMax);
        return bitmapRegionDecoder.decodeRegion(rect, options);
    }

    public static Rect d(BitmapRegionDecoder bitmapRegionDecoder, RectF rectF, RectF rectF2) {
        return new Rect((int) Math.ceil(bitmapRegionDecoder.getWidth() * ((rectF2.left - rectF.left) / rectF.width())), (int) Math.ceil(bitmapRegionDecoder.getHeight() * ((rectF2.top - rectF.top) / rectF.height())), (int) Math.ceil(bitmapRegionDecoder.getWidth() * ((rectF2.right - rectF.left) / rectF.width())), (int) Math.ceil(bitmapRegionDecoder.getHeight() * ((rectF2.bottom - rectF.top) / rectF.height())));
    }

    public static byte[] e(Bitmap bitmap, int i11, long j11) {
        Bitmap bitmapF = f(bitmap, i11, i11);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        int i12 = 90;
        bitmapF.compress(compressFormat, 90, byteArrayOutputStream);
        if (byteArrayOutputStream.size() <= j11) {
            return byteArrayOutputStream.toByteArray();
        }
        byteArrayOutputStream.reset();
        bitmapF.compress(compressFormat, 90, byteArrayOutputStream);
        while (byteArrayOutputStream.size() > j11 && i12 > 10) {
            byteArrayOutputStream.reset();
            i12 -= 10;
            bitmapF.compress(Bitmap.CompressFormat.JPEG, i12, byteArrayOutputStream);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static Bitmap f(Bitmap bitmap, int i11, int i12) {
        if ((bitmap.getWidth() <= i11 && bitmap.getHeight() <= i12) || bitmap.getWidth() == 0 || bitmap.getHeight() == 0) {
            return bitmap;
        }
        float fMin = Math.min(i11 / bitmap.getWidth(), i12 / bitmap.getHeight());
        return Bitmap.createScaledBitmap(bitmap, Math.round(bitmap.getWidth() * fMin), Math.round(bitmap.getHeight() * fMin), true);
    }
}
