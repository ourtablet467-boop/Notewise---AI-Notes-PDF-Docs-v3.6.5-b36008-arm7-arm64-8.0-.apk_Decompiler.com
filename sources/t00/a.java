package t00;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class a extends u00.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l f39481h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f39482i;

    public a(q00.e eVar, l lVar) {
        super(eVar, lVar, 2, false);
        this.f39481h = lVar;
        this.f39482i = false;
    }

    @Override // u00.e, android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i11, int i12, float f10, int i13, int i14, int i15, Paint paint) {
        if (!this.f39482i) {
            l lVar = this.f39481h;
            if (lVar.a()) {
                Drawable drawable = lVar.f40625e;
                if (drawable instanceof v70.b) {
                    ((v70.b) drawable).f42400a.f47511d = new w70.b(paint.getColor());
                    this.f39482i = true;
                }
            }
        }
        super.draw(canvas, charSequence, i11, i12, f10, i13, i14, i15, paint);
    }
}
