package u00;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import android.widget.TextView;
import n2.q;
import s00.j;
import s00.k;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class e extends ReplacementSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q00.e f40634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f40635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f40636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f40637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f40638f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f40639g = 0;

    public e(q00.e eVar, b bVar, int i11, boolean z5) {
        this.f40634b = eVar;
        this.f40635c = bVar;
        this.f40636d = i11;
        this.f40637e = z5;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004f  */
    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i11, int i12, float f10, int i13, int i14, int i15, Paint paint) {
        int width;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            j[] jVarArr = (j[]) spanned.getSpans(0, spanned.length(), j.class);
            TextView textView = null;
            if (jVarArr != null && jVarArr.length > 0) {
                j jVar = jVarArr[0];
                throw null;
            }
            k[] kVarArr = (k[]) spanned.getSpans(0, spanned.length(), k.class);
            if (kVarArr != null && kVarArr.length > 0) {
                textView = (TextView) kVarArr[0].f38543a.get();
            }
            if (textView != null) {
                width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight();
            } else {
                width = canvas.getWidth();
            }
        } else {
            width = canvas.getWidth();
        }
        float textSize = paint.getTextSize();
        b bVar = this.f40635c;
        bVar.f40627g = width;
        bVar.f40628h = textSize;
        if (bVar.f40629i) {
            bVar.b();
        }
        if (!bVar.a()) {
            float fC = (int) (q.c(i15, i13, 2, i13) - (((paint.ascent() + paint.descent()) / 2.0f) + 0.5f));
            if (this.f40637e) {
                this.f40634b.getClass();
                paint.setUnderlineText(true);
                if (paint instanceof TextPaint) {
                    paint.setColor(((TextPaint) paint).linkColor);
                }
            }
            canvas.drawText(charSequence, i11, i12, f10, fC, paint);
            return;
        }
        this.f40638f = (i15 - i13) - bVar.getBounds().height();
        int iSave = canvas.save();
        try {
            int i16 = this.f40636d;
            if (2 == i16) {
                this.f40639g = (this.f40638f / 2) + i13;
            } else if (1 == i16) {
                this.f40639g = ((this.f40638f / 2) + i13) - paint.getFontMetricsInt().descent;
            } else {
                this.f40639g = i13;
            }
            canvas.translate(f10, this.f40639g);
            bVar.draw(canvas);
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i11, int i12, Paint.FontMetricsInt fontMetricsInt) {
        b bVar = this.f40635c;
        if (!bVar.a()) {
            if (this.f40637e) {
                this.f40634b.getClass();
                paint.setUnderlineText(true);
                if (paint instanceof TextPaint) {
                    paint.setColor(((TextPaint) paint).linkColor);
                }
            }
            return (int) (paint.measureText(charSequence, i11, i12) + 0.5f);
        }
        Rect bounds = bVar.getBounds();
        if (fontMetricsInt != null) {
            int i13 = -bounds.bottom;
            fontMetricsInt.ascent = i13;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = i13;
            fontMetricsInt.bottom = 0;
        }
        return bounds.right;
    }
}
