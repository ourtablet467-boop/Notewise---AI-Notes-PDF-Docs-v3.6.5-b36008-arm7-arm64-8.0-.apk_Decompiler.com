package la;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class g0 {
    public static final /* synthetic */ Drawable a(Drawable drawable, Context context, Integer num, Integer num2) {
        Drawable bitmapDrawable = drawable;
        Intrinsics.checkNotNullParameter(bitmapDrawable, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (num != null && num2 != null) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(num.intValue(), num2.intValue(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            bitmapDrawable.setBounds(0, 0, num.intValue(), num2.intValue());
            bitmapDrawable.draw(canvas);
            bitmapDrawable = new BitmapDrawable(context.getResources(), bitmapCreateBitmap);
        }
        return bitmapDrawable;
    }

    public static final void b(Drawable drawable, Integer num) {
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        if (num != null) {
            drawable.setTintList(ColorStateList.valueOf(num.intValue()));
        }
    }
}
