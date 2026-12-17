package n1;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class x implements Spannable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f29624b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Spannable f29625c;

    public x(Spannable spannable) {
        this.f29625c = spannable;
    }

    public final void a() {
        Spannable spannable = this.f29625c;
        if (!this.f29624b) {
            if ((Build.VERSION.SDK_INT < 28 ? new vf.b(21) : new w(21)).h(spannable)) {
                this.f29625c = new SpannableString(spannable);
            }
        }
        this.f29624b = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i11) {
        return this.f29625c.charAt(i11);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f29625c.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f29625c.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f29625c.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f29625c.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f29625c.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i11, int i12, Class cls) {
        return this.f29625c.getSpans(i11, i12, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f29625c.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i11, int i12, Class cls) {
        return this.f29625c.nextSpanTransition(i11, i12, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        a();
        this.f29625c.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i11, int i12, int i13) {
        a();
        this.f29625c.setSpan(obj, i11, i12, i13);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i11, int i12) {
        return this.f29625c.subSequence(i11, i12);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f29625c.toString();
    }
}
