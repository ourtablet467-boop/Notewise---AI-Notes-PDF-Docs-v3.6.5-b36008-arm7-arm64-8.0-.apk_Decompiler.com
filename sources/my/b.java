package my;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.yygg.note.app.R;
import na.wd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f29487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f29488b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Drawable f29489c;

    public b(Context context) {
        this.f29487a = context;
        Paint paint = new Paint();
        this.f29488b = paint;
        paint.setColor(context.getColor(R.color.systemGray6));
        paint.setStyle(Paint.Style.FILL);
        Drawable drawable = context.getDrawable(R.drawable.ic_lock);
        drawable.getClass();
        Drawable drawableMutate = drawable.mutate();
        this.f29489c = drawableMutate;
        drawableMutate.setTint(context.getColor(R.color.systemGray));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int iWidth = getBounds().width();
        int iHeight = getBounds().height();
        canvas.drawRect(0.0f, 0.0f, iWidth, iHeight, this.f29488b);
        int iMin = (int) Math.min((int) wd.e(this.f29487a, 30), Math.min(iWidth, iHeight) * 0.4f);
        int i11 = (iWidth - iMin) / 2;
        int i12 = (iHeight - iMin) / 2;
        Drawable drawable = this.f29489c;
        drawable.setBounds(i11, i12, i11 + iMin, iMin + i12);
        drawable.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
