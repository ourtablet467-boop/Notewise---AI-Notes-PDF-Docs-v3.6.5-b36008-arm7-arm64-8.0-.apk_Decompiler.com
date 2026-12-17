package my;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.yygg.note.app.R;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f29484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable f29485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f29486c = new Rect();

    public a(Context context, int i11) {
        Drawable drawable = context.getDrawable(R.drawable.ic_folder_foreground);
        drawable.getClass();
        Drawable drawableMutate = drawable.mutate();
        this.f29484a = drawableMutate;
        Drawable drawable2 = context.getDrawable(R.drawable.ic_folder_background);
        drawable2.getClass();
        Drawable drawableMutate2 = drawable2.mutate();
        this.f29485b = drawableMutate2;
        drawableMutate.setTint(i11);
        float[] fArr = new float[3];
        Color.colorToHSV(i11, fArr);
        fArr[2] = Math.min(1.0f, 0.8f * fArr[2]);
        drawableMutate2.setTint(Color.HSVToColor(Color.alpha(i11), fArr));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f29485b;
        Rect rect = this.f29486c;
        drawable.setBounds(rect);
        Drawable drawable2 = this.f29484a;
        drawable2.setBounds(rect);
        drawable.draw(canvas);
        drawable2.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        Drawable drawable = this.f29485b;
        float fHeight = (rect.height() - (rect.width() * ((drawable.getIntrinsicHeight() * 1.0f) / drawable.getIntrinsicWidth()))) / 2.0f;
        this.f29486c.set(new Rect(rect.left, (int) (rect.top + fHeight), rect.right, (int) (rect.bottom - fHeight)));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
