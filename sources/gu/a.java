package gu;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.LruCache;
import bt.f0;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends k2.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ThreadLocal f20756g = ThreadLocal.withInitial(new f0(8));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f20757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f20758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f20759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f20760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f20761f;

    public a(float f10, float f11, float f12, float f13, float f14) {
        this.f20757b = f10;
        this.f20758c = f11;
        this.f20759d = f12;
        this.f20760e = f13;
        this.f20761f = f14;
    }

    public static void m0(Canvas canvas, List list, int i11, Matrix matrix, Bitmap bitmap, Paint paint, Matrix matrix2, ColorMatrix colorMatrix) {
        float[] array = colorMatrix.getArray();
        array[0] = 0.0f;
        array[1] = 0.0f;
        array[2] = 0.0f;
        array[3] = 0.0f;
        array[5] = 0.0f;
        array[6] = 0.0f;
        array[7] = 0.0f;
        char c8 = '\b';
        array[8] = 0.0f;
        array[10] = 0.0f;
        array[11] = 0.0f;
        array[12] = 0.0f;
        array[13] = 0.0f;
        array[18] = 0.0f;
        array[19] = 0.0f;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float fRed = Color.red(i11) / 255.0f;
        float fGreen = Color.green(i11) / 255.0f;
        float fBlue = Color.blue(i11) / 255.0f;
        array[4] = fRed * 255.0f;
        array[9] = fGreen * 255.0f;
        array[14] = fBlue * 255.0f;
        LruCache lruCache = (LruCache) f20756g.get();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            float f10 = aVar.f20761f;
            matrix2.reset();
            matrix2.postTranslate((-width) / 2.0f, (-height) / 2.0f);
            matrix2.postRotate(aVar.f20760e);
            float f11 = aVar.f20759d;
            matrix2.postScale(f11 / width, f11 / height);
            matrix2.postTranslate(aVar.f20757b, aVar.f20758c);
            if (matrix != null) {
                matrix2.postConcat(matrix);
            }
            paint.setAlpha(255);
            int i12 = width;
            long j11 = ((long) ((int) (f10 * 255.0f))) | (((long) i11) << c8);
            ColorMatrixColorFilter colorMatrixColorFilter = (ColorMatrixColorFilter) lruCache.get(Long.valueOf(j11));
            if (colorMatrixColorFilter == null) {
                float f12 = f10 * 0.33f;
                array[15] = f12;
                array[16] = f12;
                array[17] = f12;
                colorMatrixColorFilter = new ColorMatrixColorFilter(colorMatrix);
                lruCache.put(Long.valueOf(j11), colorMatrixColorFilter);
            }
            paint.setColorFilter(colorMatrixColorFilter);
            canvas.drawBitmap(bitmap, matrix2, paint);
            width = i12;
            c8 = '\b';
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f20757b == aVar.f20757b && this.f20758c == aVar.f20758c && this.f20759d == aVar.f20759d && this.f20760e == aVar.f20760e && this.f20761f == aVar.f20761f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f20761f) + a2.b.a(a2.b.a(a2.b.a(Float.hashCode(this.f20757b) * 31, this.f20758c, 31), this.f20759d, 31), this.f20760e, 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f20757b), Float.valueOf(this.f20758c), Float.valueOf(this.f20759d), Float.valueOf(this.f20760e), Float.valueOf(this.f20761f)};
        String[] strArrSplit = "b;c;d;e;f".length() == 0 ? new String[0] : "b;c;d;e;f".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(a.class, sb2, "[");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append("=");
            sb2.append(objArr[i11]);
            if (i11 != strArrSplit.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
