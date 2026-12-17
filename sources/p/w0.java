package p;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import na.ae;
import na.xa;
import oa.qc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class w0 extends TextView implements y0.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g5.b f33993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s0 f33994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z f33995d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v f33996e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f33997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ja.i f33998g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Future f33999h;

    public w0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    private v getEmojiTextViewHelper() {
        if (this.f33996e == null) {
            this.f33996e = new v(this);
        }
        return this.f33996e;
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        g5.b bVar = this.f33993b;
        if (bVar != null) {
            bVar.m();
        }
        s0 s0Var = this.f33994c;
        if (s0Var != null) {
            s0Var.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (d3.f33783c) {
            return super.getAutoSizeMaxTextSize();
        }
        s0 s0Var = this.f33994c;
        if (s0Var != null) {
            return Math.round(s0Var.f33969i.f33762e);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (d3.f33783c) {
            return super.getAutoSizeMinTextSize();
        }
        s0 s0Var = this.f33994c;
        if (s0Var != null) {
            return Math.round(s0Var.f33969i.f33761d);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (d3.f33783c) {
            return super.getAutoSizeStepGranularity();
        }
        s0 s0Var = this.f33994c;
        if (s0Var != null) {
            return Math.round(s0Var.f33969i.f33760c);
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (d3.f33783c) {
            return super.getAutoSizeTextAvailableSizes();
        }
        s0 s0Var = this.f33994c;
        return s0Var != null ? s0Var.f33969i.f33763f : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (!d3.f33783c) {
            s0 s0Var = this.f33994c;
            if (s0Var != null) {
                return s0Var.f33969i.f33758a;
            }
        } else if (super.getAutoSizeTextType() == 1) {
            return 1;
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return qc.e(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return getPaddingTop() - getPaint().getFontMetricsInt().top;
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return getPaddingBottom() + getPaint().getFontMetricsInt().bottom;
    }

    public t0 getSuperCaller() {
        if (this.f33998g == null) {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 34) {
                this.f33998g = new v0(this);
            } else if (i11 >= 28) {
                this.f33998g = new u0(this);
            } else {
                this.f33998g = new ja.i(this, 17);
            }
        }
        return this.f33998g;
    }

    public ColorStateList getSupportBackgroundTintList() {
        g5.b bVar = this.f33993b;
        if (bVar != null) {
            return bVar.v();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        g5.b bVar = this.f33993b;
        if (bVar != null) {
            return bVar.w();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f33994c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f33994c.e();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.widget.TextView
    public CharSequence getText() {
        Future future = this.f33999h;
        if (future != null) {
            try {
                this.f33999h = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                qc.a(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        z zVar;
        if (Build.VERSION.SDK_INT >= 28 || (zVar = this.f33995d) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) zVar.f34029c;
        return textClassifier == null ? n0.a((TextView) zVar.f34028b) : textClassifier;
    }

    public t0.c getTextMetricsParamsCompat() {
        return qc.a(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f33994c.getClass();
        s0.h(editorInfo, inputConnectionOnCreateInputConnection, this);
        ae.a(editorInfo, inputConnectionOnCreateInputConnection, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 30 && i11 < 33 && onCheckIsTextEditor()) {
            ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z5, int i11, int i12, int i13, int i14) {
        super.onLayout(z5, i11, i12, i13, i14);
        s0 s0Var = this.f33994c;
        if (s0Var != null && !d3.f33783c) {
            s0Var.f33969i.a();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i11, int i12) {
        Future future = this.f33999h;
        if (future != null) {
            try {
                this.f33999h = null;
                if (future.get() != null) {
                    throw new ClassCastException();
                }
                if (Build.VERSION.SDK_INT >= 29) {
                    throw null;
                }
                qc.a(this);
                throw null;
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
        super.onMeasure(i11, i12);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        super.onTextChanged(charSequence, i11, i12, i13);
        s0 s0Var = this.f33994c;
        if (s0Var != null) {
            b1 b1Var = s0Var.f33969i;
            if (!d3.f33783c && b1Var.e()) {
                b1Var.a();
            }
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z5) {
        super.setAllCaps(z5);
        getEmojiTextViewHelper().c(z5);
    }

    @Override // android.widget.TextView, y0.b
    public final void setAutoSizeTextTypeUniformWithConfiguration(int i11, int i12, int i13, int i14) {
        if (d3.f33783c) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i11, i12, i13, i14);
            return;
        }
        s0 s0Var = this.f33994c;
        if (s0Var != null) {
            s0Var.i(i11, i12, i13, i14);
        }
    }

    @Override // android.widget.TextView
    public final void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i11) {
        if (d3.f33783c) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i11);
            return;
        }
        s0 s0Var = this.f33994c;
        if (s0Var != null) {
            s0Var.j(iArr, i11);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i11) {
        if (d3.f33783c) {
            super.setAutoSizeTextTypeWithDefaults(i11);
            return;
        }
        s0 s0Var = this.f33994c;
        if (s0Var != null) {
            s0Var.k(i11);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        g5.b bVar = this.f33993b;
        if (bVar != null) {
            bVar.A();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i11) {
        super.setBackgroundResource(i11);
        g5.b bVar = this.f33993b;
        if (bVar != null) {
            bVar.B(i11);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        s0 s0Var = this.f33994c;
        if (s0Var != null) {
            s0Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        s0 s0Var = this.f33994c;
        if (s0Var != null) {
            s0Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        s0 s0Var = this.f33994c;
        if (s0Var != null) {
            s0Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        s0 s0Var = this.f33994c;
        if (s0Var != null) {
            s0Var.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(qc.f(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z5) {
        getEmojiTextViewHelper().d(z5);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i11) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().f(i11);
        } else {
            qc.b(this, i11);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i11) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().d(i11);
        } else {
            qc.c(this, i11);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i11) {
        qc.d(this, i11);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public void setPrecomputedText(t0.d dVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            throw null;
        }
        qc.a(this);
        throw null;
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        g5.b bVar = this.f33993b;
        if (bVar != null) {
            bVar.J(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        g5.b bVar = this.f33993b;
        if (bVar != null) {
            bVar.K(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        s0 s0Var = this.f33994c;
        s0Var.l(colorStateList);
        s0Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        s0 s0Var = this.f33994c;
        s0Var.m(mode);
        s0Var.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i11) {
        super.setTextAppearance(context, i11);
        s0 s0Var = this.f33994c;
        if (s0Var != null) {
            s0Var.g(context, i11);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        z zVar;
        if (Build.VERSION.SDK_INT >= 28 || (zVar = this.f33995d) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            zVar.f34029c = textClassifier;
        }
    }

    public void setTextFuture(Future<t0.d> future) {
        this.f33999h = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(t0.c cVar) {
        TextDirectionHeuristic textDirectionHeuristic;
        TextDirectionHeuristic textDirectionHeuristic2 = cVar.f39473b;
        TextDirectionHeuristic textDirectionHeuristic3 = TextDirectionHeuristics.FIRSTSTRONG_RTL;
        int i11 = 1;
        if (textDirectionHeuristic2 != textDirectionHeuristic3 && textDirectionHeuristic2 != (textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR)) {
            if (textDirectionHeuristic2 == TextDirectionHeuristics.ANYRTL_LTR) {
                i11 = 2;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LTR) {
                i11 = 3;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.RTL) {
                i11 = 4;
            } else if (textDirectionHeuristic2 == TextDirectionHeuristics.LOCALE) {
                i11 = 5;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic) {
                i11 = 6;
            } else if (textDirectionHeuristic2 == textDirectionHeuristic3) {
                i11 = 7;
            }
        }
        setTextDirection(i11);
        getPaint().set(cVar.f39472a);
        setBreakStrategy(cVar.f39474c);
        setHyphenationFrequency(cVar.f39475d);
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i11, float f10) {
        boolean z5 = d3.f33783c;
        if (z5) {
            super.setTextSize(i11, f10);
            return;
        }
        s0 s0Var = this.f33994c;
        if (s0Var != null) {
            b1 b1Var = s0Var.f33969i;
            if (!z5 && !b1Var.e()) {
                b1Var.f(i11, f10);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // android.widget.TextView
    public final void setTypeface(Typeface typeface, int i11) {
        Typeface typefaceCreate;
        if (this.f33997f) {
            return;
        }
        if (typeface == null || i11 <= 0) {
            typefaceCreate = null;
        } else {
            Context context = getContext();
            xa xaVar = m0.e.f28197a;
            if (context == null) {
                throw new IllegalArgumentException("Context cannot be null");
            }
            typefaceCreate = Typeface.create(typeface, i11);
        }
        this.f33997f = true;
        if (typefaceCreate != null) {
            typeface = typefaceCreate;
        }
        try {
            super.setTypeface(typeface, i11);
            this.f33997f = false;
        } catch (Throwable th2) {
            this.f33997f = false;
            throw th2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        p2.a(context);
        this.f33997f = false;
        this.f33998g = null;
        o2.a(getContext(), this);
        g5.b bVar = new g5.b(this);
        this.f33993b = bVar;
        bVar.y(attributeSet, i11);
        s0 s0Var = new s0(this);
        this.f33994c = s0Var;
        s0Var.f(attributeSet, i11);
        s0Var.b();
        z zVar = new z();
        zVar.f34028b = this;
        this.f33995d = zVar;
        getEmojiTextViewHelper().b(attributeSet, i11);
    }

    @Override // android.widget.TextView
    public final void setLineHeight(int i11, float f10) {
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 34) {
            getSuperCaller().g(i11, f10);
        } else if (i12 >= 34) {
            e.a.j(this, i11, f10);
        } else {
            qc.d(this, Math.round(TypedValue.applyDimension(i11, f10, getResources().getDisplayMetrics())));
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i11, int i12, int i13, int i14) {
        Context context = getContext();
        Drawable drawableA = null;
        Drawable drawableA2 = i11 != 0 ? na.n0.a(context, i11) : null;
        Drawable drawableA3 = i12 != 0 ? na.n0.a(context, i12) : null;
        Drawable drawableA4 = i13 != 0 ? na.n0.a(context, i13) : null;
        if (i14 != 0) {
            drawableA = na.n0.a(context, i14);
        }
        setCompoundDrawablesRelativeWithIntrinsicBounds(drawableA2, drawableA3, drawableA4, drawableA);
        s0 s0Var = this.f33994c;
        if (s0Var != null) {
            s0Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i11, int i12, int i13, int i14) {
        Context context = getContext();
        Drawable drawableA = null;
        Drawable drawableA2 = i11 != 0 ? na.n0.a(context, i11) : null;
        Drawable drawableA3 = i12 != 0 ? na.n0.a(context, i12) : null;
        Drawable drawableA4 = i13 != 0 ? na.n0.a(context, i13) : null;
        if (i14 != 0) {
            drawableA = na.n0.a(context, i14);
        }
        setCompoundDrawablesWithIntrinsicBounds(drawableA2, drawableA3, drawableA4, drawableA);
        s0 s0Var = this.f33994c;
        if (s0Var != null) {
            s0Var.b();
        }
    }
}
