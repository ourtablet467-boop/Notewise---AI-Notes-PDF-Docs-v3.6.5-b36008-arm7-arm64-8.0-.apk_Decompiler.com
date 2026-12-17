package p;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import com.yygg.note.app.R;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j0 extends z1 implements l0 {
    public CharSequence D;
    public h0 E;
    public final Rect F;
    public int G;
    public final /* synthetic */ m0 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(m0 m0Var, Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.spinnerStyle, 0);
        this.H = m0Var;
        this.F = new Rect();
        this.f34043p = m0Var;
        this.f34053z = true;
        this.A.setFocusable(true);
        this.f34044q = new jc.r(this, 1);
    }

    @Override // p.l0
    public final CharSequence e() {
        return this.D;
    }

    @Override // p.l0
    public final void j(CharSequence charSequence) {
        this.D = charSequence;
    }

    @Override // p.l0
    public final void m(int i11) {
        this.G = i11;
    }

    @Override // p.l0
    public final void n(int i11, int i12) {
        y yVar = this.A;
        boolean zIsShowing = yVar.isShowing();
        s();
        yVar.setInputMethodMode(2);
        g();
        o1 o1Var = this.f34032d;
        o1Var.setChoiceMode(1);
        o1Var.setTextDirection(i11);
        o1Var.setTextAlignment(i12);
        m0 m0Var = this.H;
        int selectedItemPosition = m0Var.getSelectedItemPosition();
        o1 o1Var2 = this.f34032d;
        if (yVar.isShowing() && o1Var2 != null) {
            o1Var2.setListSelectionHidden(false);
            o1Var2.setSelection(selectedItemPosition);
            if (o1Var2.getChoiceMode() != 0) {
                o1Var2.setItemChecked(selectedItemPosition, true);
            }
        }
        if (zIsShowing) {
            return;
        }
        ViewTreeObserver viewTreeObserver = m0Var.getViewTreeObserver();
        if (viewTreeObserver != null) {
            bz.d dVar = new bz.d(this, 9);
            viewTreeObserver.addOnGlobalLayoutListener(dVar);
            yVar.setOnDismissListener(new i0(this, dVar));
        }
    }

    @Override // p.z1, p.l0
    public final void p(ListAdapter listAdapter) {
        super.p(listAdapter);
        this.E = (h0) listAdapter;
    }

    public final void s() {
        int i11;
        m0 m0Var = this.H;
        Rect rect = m0Var.f33869i;
        y yVar = this.A;
        Drawable background = yVar.getBackground();
        if (background != null) {
            background.getPadding(rect);
            boolean z5 = d3.f33781a;
            i11 = m0Var.getLayoutDirection() == 1 ? rect.right : -rect.left;
        } else {
            i11 = 0;
            rect.right = 0;
            rect.left = 0;
        }
        int paddingLeft = m0Var.getPaddingLeft();
        int paddingRight = m0Var.getPaddingRight();
        int width = m0Var.getWidth();
        int i12 = m0Var.f33868h;
        if (i12 == -2) {
            int iA = m0Var.a(this.E, yVar.getBackground());
            int i13 = (m0Var.getContext().getResources().getDisplayMetrics().widthPixels - rect.left) - rect.right;
            if (iA > i13) {
                iA = i13;
            }
            r(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i12 == -1) {
            r((width - paddingLeft) - paddingRight);
        } else {
            r(i12);
        }
        boolean z11 = d3.f33781a;
        this.f34035g = m0Var.getLayoutDirection() == 1 ? (((width - paddingRight) - this.f34034f) - this.G) + i11 : paddingLeft + this.G + i11;
    }
}
