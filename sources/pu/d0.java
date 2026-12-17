package pu;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.TypefaceSpan;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 extends TypefaceSpan {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Typeface f35712b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f35713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f35715e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f35716f;

    public d0(Typeface typeface, int i11, int i12, boolean z5, boolean z11) {
        super("");
        this.f35712b = typeface;
        this.f35713c = i11;
        this.f35714d = i12;
        this.f35715e = z5;
        this.f35716f = z11;
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(this.f35713c * 4.165f);
        textPaint.setColor(this.f35714d);
        textPaint.setTypeface(this.f35712b);
        int flags = textPaint.getFlags();
        int i11 = this.f35715e ? 16 : 0;
        if (this.f35716f) {
            i11 |= 8;
        }
        textPaint.setFlags(flags | i11);
    }

    @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(this.f35713c * 4.165f);
        textPaint.setColor(this.f35714d);
        textPaint.setTypeface(this.f35712b);
        int flags = textPaint.getFlags();
        int i11 = this.f35715e ? 16 : 0;
        if (this.f35716f) {
            i11 |= 8;
        }
        textPaint.setFlags(flags | i11);
    }
}
