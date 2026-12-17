package p;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatSeekBar;
import com.yygg.note.app.R;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d0 extends z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AppCompatSeekBar f33771e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Drawable f33772f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f33773g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f33774h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f33775i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f33776j;

    public d0(AppCompatSeekBar appCompatSeekBar) {
        super(appCompatSeekBar);
        this.f33773g = null;
        this.f33774h = null;
        this.f33775i = false;
        this.f33776j = false;
        this.f33771e = appCompatSeekBar;
    }

    @Override // p.z
    public final void b(AttributeSet attributeSet, int i11) {
        super.b(attributeSet, R.attr.seekBarStyle);
        AppCompatSeekBar appCompatSeekBar = this.f33771e;
        Context context = appCompatSeekBar.getContext();
        int[] iArr = i.a.f22647g;
        ko.t tVarP = ko.t.p(context, attributeSet, iArr, R.attr.seekBarStyle);
        TypedArray typedArray = (TypedArray) tVarP.f26628d;
        v0.q0.l(appCompatSeekBar, appCompatSeekBar.getContext(), iArr, attributeSet, (TypedArray) tVarP.f26628d, R.attr.seekBarStyle);
        Drawable drawableH = tVarP.h(0);
        if (drawableH != null) {
            appCompatSeekBar.setThumb(drawableH);
        }
        Drawable drawableG = tVarP.g(1);
        Drawable drawable = this.f33772f;
        if (drawable != null) {
            drawable.setCallback(null);
        }
        this.f33772f = drawableG;
        if (drawableG != null) {
            drawableG.setCallback(appCompatSeekBar);
            drawableG.setLayoutDirection(appCompatSeekBar.getLayoutDirection());
            if (drawableG.isStateful()) {
                drawableG.setState(appCompatSeekBar.getDrawableState());
            }
            f();
        }
        appCompatSeekBar.invalidate();
        if (typedArray.hasValue(3)) {
            this.f33774h = i1.c(typedArray.getInt(3, -1), this.f33774h);
            this.f33776j = true;
        }
        if (typedArray.hasValue(2)) {
            this.f33773g = tVarP.e(2);
            this.f33775i = true;
        }
        tVarP.r();
        f();
    }

    public final void f() {
        Drawable drawable = this.f33772f;
        if (drawable != null && (this.f33775i || this.f33776j)) {
            Drawable drawableMutate = drawable.mutate();
            this.f33772f = drawableMutate;
            if (this.f33775i) {
                drawableMutate.setTintList(this.f33773g);
            }
            if (this.f33776j) {
                this.f33772f.setTintMode(this.f33774h);
            }
            if (this.f33772f.isStateful()) {
                this.f33772f.setState(this.f33771e.getDrawableState());
            }
        }
    }

    public final void g(Canvas canvas) {
        if (this.f33772f != null) {
            AppCompatSeekBar appCompatSeekBar = this.f33771e;
            int max = appCompatSeekBar.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f33772f.getIntrinsicWidth();
                int intrinsicHeight = this.f33772f.getIntrinsicHeight();
                int i11 = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i12 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f33772f.setBounds(-i11, -i12, i11, i12);
                float width = ((appCompatSeekBar.getWidth() - appCompatSeekBar.getPaddingLeft()) - appCompatSeekBar.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(appCompatSeekBar.getPaddingLeft(), appCompatSeekBar.getHeight() / 2);
                for (int i13 = 0; i13 <= max; i13++) {
                    this.f33772f.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
