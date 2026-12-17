package ic;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.tabs.TabLayout;
import ub.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends LinearLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f23310d = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ValueAnimator f23311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TabLayout f23312c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(TabLayout tabLayout, Context context) {
        super(context);
        this.f23312c = tabLayout;
        setWillNotDraw(false);
    }

    public final void a(int i11) {
        TabLayout tabLayout = this.f23312c;
        if (tabLayout.f9133p0 == 0 || (tabLayout.getTabSelectedIndicator().getBounds().left == -1 && tabLayout.getTabSelectedIndicator().getBounds().right == -1)) {
            View childAt = getChildAt(i11);
            p6.e eVar = tabLayout.J;
            Drawable drawable = tabLayout.f9132p;
            eVar.getClass();
            RectF rectFL = p6.e.l(tabLayout, childAt);
            drawable.setBounds((int) rectFL.left, drawable.getBounds().top, (int) rectFL.right, drawable.getBounds().bottom);
            tabLayout.f9115b = i11;
        }
    }

    public final void b(int i11) {
        TabLayout tabLayout = this.f23312c;
        Rect bounds = tabLayout.f9132p.getBounds();
        tabLayout.f9132p.setBounds(bounds.left, 0, bounds.right, i11);
        requestLayout();
    }

    public final void c(View view, View view2, float f10) {
        TabLayout tabLayout = this.f23312c;
        if (view == null || view.getWidth() <= 0) {
            Drawable drawable = tabLayout.f9132p;
            drawable.setBounds(-1, drawable.getBounds().top, -1, tabLayout.f9132p.getBounds().bottom);
        } else {
            tabLayout.J.x(tabLayout, view, view2, f10, tabLayout.f9132p);
        }
        postInvalidateOnAnimation();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void d(int i11, int i12, boolean z5) {
        TabLayout tabLayout = this.f23312c;
        if (tabLayout.f9115b == i11) {
            return;
        }
        View childAt = getChildAt(tabLayout.getSelectedTabPosition());
        View childAt2 = getChildAt(i11);
        if (childAt2 == null) {
            a(tabLayout.getSelectedTabPosition());
            return;
        }
        tabLayout.f9115b = i11;
        d dVar = new d(this, childAt, childAt2);
        if (!z5) {
            this.f23311b.removeAllUpdateListeners();
            this.f23311b.addUpdateListener(dVar);
            return;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f23311b = valueAnimator;
        valueAnimator.setInterpolator(tabLayout.f9125l0);
        valueAnimator.setDuration(i12);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        valueAnimator.addUpdateListener(dVar);
        valueAnimator.start();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0071  */
    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int height;
        TabLayout tabLayout = this.f23312c;
        int iHeight = tabLayout.f9132p.getBounds().height();
        if (iHeight < 0) {
            iHeight = tabLayout.f9132p.getIntrinsicHeight();
        }
        int i11 = tabLayout.C;
        if (i11 != 0) {
            if (i11 != 1) {
                height = 0;
                if (i11 != 2) {
                    iHeight = i11 != 3 ? 0 : getHeight();
                }
            } else {
                height = (getHeight() - iHeight) / 2;
                iHeight = (getHeight() + iHeight) / 2;
            }
            if (tabLayout.f9132p.getBounds().width() > 0) {
                Rect bounds = tabLayout.f9132p.getBounds();
                tabLayout.f9132p.setBounds(bounds.left, height, bounds.right, iHeight);
                tabLayout.f9132p.draw(canvas);
            }
            super.draw(canvas);
        }
        height = getHeight() - iHeight;
        iHeight = getHeight();
        if (tabLayout.f9132p.getBounds().width() > 0) {
            Rect bounds2 = tabLayout.f9132p.getBounds();
            tabLayout.f9132p.setBounds(bounds2.left, height, bounds2.right, iHeight);
            tabLayout.f9132p.draw(canvas);
        }
        super.draw(canvas);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z5, int i11, int i12, int i13, int i14) {
        super.onLayout(z5, i11, i12, i13, i14);
        ValueAnimator valueAnimator = this.f23311b;
        TabLayout tabLayout = this.f23312c;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            d(tabLayout.getSelectedTabPosition(), -1, false);
            return;
        }
        if (tabLayout.f9115b == -1) {
            tabLayout.f9115b = tabLayout.getSelectedTabPosition();
        }
        a(tabLayout.f9115b);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (View.MeasureSpec.getMode(i11) != 1073741824) {
            return;
        }
        TabLayout tabLayout = this.f23312c;
        boolean z5 = true;
        if (tabLayout.A == 1 || tabLayout.D == 2) {
            int childCount = getChildCount();
            int iMax = 0;
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = getChildAt(i13);
                if (childAt.getVisibility() == 0) {
                    iMax = Math.max(iMax, childAt.getMeasuredWidth());
                }
            }
            if (iMax <= 0) {
                return;
            }
            if (iMax * childCount <= getMeasuredWidth() - (((int) r.g(getContext(), 16)) * 2)) {
                boolean z11 = false;
                for (int i14 = 0; i14 < childCount; i14++) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i14).getLayoutParams();
                    if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                        layoutParams.width = iMax;
                        layoutParams.weight = 0.0f;
                        z11 = true;
                    }
                }
                z5 = z11;
            } else {
                tabLayout.A = 0;
                tabLayout.i(false);
            }
            if (z5) {
                super.onMeasure(i11, i12);
            }
        }
    }
}
