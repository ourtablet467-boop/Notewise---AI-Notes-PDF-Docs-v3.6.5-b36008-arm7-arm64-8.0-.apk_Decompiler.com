package jc;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;
import com.yygg.note.app.R;
import java.util.ArrayList;
import oa.ld;
import oa.ya;
import p.w0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class q {
    public ColorStateList A;
    public Typeface B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f25044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TimeInterpolator f25046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TimeInterpolator f25047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TimeInterpolator f25048f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f25049g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextInputLayout f25050h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f25051i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f25052j;
    public FrameLayout k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AnimatorSet f25053l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f25054m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f25055n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f25056o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f25057p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f25058q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public w0 f25059r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CharSequence f25060s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f25061t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f25062u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ColorStateList f25063v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public CharSequence f25064w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f25065x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public w0 f25066y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f25067z;

    public q(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f25049g = context;
        this.f25050h = textInputLayout;
        this.f25054m = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
        this.f25043a = ya.c(context, R.attr.motionDurationShort4, 217);
        this.f25044b = ya.c(context, R.attr.motionDurationMedium4, 167);
        this.f25045c = ya.c(context, R.attr.motionDurationShort4, 167);
        this.f25046d = ya.d(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, bb.a.f2600d);
        LinearInterpolator linearInterpolator = bb.a.f2597a;
        this.f25047e = ya.d(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, linearInterpolator);
        this.f25048f = ya.d(context, R.attr.motionEasingLinearInterpolator, linearInterpolator);
    }

    public final void a(w0 w0Var, int i11) {
        if (this.f25051i == null && this.k == null) {
            Context context = this.f25049g;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f25051i = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f25051i;
            TextInputLayout textInputLayout = this.f25050h;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.k = new FrameLayout(context);
            this.f25051i.addView(this.k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i11 == 0 || i11 == 1) {
            this.k.setVisibility(0);
            this.k.addView(w0Var);
        } else {
            this.f25051i.addView(w0Var, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f25051i.setVisibility(0);
        this.f25052j++;
    }

    public final void b() {
        if (this.f25051i != null) {
            TextInputLayout textInputLayout = this.f25050h;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f25049g;
                boolean zF = ld.f(context);
                LinearLayout linearLayout = this.f25051i;
                int paddingStart = editText.getPaddingStart();
                if (zF) {
                    paddingStart = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
                if (zF) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
                }
                int paddingEnd = editText.getPaddingEnd();
                if (zF) {
                    paddingEnd = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                linearLayout.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, 0);
            }
        }
    }

    public final void c() {
        AnimatorSet animatorSet = this.f25053l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final void d(ArrayList arrayList, boolean z5, w0 w0Var, int i11, int i12, int i13) {
        if (w0Var != null) {
            if (!z5) {
                return;
            }
            if (i11 == i13 || i11 == i12) {
                boolean z11 = i13 == i11;
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(w0Var, (Property<w0, Float>) View.ALPHA, z11 ? 1.0f : 0.0f);
                int i14 = this.f25045c;
                objectAnimatorOfFloat.setDuration(z11 ? this.f25044b : i14);
                objectAnimatorOfFloat.setInterpolator(z11 ? this.f25047e : this.f25048f);
                if (i11 == i13 && i12 != 0) {
                    objectAnimatorOfFloat.setStartDelay(i14);
                }
                arrayList.add(objectAnimatorOfFloat);
                if (i13 == i11 && i12 != 0) {
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(w0Var, (Property<w0, Float>) View.TRANSLATION_Y, -this.f25054m, 0.0f);
                    objectAnimatorOfFloat2.setDuration(this.f25043a);
                    objectAnimatorOfFloat2.setInterpolator(this.f25046d);
                    objectAnimatorOfFloat2.setStartDelay(i14);
                    arrayList.add(objectAnimatorOfFloat2);
                }
            }
        }
    }

    public final TextView e(int i11) {
        if (i11 == 1) {
            return this.f25059r;
        }
        if (i11 != 2) {
            return null;
        }
        return this.f25066y;
    }

    public final void f() {
        this.f25057p = null;
        c();
        if (this.f25055n == 1) {
            if (!this.f25065x || TextUtils.isEmpty(this.f25064w)) {
                this.f25056o = 0;
            } else {
                this.f25056o = 2;
            }
        }
        i(this.f25055n, this.f25056o, h(this.f25059r, ""));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001d  */
    public final void g(w0 w0Var, int i11) {
        LinearLayout linearLayout = this.f25051i;
        if (linearLayout == null) {
            return;
        }
        if (i11 == 0 || i11 == 1) {
            FrameLayout frameLayout = this.k;
            if (frameLayout != null) {
                frameLayout.removeView(w0Var);
            } else {
                linearLayout.removeView(w0Var);
            }
        } else {
            linearLayout.removeView(w0Var);
        }
        int i12 = this.f25052j - 1;
        this.f25052j = i12;
        LinearLayout linearLayout2 = this.f25051i;
        if (i12 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    public final boolean h(w0 w0Var, CharSequence charSequence) {
        TextInputLayout textInputLayout = this.f25050h;
        if (!textInputLayout.isLaidOut() || !textInputLayout.isEnabled() || (this.f25056o == this.f25055n && w0Var != null && TextUtils.equals(w0Var.getText(), charSequence))) {
            return false;
        }
        return true;
    }

    public final void i(int i11, int i12, boolean z5) {
        TextView textViewE;
        TextView textViewE2;
        if (i11 == i12) {
            return;
        }
        if (z5) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f25053l = animatorSet;
            ArrayList arrayList = new ArrayList();
            d(arrayList, this.f25065x, this.f25066y, 2, i11, i12);
            d(arrayList, this.f25058q, this.f25059r, 1, i11, i12);
            l2.f.b(animatorSet, arrayList);
            animatorSet.addListener(new o(this, i12, e(i11), i11, e(i12)));
            animatorSet.start();
        } else if (i11 != i12) {
            if (i12 != 0 && (textViewE2 = e(i12)) != null) {
                textViewE2.setVisibility(0);
                textViewE2.setAlpha(1.0f);
            }
            if (i11 != 0 && (textViewE = e(i11)) != null) {
                textViewE.setVisibility(4);
                if (i11 == 1) {
                    textViewE.setText((CharSequence) null);
                }
            }
            this.f25055n = i12;
        }
        TextInputLayout textInputLayout = this.f25050h;
        textInputLayout.t();
        textInputLayout.w(z5, false);
        textInputLayout.z();
    }
}
