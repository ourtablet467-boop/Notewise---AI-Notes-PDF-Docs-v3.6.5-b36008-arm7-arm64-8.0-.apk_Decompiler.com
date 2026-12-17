package v7;

import android.content.Context;
import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class d implements m7.m {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // m7.m
    public final o7.y b(Context context, o7.y yVar, int i11, int i12) {
        if (!i8.l.i(i11, i12)) {
            throw new IllegalArgumentException("Cannot apply transformation on width: " + i11 + " or height: " + i12 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
        }
        p7.a aVar = com.bumptech.glide.c.a(context).f4484b;
        Bitmap bitmap = (Bitmap) yVar.get();
        if (i11 == Integer.MIN_VALUE) {
            i11 = bitmap.getWidth();
        }
        if (i12 == Integer.MIN_VALUE) {
            i12 = bitmap.getHeight();
        }
        Bitmap bitmapC = c(aVar, bitmap, i11, i12);
        return bitmap.equals(bitmapC) ? yVar : c.d(bitmapC, aVar);
    }

    public abstract Bitmap c(p7.a aVar, Bitmap bitmap, int i11, int i12);
}
