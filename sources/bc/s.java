package bc;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.google.android.material.search.SearchBar;
import com.google.android.material.search.SearchView;
import na.vb;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f2649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinearLayout f2650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f2651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f2652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final View f2653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final View f2654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f2655g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f2656h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f2657i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final View f2658j;
    public final TextView k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final View f2659l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ViewGroup f2660m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f2661n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Object f2662o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ViewGroup f2663p;

    public s(ScrollView scrollView, MaterialButton materialButton, TextView textView, MaterialButton materialButton2, MaterialButton materialButton3, TextView textView2, TextView textView3, MaterialButton materialButton4, LinearProgressIndicator linearProgressIndicator, MaterialButton materialButton5, LinearLayout linearLayout, MaterialButton materialButton6, LinearLayout linearLayout2, MaterialButton materialButton7, LinearLayout linearLayout3, LinearLayout linearLayout4) {
        this.f2651c = scrollView;
        this.f2652d = materialButton;
        this.f2649a = textView;
        this.f2653e = materialButton2;
        this.f2654f = materialButton3;
        this.f2655g = textView2;
        this.f2656h = textView3;
        this.f2657i = materialButton4;
        this.f2658j = linearProgressIndicator;
        this.k = materialButton5;
        this.f2650b = linearLayout;
        this.f2659l = materialButton6;
        this.f2660m = linearLayout2;
        this.f2661n = materialButton7;
        this.f2662o = linearLayout3;
        this.f2663p = linearLayout4;
    }

    public static void a(s sVar, float f10) {
        ActionMenuView actionMenuViewH;
        ((ImageButton) sVar.f2659l).setAlpha(f10);
        sVar.f2653e.setAlpha(f10);
        ((TouchObserverFrameLayout) sVar.f2660m).setAlpha(f10);
        if (((SearchView) sVar.f2651c).f9085y && (actionMenuViewH = ub.r.h((MaterialToolbar) sVar.f2657i)) != null) {
            actionMenuViewH.setAlpha(f10);
        }
    }

    public static AnimatorSet h(boolean z5, View view, int i11, int i12) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(i11, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new ub.j(new t2.f(19), view));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(i12, 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(ub.j.a(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(z5 ? 300L : 250L);
        animatorSet.setInterpolator(ub.l.a(z5, bb.a.f2598b));
        return animatorSet;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void b(AnimatorSet animatorSet) {
        ImageButton imageButtonJ = ub.r.j((MaterialToolbar) this.f2657i);
        if (imageButtonJ == null) {
            return;
        }
        Drawable drawableB = vb.b(imageButtonJ.getDrawable());
        if (((SearchView) this.f2651c).f9084x) {
            if (drawableB instanceof l.a) {
                l.a aVar = (l.a) drawableB;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.addUpdateListener(new p(aVar, 0));
                animatorSet.playTogether(valueAnimatorOfFloat);
            }
            if (drawableB instanceof ub.e) {
                ub.e eVar = (ub.e) drawableB;
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat2.addUpdateListener(new p(eVar, 1));
                animatorSet.playTogether(valueAnimatorOfFloat2);
            }
            SearchBar searchBar = (SearchBar) this.f2663p;
            if (searchBar != null) {
                if (searchBar.getNavigationIcon() != null) {
                    return;
                }
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat3.addUpdateListener(new p(imageButtonJ, 3));
                animatorSet.playTogether(valueAnimatorOfFloat3);
            }
        } else {
            if (drawableB instanceof l.a) {
                ((l.a) drawableB).setProgress(1.0f);
            }
            if (drawableB instanceof ub.e) {
                ((ub.e) drawableB).a(1.0f);
            }
        }
    }

    public AnimatorSet c(boolean z5) {
        AnimatorSet animatorSet = new AnimatorSet();
        MaterialToolbar materialToolbar = (MaterialToolbar) this.f2657i;
        ImageButton imageButtonJ = ub.r.j(materialToolbar);
        if (imageButtonJ != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(j(ub.r.j((SearchBar) this.f2663p), imageButtonJ), 0.0f);
            valueAnimatorOfFloat.addUpdateListener(new ub.j(new t2.f(19), imageButtonJ));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f(), 0.0f);
            valueAnimatorOfFloat2.addUpdateListener(ub.j.a(imageButtonJ));
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        }
        ActionMenuView actionMenuViewH = ub.r.h(materialToolbar);
        if (actionMenuViewH != null) {
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(j(ub.r.h((SearchBar) this.f2663p), actionMenuViewH), 0.0f);
            valueAnimatorOfFloat3.addUpdateListener(new ub.j(new t2.f(19), actionMenuViewH));
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f(), 0.0f);
            valueAnimatorOfFloat4.addUpdateListener(ub.j.a(actionMenuViewH));
            animatorSet.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat4);
        }
        animatorSet.setDuration(z5 ? 300L : 250L);
        animatorSet.setInterpolator(ub.l.a(z5, bb.a.f2598b));
        return animatorSet;
    }

    public AnimatorSet d(boolean z5) {
        EditText editText = (EditText) this.k;
        Toolbar toolbar = (Toolbar) this.f2658j;
        SearchView searchView = (SearchView) this.f2651c;
        AnimatorSet animatorSet = new AnimatorSet();
        int i11 = 0;
        if (((AnimatorSet) this.f2662o) == null) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            b(animatorSet2);
            animatorSet2.setDuration(z5 ? 300L : 250L);
            animatorSet2.setInterpolator(ub.l.a(z5, bb.a.f2598b));
            animatorSet.playTogether(animatorSet2, c(z5));
        }
        TimeInterpolator timeInterpolator = z5 ? bb.a.f2597a : bb.a.f2598b;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z5 ? 300L : 250L);
        valueAnimatorOfFloat.setStartDelay(z5 ? 100L : 0L);
        valueAnimatorOfFloat.setInterpolator(ub.l.a(z5, timeInterpolator));
        valueAnimatorOfFloat.addUpdateListener(new ub.j(new t2.f(22), this.f2652d));
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) this.f2654f;
        wb.h hVar = (wb.h) this.f2661n;
        Rect rect = hVar.f44162j;
        Rect rectB = hVar.k;
        if (rect == null) {
            rect = new Rect(searchView.getLeft(), searchView.getTop(), searchView.getRight(), searchView.getBottom());
        }
        if (rectB == null) {
            rectB = ub.r.b(clippableRoundedCornerLayout, (SearchBar) this.f2663p);
        }
        final Rect rect2 = new Rect(rectB);
        final float cornerSize = ((SearchBar) this.f2663p).getCornerSize();
        float[] cornerRadii = clippableRoundedCornerLayout.getCornerRadii();
        float[] fArrB = hVar.b();
        final float[] fArr = {Math.max(cornerRadii[0], fArrB[0]), Math.max(cornerRadii[1], fArrB[1]), Math.max(cornerRadii[2], fArrB[2]), Math.max(cornerRadii[3], fArrB[3]), Math.max(cornerRadii[4], fArrB[4]), Math.max(cornerRadii[5], fArrB[5]), Math.max(cornerRadii[6], fArrB[6]), Math.max(cornerRadii[7], fArrB[7])};
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new sb.k(rect2), rectB, rect);
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: bc.o
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                s sVar = this.f2638a;
                sVar.getClass();
                float animatedFraction = valueAnimator.getAnimatedFraction();
                float[] fArr2 = fArr;
                float f10 = fArr2[0];
                float f11 = cornerSize;
                float[] fArr3 = {bb.a.a(f11, f10, animatedFraction), bb.a.a(f11, fArr2[1], animatedFraction), bb.a.a(f11, fArr2[2], animatedFraction), bb.a.a(f11, fArr2[3], animatedFraction), bb.a.a(f11, fArr2[4], animatedFraction), bb.a.a(f11, fArr2[5], animatedFraction), bb.a.a(f11, fArr2[6], animatedFraction), bb.a.a(f11, fArr2[7], animatedFraction)};
                ClippableRoundedCornerLayout clippableRoundedCornerLayout2 = (ClippableRoundedCornerLayout) sVar.f2654f;
                clippableRoundedCornerLayout2.getClass();
                Rect rect3 = rect2;
                clippableRoundedCornerLayout2.a(rect3.left, rect3.top, rect3.right, rect3.bottom, fArr3);
            }
        });
        valueAnimatorOfObject.setDuration(z5 ? 300L : 250L);
        c2.a aVar = bb.a.f2598b;
        valueAnimatorOfObject.setInterpolator(ub.l.a(z5, aVar));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(z5 ? 50L : 42L);
        valueAnimatorOfFloat2.setStartDelay(z5 ? 250L : 0L);
        LinearInterpolator linearInterpolator = bb.a.f2597a;
        valueAnimatorOfFloat2.setInterpolator(ub.l.a(z5, linearInterpolator));
        valueAnimatorOfFloat2.addUpdateListener(new ub.j(new t2.f(22), (ImageButton) this.f2659l));
        TouchObserverFrameLayout touchObserverFrameLayout = (TouchObserverFrameLayout) this.f2660m;
        AnimatorSet animatorSet3 = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.setDuration(z5 ? 150L : 83L);
        valueAnimatorOfFloat3.setStartDelay(z5 ? 75L : 0L);
        valueAnimatorOfFloat3.setInterpolator(ub.l.a(z5, linearInterpolator));
        View view = this.f2653e;
        valueAnimatorOfFloat3.addUpdateListener(new ub.j(new t2.f(22), view, touchObserverFrameLayout));
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat((touchObserverFrameLayout.getHeight() * 0.050000012f) / 2.0f, 0.0f);
        valueAnimatorOfFloat4.setDuration(z5 ? 300L : 250L);
        valueAnimatorOfFloat4.setInterpolator(ub.l.a(z5, aVar));
        valueAnimatorOfFloat4.addUpdateListener(ub.j.a(view));
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.95f, 1.0f);
        valueAnimatorOfFloat5.setDuration(z5 ? 300L : 250L);
        valueAnimatorOfFloat5.setInterpolator(ub.l.a(z5, aVar));
        valueAnimatorOfFloat5.addUpdateListener(new ub.j(new t2.f(21), touchObserverFrameLayout));
        animatorSet3.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat4, valueAnimatorOfFloat5);
        View view2 = (FrameLayout) this.f2655g;
        Animator animatorH = h(z5, view2, e(view2), f());
        Animator animatorH2 = h(z5, toolbar, e(toolbar), f());
        ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat6.setDuration(z5 ? 300L : 250L);
        valueAnimatorOfFloat6.setInterpolator(ub.l.a(z5, aVar));
        if (searchView.f9085y) {
            valueAnimatorOfFloat6.addUpdateListener(new ic.d(ub.r.h(toolbar), ub.r.h((MaterialToolbar) this.f2657i)));
        }
        Animator animatorI = i(editText, z5);
        Animator animatorI2 = i(this.f2649a, z5);
        AnimatorSet animatorSet4 = new AnimatorSet();
        if (((SearchBar) this.f2663p) != null && !TextUtils.equals(editText.getText(), ((SearchBar) this.f2663p).getText())) {
            ValueAnimator valueAnimatorOfFloat7 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat7.addUpdateListener(new p(this, 2));
            animatorSet4.playTogether(valueAnimatorOfFloat7);
        }
        if (((SearchBar) this.f2663p) != null && TextUtils.equals(editText.getText(), ((SearchBar) this.f2663p).getText())) {
            Rect rect3 = new Rect(0, 0, editText.getWidth(), editText.getHeight());
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(((SearchBar) this.f2663p).getTextView().getWidth(), editText.getWidth());
            valueAnimatorOfInt.addUpdateListener(new n(i11, this, rect3));
            animatorSet4.playTogether(valueAnimatorOfInt);
        }
        animatorSet4.setDuration(z5 ? 300L : 250L);
        animatorSet4.setInterpolator(ub.l.a(z5, linearInterpolator));
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfObject, valueAnimatorOfFloat2, animatorSet3, animatorH, animatorH2, valueAnimatorOfFloat6, animatorI, animatorI2, animatorSet4);
        animatorSet.addListener(new r(this, z5));
        return animatorSet;
    }

    public int e(View view) {
        int marginEnd = ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).getMarginEnd();
        int iK = k((SearchBar) this.f2663p);
        return ((SearchBar) this.f2663p).getLayoutDirection() == 1 ? iK - marginEnd : ((((SearchBar) this.f2663p).getWidth() + iK) + marginEnd) - ((SearchView) this.f2651c).getWidth();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int f() {
        FrameLayout frameLayout = (FrameLayout) this.f2656h;
        int height = (frameLayout.getHeight() / 2) + frameLayout.getTop();
        SearchBar searchBar = (SearchBar) this.f2663p;
        int top = searchBar.getTop();
        ViewParent parent = searchBar.getParent();
        while (true) {
            ViewParent viewParent = parent;
            if (!(viewParent instanceof View) || viewParent == ((SearchView) this.f2651c).getParent()) {
                break;
            }
            top += ((View) viewParent).getTop();
            parent = viewParent.getParent();
        }
        return ((((SearchBar) this.f2663p).getHeight() / 2) + top) - height;
    }

    public AnimatorSet g(boolean z5) {
        AnimatorSet animatorSet = new AnimatorSet();
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) this.f2654f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(clippableRoundedCornerLayout.getHeight(), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(ub.j.a(clippableRoundedCornerLayout));
        animatorSet.playTogether(valueAnimatorOfFloat);
        b(animatorSet);
        animatorSet.setInterpolator(ub.l.a(z5, bb.a.f2598b));
        animatorSet.setDuration(z5 ? 350L : 300L);
        return animatorSet;
    }

    public AnimatorSet i(View view, boolean z5) {
        TextView placeholderTextView = ((SearchBar) this.f2663p).getPlaceholderTextView();
        if (TextUtils.isEmpty(placeholderTextView.getText()) || z5) {
            placeholderTextView = ((SearchBar) this.f2663p).getTextView();
        }
        return h(z5, view, k(placeholderTextView) - (this.f2650b.getLeft() + view.getLeft()), f());
    }

    public int j(View view, View view2) {
        if (view != null) {
            return k(view) - k(view2);
        }
        int marginStart = ((ViewGroup.MarginLayoutParams) view2.getLayoutParams()).getMarginStart();
        int paddingStart = ((SearchBar) this.f2663p).getPaddingStart();
        int iK = k((SearchBar) this.f2663p);
        return ((SearchBar) this.f2663p).getLayoutDirection() == 1 ? (((((SearchBar) this.f2663p).getWidth() + iK) + marginStart) - paddingStart) - ((SearchView) this.f2651c).getRight() : (iK - marginStart) + paddingStart;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int k(View view) {
        int left = view.getLeft();
        ViewParent parent = view.getParent();
        while (true) {
            ViewParent viewParent = parent;
            if (!(viewParent instanceof View) || viewParent == ((SearchView) this.f2651c).getParent()) {
                break;
            }
            left += ((View) viewParent).getLeft();
            parent = viewParent.getParent();
        }
        return left;
    }

    public AnimatorSet l() {
        SearchView searchView = (SearchView) this.f2651c;
        if (((SearchBar) this.f2663p) != null) {
            if (searchView.h()) {
                searchView.f();
            }
            AnimatorSet animatorSetD = d(false);
            animatorSetD.addListener(new q(this, 1));
            animatorSetD.start();
            return animatorSetD;
        }
        if (searchView.h()) {
            searchView.f();
        }
        AnimatorSet animatorSetG = g(false);
        animatorSetG.addListener(new q(this, 3));
        animatorSetG.start();
        return animatorSetG;
    }

    public s(SearchView searchView) {
        this.f2651c = searchView;
        this.f2652d = searchView.f9063b;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = searchView.f9064c;
        this.f2654f = clippableRoundedCornerLayout;
        this.f2655g = searchView.f9067f;
        this.f2656h = searchView.f9068g;
        this.f2657i = searchView.f9069h;
        this.f2658j = searchView.f9070i;
        this.f2649a = searchView.f9071j;
        this.k = searchView.f9072l;
        this.f2659l = searchView.f9073m;
        this.f2653e = searchView.f9074n;
        this.f2660m = searchView.f9075o;
        this.f2650b = searchView.k;
        this.f2661n = new wb.h(clippableRoundedCornerLayout);
    }
}
