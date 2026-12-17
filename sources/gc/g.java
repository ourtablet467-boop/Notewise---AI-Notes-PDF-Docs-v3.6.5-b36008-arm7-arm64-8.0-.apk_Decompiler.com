package gc;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yygg.note.app.R;
import dc.o;
import na.nc;
import oa.ld;
import pf.p;
import ub.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class g extends FrameLayout {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final f f20426m = new f(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h f20427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f20428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20429d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f20430e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f20431f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f20432g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f20433h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ColorStateList f20434i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public PorterDuff.Mode f20435j;
    public Rect k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f20436l;

    public g(Context context, AttributeSet attributeSet) {
        Drawable drawable;
        super(kc.a.a(context, attributeSet, 0, 0), attributeSet);
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, ab.a.U);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            setElevation(typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0));
        }
        this.f20429d = typedArrayObtainStyledAttributes.getInt(2, 0);
        if (typedArrayObtainStyledAttributes.hasValue(8) || typedArrayObtainStyledAttributes.hasValue(9)) {
            this.f20428c = o.c(context2, attributeSet, 0, 0).a();
        }
        this.f20430e = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
        setBackgroundTintList(ld.a(context2, typedArrayObtainStyledAttributes, 4));
        setBackgroundTintMode(r.n(typedArrayObtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
        this.f20431f = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        this.f20432g = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1);
        this.f20433h = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, -1);
        typedArrayObtainStyledAttributes.recycle();
        setOnTouchListener(f20426m);
        setFocusable(true);
        if (getBackground() == null) {
            int iF = nc.f(nc.d(this, R.attr.colorSurface), getBackgroundOverlayColorAlpha(), nc.d(this, R.attr.colorOnSurface));
            o oVar = this.f20428c;
            if (oVar != null) {
                c2.a aVar = h.f20437u;
                dc.j jVar = new dc.j(oVar);
                jVar.q(ColorStateList.valueOf(iF));
                drawable = jVar;
            } else {
                Resources resources = getResources();
                c2.a aVar2 = h.f20437u;
                float dimension = resources.getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(dimension);
                gradientDrawable.setColor(iF);
                drawable = gradientDrawable;
            }
            ColorStateList colorStateList = this.f20434i;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
            setBackground(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBaseTransientBottomBar(h hVar) {
        this.f20427b = hVar;
    }

    public float getActionTextColorAlpha() {
        return this.f20431f;
    }

    public int getAnimationMode() {
        return this.f20429d;
    }

    public float getBackgroundOverlayColorAlpha() {
        return this.f20430e;
    }

    public int getMaxInlineActionWidth() {
        return this.f20433h;
    }

    public int getMaxWidth() {
        return this.f20432g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        h hVar = this.f20427b;
        if (hVar != null) {
            hVar.b();
        }
        requestApplyInsets();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        boolean z5;
        super.onDetachedFromWindow();
        h hVar = this.f20427b;
        if (hVar != null) {
            p pVarF = p.f();
            e eVar = hVar.f20460t;
            synchronized (pVarF.f35392c) {
                try {
                    z5 = true;
                    if (!pVarF.i(eVar)) {
                        l lVar = (l) pVarF.f35395f;
                        if (!(lVar != null && lVar.f20464a.get() == eVar)) {
                            z5 = false;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (z5) {
                h.f20440x.post(new d(hVar, 1));
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i11, int i12, int i13, int i14) {
        super.onLayout(z5, i11, i12, i13, i14);
        h hVar = this.f20427b;
        if (hVar != null && hVar.f20458r) {
            hVar.e();
            hVar.f20458r = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        int i13 = this.f20432g;
        if (i13 > 0 && getMeasuredWidth() > i13) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(i13, 1073741824), i12);
        }
    }

    public void setAnimationMode(int i11) {
        this.f20429d = i11;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable != null && this.f20434i != null) {
            drawable = drawable.mutate();
            drawable.setTintList(this.f20434i);
            drawable.setTintMode(this.f20435j);
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        this.f20434i = colorStateList;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            drawableMutate.setTintList(colorStateList);
            drawableMutate.setTintMode(this.f20435j);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        this.f20435j = mode;
        if (getBackground() != null) {
            Drawable drawableMutate = getBackground().mutate();
            drawableMutate.setTintMode(mode);
            if (drawableMutate != getBackground()) {
                super.setBackgroundDrawable(drawableMutate);
            }
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        if (!this.f20436l && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            this.k = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            h hVar = this.f20427b;
            if (hVar != null) {
                c2.a aVar = h.f20437u;
                hVar.f();
            }
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        setOnTouchListener(onClickListener != null ? null : f20426m);
        super.setOnClickListener(onClickListener);
    }
}
