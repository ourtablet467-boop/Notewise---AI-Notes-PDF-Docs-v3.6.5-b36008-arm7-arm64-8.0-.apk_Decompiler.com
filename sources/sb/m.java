package sb;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.yygg.note.app.R;
import dc.o;
import dc.z;
import java.util.ArrayList;
import oa.n0;
import oa.ya;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f39213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f39214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RippleDrawable f39215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f39216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public RippleDrawable f39217e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f39218f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f39220h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f39221i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f39222j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public StateListAnimator f39223l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Animator f39224m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public bb.e f39225n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public bb.e f39226o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f39228q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final FloatingActionButton f39230s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final s5.e f39231t;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final c2.a f39211y = bb.a.f2599c;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f39212z = R.attr.motionDurationLong2;
    public static final int A = R.attr.motionEasingEmphasizedInterpolator;
    public static final int B = R.attr.motionDurationMedium1;
    public static final int C = R.attr.motionEasingEmphasizedAccelerateInterpolator;
    public static final int[] D = {android.R.attr.state_pressed, android.R.attr.state_enabled};
    public static final int[] E = {android.R.attr.state_hovered, android.R.attr.state_focused, android.R.attr.state_enabled};
    public static final int[] F = {android.R.attr.state_focused, android.R.attr.state_enabled};
    public static final int[] G = {android.R.attr.state_hovered, android.R.attr.state_enabled};
    public static final int[] H = {android.R.attr.state_enabled};
    public static final int[] I = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f39219g = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f39227p = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f39229r = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Rect f39232u = new Rect();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RectF f39233v = new RectF();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final RectF f39234w = new RectF();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Matrix f39235x = new Matrix();

    public m(FloatingActionButton floatingActionButton, s5.e eVar) {
        this.f39230s = floatingActionButton;
        this.f39231t = eVar;
    }

    public final void a(float f10, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f39230s.getDrawable();
        if (drawable != null && this.f39228q != 0) {
            float intrinsicWidth = drawable.getIntrinsicWidth();
            float intrinsicHeight = drawable.getIntrinsicHeight();
            RectF rectF = this.f39233v;
            rectF.set(0.0f, 0.0f, intrinsicWidth, intrinsicHeight);
            float f11 = this.f39228q;
            RectF rectF2 = this.f39234w;
            rectF2.set(0.0f, 0.0f, f11, f11);
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
            float f12 = this.f39228q / 2.0f;
            matrix.postScale(f10, f10, f12, f12);
        }
    }

    public final AnimatorSet b(bb.e eVar, float f10, float f11, float f12) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f10};
        FloatingActionButton floatingActionButton = this.f39230s;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) property, fArr);
        eVar.f("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_X, f11);
        eVar.f("scale").a(objectAnimatorOfFloat2);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 == 26) {
            objectAnimatorOfFloat2.setEvaluator(new k());
        }
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_Y, f11);
        eVar.f("scale").a(objectAnimatorOfFloat3);
        if (i11 == 26) {
            objectAnimatorOfFloat3.setEvaluator(new k());
        }
        arrayList.add(objectAnimatorOfFloat3);
        Matrix matrix = this.f39235x;
        a(f12, matrix);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(floatingActionButton, new bb.d(), new j(this), new Matrix(matrix));
        eVar.f("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        l2.f.b(animatorSet, arrayList);
        return animatorSet;
    }

    public final AnimatorSet c(final float f10, final float f11, final float f12, int i11, int i12) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        FloatingActionButton floatingActionButton = this.f39230s;
        final float alpha = floatingActionButton.getAlpha();
        final float scaleX = floatingActionButton.getScaleX();
        final float scaleY = floatingActionButton.getScaleY();
        final float f13 = this.f39227p;
        final Matrix matrix = new Matrix(this.f39235x);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: sb.i
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                m mVar = this.f39196a;
                mVar.getClass();
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FloatingActionButton floatingActionButton2 = mVar.f39230s;
                floatingActionButton2.setAlpha(bb.a.b(alpha, f10, 0.0f, 0.2f, fFloatValue));
                float f14 = scaleX;
                float f15 = f11;
                floatingActionButton2.setScaleX(bb.a.a(f14, f15, fFloatValue));
                floatingActionButton2.setScaleY(bb.a.a(scaleY, f15, fFloatValue));
                float f16 = f13;
                float f17 = f12;
                mVar.f39227p = bb.a.a(f16, f17, fFloatValue);
                float fA = bb.a.a(f16, f17, fFloatValue);
                Matrix matrix2 = matrix;
                mVar.a(fA, matrix2);
                floatingActionButton2.setImageMatrix(matrix2);
            }
        });
        arrayList.add(valueAnimatorOfFloat);
        l2.f.b(animatorSet, arrayList);
        animatorSet.setDuration(ya.c(floatingActionButton.getContext(), i11, floatingActionButton.getContext().getResources().getInteger(R.integer.material_motion_duration_long_1)));
        animatorSet.setInterpolator(ya.d(floatingActionButton.getContext(), i12, bb.a.f2598b));
        return animatorSet;
    }

    public final AnimatorSet d(float f10, float f11) {
        AnimatorSet animatorSet = new AnimatorSet();
        float[] fArr = {f10};
        FloatingActionButton floatingActionButton = this.f39230s;
        animatorSet.play(ObjectAnimator.ofFloat(floatingActionButton, "elevation", fArr).setDuration(0L)).with(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f11).setDuration(100L));
        animatorSet.setInterpolator(f39211y);
        return animatorSet;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void e(float f10, float f11, float f12) {
        FloatingActionButton floatingActionButton = this.f39230s;
        if (floatingActionButton.getStateListAnimator() == this.f39223l) {
            StateListAnimator stateListAnimator = new StateListAnimator();
            stateListAnimator.addState(D, d(f10, f12));
            stateListAnimator.addState(E, d(f10, f11));
            stateListAnimator.addState(F, d(f10, f11));
            stateListAnimator.addState(G, d(f10, f11));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f10).setDuration(0L));
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(f39211y);
            stateListAnimator.addState(H, animatorSet);
            stateListAnimator.addState(I, d(0.0f, 0.0f));
            this.f39223l = stateListAnimator;
            floatingActionButton.setStateListAnimator(stateListAnimator);
        }
        if (((FloatingActionButton) this.f39231t.f38932c).f9010l || (this.f39218f && floatingActionButton.getSizeDimension() < this.k)) {
            h();
        }
    }

    public final void f() {
    }

    public final void g(o oVar) {
        this.f39213a = oVar;
        l lVar = this.f39214b;
        if (lVar != null) {
            lVar.setShapeAppearanceModel(oVar);
        }
        Drawable.Callback callback = this.f39215c;
        if (callback instanceof z) {
            ((z) callback).setShapeAppearanceModel(oVar);
        }
        c cVar = this.f39216d;
        if (cVar != null) {
            cVar.f39188o = oVar;
            cVar.invalidateSelf();
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x008f  */
    public final void h() {
        s5.e eVar = this.f39231t;
        FloatingActionButton floatingActionButton = (FloatingActionButton) eVar.f38932c;
        FloatingActionButton floatingActionButton2 = (FloatingActionButton) eVar.f38932c;
        boolean z5 = floatingActionButton.f9010l;
        Rect rect = this.f39232u;
        FloatingActionButton floatingActionButton3 = this.f39230s;
        int iMax = 0;
        if (z5) {
            if (this.f39218f) {
                iMax = Math.max((this.k - floatingActionButton3.getSizeDimension()) / 2, 0);
            }
            float elevation = this.f39219g ? floatingActionButton3.getElevation() + this.f39222j : 0.0f;
            int iMax2 = Math.max(iMax, (int) Math.ceil(elevation));
            int iMax3 = Math.max(iMax, (int) Math.ceil(elevation * 1.5f));
            rect.set(iMax2, iMax3, iMax2, iMax3);
        } else if (this.f39218f) {
            int sizeDimension = floatingActionButton3.getSizeDimension();
            int i11 = this.k;
            if (sizeDimension < i11) {
                int sizeDimension2 = (i11 - floatingActionButton3.getSizeDimension()) / 2;
                rect.set(sizeDimension2, sizeDimension2, sizeDimension2, sizeDimension2);
            } else {
                rect.set(0, 0, 0, 0);
            }
        } else {
            rect.set(0, 0, 0, 0);
        }
        n0.c(this.f39217e, "Didn't initialize content background");
        if (((FloatingActionButton) eVar.f38932c).f9010l || (this.f39218f && floatingActionButton3.getSizeDimension() < this.k)) {
            super/*android.view.View*/.setBackgroundDrawable(new InsetDrawable((Drawable) this.f39217e, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            RippleDrawable rippleDrawable = this.f39217e;
            if (rippleDrawable != null) {
                super/*android.view.View*/.setBackgroundDrawable(rippleDrawable);
            }
        }
        int i12 = rect.left;
        int i13 = rect.top;
        int i14 = rect.right;
        int i15 = rect.bottom;
        floatingActionButton2.f9011m.set(i12, i13, i14, i15);
        int i16 = floatingActionButton2.f9009j;
        floatingActionButton2.setPadding(i12 + i16, i13 + i16, i14 + i16, i15 + i16);
    }
}
