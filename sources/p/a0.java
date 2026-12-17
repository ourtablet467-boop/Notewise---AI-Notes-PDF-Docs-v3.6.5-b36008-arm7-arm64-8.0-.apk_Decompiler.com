package p;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.yygg.note.app.R;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class a0 extends RadioButton implements y0.k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f60.j f33748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g5.b f33749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s0 f33750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public v f33751e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        p2.a(context);
        o2.a(getContext(), this);
        f60.j jVar = new f60.j(this, 2);
        this.f33748b = jVar;
        jVar.c(attributeSet, R.attr.radioButtonStyle);
        g5.b bVar = new g5.b(this);
        this.f33749c = bVar;
        bVar.y(attributeSet, R.attr.radioButtonStyle);
        s0 s0Var = new s0(this);
        this.f33750d = s0Var;
        s0Var.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().b(attributeSet, R.attr.radioButtonStyle);
    }

    private v getEmojiTextViewHelper() {
        if (this.f33751e == null) {
            this.f33751e = new v(this);
        }
        return this.f33751e;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        g5.b bVar = this.f33749c;
        if (bVar != null) {
            bVar.m();
        }
        s0 s0Var = this.f33750d;
        if (s0Var != null) {
            s0Var.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        g5.b bVar = this.f33749c;
        if (bVar != null) {
            return bVar.v();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        g5.b bVar = this.f33749c;
        if (bVar != null) {
            return bVar.w();
        }
        return null;
    }

    @Override // y0.k
    public ColorStateList getSupportButtonTintList() {
        f60.j jVar = this.f33748b;
        if (jVar != null) {
            return (ColorStateList) jVar.f19028f;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        f60.j jVar = this.f33748b;
        if (jVar != null) {
            return (PorterDuff.Mode) jVar.f19029g;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f33750d.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f33750d.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z5) {
        super.setAllCaps(z5);
        getEmojiTextViewHelper().c(z5);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        g5.b bVar = this.f33749c;
        if (bVar != null) {
            bVar.A();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i11) {
        super.setBackgroundResource(i11);
        g5.b bVar = this.f33749c;
        if (bVar != null) {
            bVar.B(i11);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        f60.j jVar = this.f33748b;
        if (jVar != null) {
            if (jVar.f19026d) {
                jVar.f19026d = false;
            } else {
                jVar.f19026d = true;
                jVar.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        s0 s0Var = this.f33750d;
        if (s0Var != null) {
            s0Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        s0 s0Var = this.f33750d;
        if (s0Var != null) {
            s0Var.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z5) {
        getEmojiTextViewHelper().d(z5);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        g5.b bVar = this.f33749c;
        if (bVar != null) {
            bVar.J(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        g5.b bVar = this.f33749c;
        if (bVar != null) {
            bVar.K(mode);
        }
    }

    @Override // y0.k
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        f60.j jVar = this.f33748b;
        if (jVar != null) {
            jVar.f19028f = colorStateList;
            jVar.f19024b = true;
            jVar.a();
        }
    }

    @Override // y0.k
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        f60.j jVar = this.f33748b;
        if (jVar != null) {
            jVar.f19029g = mode;
            jVar.f19025c = true;
            jVar.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        s0 s0Var = this.f33750d;
        s0Var.l(colorStateList);
        s0Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        s0 s0Var = this.f33750d;
        s0Var.m(mode);
        s0Var.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i11) {
        setButtonDrawable(na.n0.a(getContext(), i11));
    }
}
