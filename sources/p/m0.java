package p;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m0 extends Spinner {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f33861j = {R.attr.spinnerMode};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g5.b f33862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f33863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f33864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public SpinnerAdapter f33865e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f33866f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l0 f33867g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f33868h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Rect f33869i;

    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0091  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:39:0x0118  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public m0(Context context, AttributeSet attributeSet) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        CharSequence[] textArray;
        SpinnerAdapter spinnerAdapter;
        super(context, attributeSet, com.yygg.note.app.R.attr.spinnerStyle);
        this.f33869i = new Rect();
        o2.a(getContext(), this);
        int[] iArr = i.a.f22661v;
        ko.t tVarP = ko.t.p(context, attributeSet, iArr, com.yygg.note.app.R.attr.spinnerStyle);
        TypedArray typedArray = (TypedArray) tVarP.f26628d;
        this.f33862b = new g5.b(this);
        int resourceId = typedArray.getResourceId(4, 0);
        if (resourceId != 0) {
            this.f33863c = new n.c(context, resourceId);
        } else {
            this.f33863c = context;
        }
        int i11 = -1;
        TypedArray typedArray2 = null;
        try {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f33861j, com.yygg.note.app.R.attr.spinnerStyle, 0);
            try {
                if (typedArrayObtainStyledAttributes.hasValue(0)) {
                    i11 = typedArrayObtainStyledAttributes.getInt(0, 0);
                }
            } catch (Exception unused) {
                if (typedArrayObtainStyledAttributes != null) {
                }
                if (i11 != 0) {
                    g0 g0Var = new g0(this);
                    this.f33867g = g0Var;
                    g0Var.f33790d = typedArray.getString(2);
                } else if (i11 != 1) {
                    j0 j0Var = new j0(this, this.f33863c, attributeSet);
                    ko.t tVarP2 = ko.t.p(this.f33863c, attributeSet, iArr, com.yygg.note.app.R.attr.spinnerStyle);
                    this.f33868h = ((TypedArray) tVarP2.f26628d).getLayoutDimension(3, -2);
                    j0Var.k(tVarP2.g(1));
                    j0Var.D = typedArray.getString(2);
                    tVarP2.r();
                    this.f33867g = j0Var;
                    this.f33864d = new e0(this, this, j0Var);
                }
                textArray = typedArray.getTextArray(0);
                if (textArray != null) {
                    ArrayAdapter arrayAdapter = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
                    arrayAdapter.setDropDownViewResource(com.yygg.note.app.R.layout.support_simple_spinner_dropdown_item);
                    setAdapter((SpinnerAdapter) arrayAdapter);
                }
                tVarP.r();
                this.f33866f = true;
                spinnerAdapter = this.f33865e;
                if (spinnerAdapter != null) {
                    setAdapter(spinnerAdapter);
                    this.f33865e = null;
                }
                this.f33862b.y(attributeSet, com.yygg.note.app.R.attr.spinnerStyle);
            } catch (Throwable th2) {
                th = th2;
                typedArray2 = typedArrayObtainStyledAttributes;
                if (typedArray2 != null) {
                    typedArray2.recycle();
                }
                throw th;
            }
        } catch (Exception unused2) {
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th3) {
            th = th3;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (i11 != 0) {
            g0 g0Var2 = new g0(this);
            this.f33867g = g0Var2;
            g0Var2.f33790d = typedArray.getString(2);
        } else if (i11 != 1) {
            j0 j0Var2 = new j0(this, this.f33863c, attributeSet);
            ko.t tVarP3 = ko.t.p(this.f33863c, attributeSet, iArr, com.yygg.note.app.R.attr.spinnerStyle);
            this.f33868h = ((TypedArray) tVarP3.f26628d).getLayoutDimension(3, -2);
            j0Var2.k(tVarP3.g(1));
            j0Var2.D = typedArray.getString(2);
            tVarP3.r();
            this.f33867g = j0Var2;
            this.f33864d = new e0(this, this, j0Var2);
        }
        textArray = typedArray.getTextArray(0);
        if (textArray != null) {
            ArrayAdapter arrayAdapter2 = new ArrayAdapter(context, R.layout.simple_spinner_item, textArray);
            arrayAdapter2.setDropDownViewResource(com.yygg.note.app.R.layout.support_simple_spinner_dropdown_item);
            setAdapter((SpinnerAdapter) arrayAdapter2);
        }
        tVarP.r();
        this.f33866f = true;
        spinnerAdapter = this.f33865e;
        if (spinnerAdapter != null) {
            setAdapter(spinnerAdapter);
            this.f33865e = null;
        }
        this.f33862b.y(attributeSet, com.yygg.note.app.R.attr.spinnerStyle);
    }

    public final int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i11 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i11) {
                view = null;
                i11 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        Rect rect = this.f33869i;
        drawable.getPadding(rect);
        return rect.left + rect.right + iMax2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        g5.b bVar = this.f33862b;
        if (bVar != null) {
            bVar.m();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        l0 l0Var = this.f33867g;
        return l0Var != null ? l0Var.b() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        l0 l0Var = this.f33867g;
        return l0Var != null ? l0Var.o() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.f33867g != null ? this.f33868h : super.getDropDownWidth();
    }

    public final l0 getInternalPopup() {
        return this.f33867g;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        l0 l0Var = this.f33867g;
        return l0Var != null ? l0Var.h() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.f33863c;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        l0 l0Var = this.f33867g;
        return l0Var != null ? l0Var.e() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        g5.b bVar = this.f33862b;
        if (bVar != null) {
            return bVar.v();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        g5.b bVar = this.f33862b;
        if (bVar != null) {
            return bVar.w();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        l0 l0Var = this.f33867g;
        if (l0Var != null && l0Var.a()) {
            l0Var.dismiss();
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (this.f33867g != null && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i11)), getMeasuredHeight());
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        k0 k0Var = (k0) parcelable;
        super.onRestoreInstanceState(k0Var.getSuperState());
        if (k0Var.f33849b && (viewTreeObserver = getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new bz.d(this, 8));
        }
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public final Parcelable onSaveInstanceState() {
        k0 k0Var = new k0(super.onSaveInstanceState());
        l0 l0Var = this.f33867g;
        k0Var.f33849b = l0Var != null && l0Var.a();
        return k0Var;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        e0 e0Var = this.f33864d;
        if (e0Var == null || !e0Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public final boolean performClick() {
        l0 l0Var = this.f33867g;
        if (l0Var == null) {
            return super.performClick();
        }
        if (!l0Var.a()) {
            l0Var.n(getTextDirection(), getTextAlignment());
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        g5.b bVar = this.f33862b;
        if (bVar != null) {
            bVar.A();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i11) {
        super.setBackgroundResource(i11);
        g5.b bVar = this.f33862b;
        if (bVar != null) {
            bVar.B(i11);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i11) {
        l0 l0Var = this.f33867g;
        if (l0Var == null) {
            super.setDropDownHorizontalOffset(i11);
        } else {
            l0Var.m(i11);
            l0Var.c(i11);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i11) {
        l0 l0Var = this.f33867g;
        if (l0Var != null) {
            l0Var.l(i11);
        } else {
            super.setDropDownVerticalOffset(i11);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i11) {
        if (this.f33867g != null) {
            this.f33868h = i11;
        } else {
            super.setDropDownWidth(i11);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        l0 l0Var = this.f33867g;
        if (l0Var != null) {
            l0Var.k(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i11) {
        setPopupBackgroundDrawable(na.n0.a(getPopupContext(), i11));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        l0 l0Var = this.f33867g;
        if (l0Var != null) {
            l0Var.j(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        g5.b bVar = this.f33862b;
        if (bVar != null) {
            bVar.J(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        g5.b bVar = this.f33862b;
        if (bVar != null) {
            bVar.K(mode);
        }
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f33866f) {
            this.f33865e = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        l0 l0Var = this.f33867g;
        if (l0Var != null) {
            Context context = this.f33863c;
            if (context == null) {
                context = getContext();
            }
            Resources.Theme theme = context.getTheme();
            h0 h0Var = new h0();
            h0Var.f33808a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                h0Var.f33809b = (ListAdapter) spinnerAdapter;
            }
            if (theme != null && (spinnerAdapter instanceof ThemedSpinnerAdapter)) {
                f0.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
            }
            l0Var.p(h0Var);
        }
    }
}
