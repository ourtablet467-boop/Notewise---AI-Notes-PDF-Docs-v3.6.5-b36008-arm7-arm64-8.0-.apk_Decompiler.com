package ic;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import java.util.WeakHashMap;
import kotlin.jvm.internal.IntCompanionObject;
import na.n0;
import p.z2;
import ub.r;
import v0.j0;
import v0.q0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends LinearLayout {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f23319m = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f23320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f23321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ImageView f23322d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public View f23323e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public db.a f23324f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f23325g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextView f23326h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ImageView f23327i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f23328j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ TabLayout f23329l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(TabLayout tabLayout, Context context) {
        super(context);
        this.f23329l = tabLayout;
        this.k = 2;
        e(context);
        setPaddingRelative(tabLayout.f9119f, tabLayout.f9120g, tabLayout.f9121h, tabLayout.f9122i);
        setGravity(17);
        setOrientation(!tabLayout.E ? 1 : 0);
        setClickable(true);
        PointerIcon systemIcon = PointerIcon.getSystemIcon(getContext(), 1002);
        WeakHashMap weakHashMap = q0.f41885a;
        j0.a(this, systemIcon);
    }

    private db.a getBadge() {
        return this.f23324f;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private db.a getOrCreateBadge() {
        if (this.f23324f == null) {
            this.f23324f = new db.a(getContext(), null);
        }
        b();
        db.a aVar = this.f23324f;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("Unable to create badge");
    }

    public final void a() {
        if (this.f23324f != null) {
            setClipChildren(true);
            setClipToPadding(true);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(true);
                viewGroup.setClipToPadding(true);
            }
            View view = this.f23323e;
            if (view != null) {
                db.a aVar = this.f23324f;
                if (aVar != null) {
                    if (aVar.e() != null) {
                        aVar.e().setForeground(null);
                    } else {
                        view.getOverlay().remove(aVar);
                    }
                }
                this.f23323e = null;
            }
        }
    }

    public final void b() {
        if (this.f23324f != null) {
            if (this.f23325g != null) {
                a();
                return;
            }
            TextView textView = this.f23321c;
            if (textView != null && this.f23320b != null) {
                if (this.f23323e == textView) {
                    c(textView);
                    return;
                }
                a();
                TextView textView2 = this.f23321c;
                if (this.f23324f != null && textView2 != null) {
                    setClipChildren(false);
                    setClipToPadding(false);
                    ViewGroup viewGroup = (ViewGroup) getParent();
                    if (viewGroup != null) {
                        viewGroup.setClipChildren(false);
                        viewGroup.setClipToPadding(false);
                    }
                    db.a aVar = this.f23324f;
                    Rect rect = new Rect();
                    textView2.getDrawingRect(rect);
                    aVar.setBounds(rect);
                    aVar.j(textView2, null);
                    if (aVar.e() != null) {
                        aVar.e().setForeground(aVar);
                    } else {
                        textView2.getOverlay().add(aVar);
                    }
                    this.f23323e = textView2;
                }
                return;
            }
            a();
        }
    }

    public final void c(View view) {
        db.a aVar = this.f23324f;
        if (aVar != null && view == this.f23323e) {
            Rect rect = new Rect();
            view.getDrawingRect(rect);
            aVar.setBounds(rect);
            aVar.j(view, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void d() {
        boolean z5;
        f();
        f fVar = this.f23320b;
        if (fVar == null) {
            z5 = false;
        } else {
            TabLayout tabLayout = fVar.f23315c;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            int selectedTabPosition = tabLayout.getSelectedTabPosition();
            if (selectedTabPosition == -1 || selectedTabPosition != fVar.f23313a) {
                z5 = false;
            } else {
                z5 = true;
            }
        }
        setSelected(z5);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f23328j;
        if ((drawable == null || !drawable.isStateful()) ? false : this.f23328j.setState(drawableState)) {
            invalidate();
            this.f23329l.invalidate();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0042  */
    /* JADX WARN: Code duplicated, block: B:15:0x0068  */
    /* JADX WARN: Code duplicated, block: B:18:0x006d  */
    /* JADX WARN: Code duplicated, block: B:19:0x006f  */
    public final void e(Context context) {
        GradientDrawable gradientDrawable;
        Drawable rippleDrawable;
        GradientDrawable gradientDrawable2;
        boolean z5;
        GradientDrawable gradientDrawable3;
        TabLayout tabLayout = this.f23329l;
        int i11 = tabLayout.f9138u;
        GradientDrawable gradientDrawable4 = null;
        if (i11 != 0) {
            Drawable drawableA = n0.a(context, i11);
            this.f23328j = drawableA;
            if (drawableA != null && drawableA.isStateful()) {
                this.f23328j.setState(getDrawableState());
            }
            gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(0);
            rippleDrawable = gradientDrawable;
            if (tabLayout.f9130o != null) {
                gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(1.0E-5f);
                gradientDrawable2.setColor(-1);
                ColorStateList colorStateListA = ac.a.a(tabLayout.f9130o);
                z5 = tabLayout.I;
                if (z5) {
                    gradientDrawable3 = gradientDrawable;
                    gradientDrawable3 = null;
                }
                gradientDrawable3 = gradientDrawable;
                if (z5) {
                    gradientDrawable4 = gradientDrawable2;
                }
                rippleDrawable = new RippleDrawable(colorStateListA, gradientDrawable3, gradientDrawable4);
            }
            setBackground(rippleDrawable);
            tabLayout.invalidate();
        }
        this.f23328j = null;
        gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        rippleDrawable = gradientDrawable;
        if (tabLayout.f9130o != null) {
            gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(1.0E-5f);
            gradientDrawable2.setColor(-1);
            ColorStateList colorStateListA2 = ac.a.a(tabLayout.f9130o);
            z5 = tabLayout.I;
            if (z5) {
                gradientDrawable3 = gradientDrawable;
                gradientDrawable3 = null;
            }
            gradientDrawable3 = gradientDrawable;
            if (z5) {
                gradientDrawable4 = gradientDrawable2;
            }
            rippleDrawable = new RippleDrawable(colorStateListA2, gradientDrawable3, gradientDrawable4);
        }
        setBackground(rippleDrawable);
        tabLayout.invalidate();
    }

    public final void f() {
        int i11;
        ViewParent parent;
        f fVar = this.f23320b;
        View view = fVar != null ? fVar.f23314b : null;
        if (view != null) {
            ViewParent parent2 = view.getParent();
            if (parent2 != this) {
                if (parent2 != null) {
                    ((ViewGroup) parent2).removeView(view);
                }
                View view2 = this.f23325g;
                if (view2 != null && (parent = view2.getParent()) != null) {
                    ((ViewGroup) parent).removeView(this.f23325g);
                }
                addView(view);
            }
            this.f23325g = view;
            TextView textView = this.f23321c;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView = this.f23322d;
            if (imageView != null) {
                imageView.setVisibility(8);
                this.f23322d.setImageDrawable(null);
            }
            TextView textView2 = (TextView) view.findViewById(R.id.text1);
            this.f23326h = textView2;
            if (textView2 != null) {
                this.k = textView2.getMaxLines();
            }
            this.f23327i = (ImageView) view.findViewById(R.id.icon);
        } else {
            View view3 = this.f23325g;
            if (view3 != null) {
                removeView(view3);
                this.f23325g = null;
            }
            this.f23326h = null;
            this.f23327i = null;
        }
        if (this.f23325g == null) {
            if (this.f23322d == null) {
                ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(com.yygg.note.app.R.layout.design_layout_tab_icon, (ViewGroup) this, false);
                this.f23322d = imageView2;
                addView(imageView2, 0);
            }
            if (this.f23321c == null) {
                TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(com.yygg.note.app.R.layout.design_layout_tab_text, (ViewGroup) this, false);
                this.f23321c = textView3;
                addView(textView3);
                this.k = this.f23321c.getMaxLines();
            }
            TextView textView4 = this.f23321c;
            TabLayout tabLayout = this.f23329l;
            textView4.setTextAppearance(tabLayout.f9123j);
            if (!isSelected() || (i11 = tabLayout.f9124l) == -1) {
                this.f23321c.setTextAppearance(tabLayout.k);
            } else {
                this.f23321c.setTextAppearance(i11);
            }
            ColorStateList colorStateList = tabLayout.f9126m;
            if (colorStateList != null) {
                this.f23321c.setTextColor(colorStateList);
            }
            g(this.f23321c, this.f23322d, true);
            b();
            ImageView imageView3 = this.f23322d;
            if (imageView3 != null) {
                imageView3.addOnLayoutChangeListener(new g(this, imageView3));
            }
            TextView textView5 = this.f23321c;
            if (textView5 != null) {
                textView5.addOnLayoutChangeListener(new g(this, textView5));
            }
        } else {
            TextView textView6 = this.f23326h;
            if (textView6 != null || this.f23327i != null) {
                g(textView6, this.f23327i, false);
            }
        }
        if (fVar != null && !TextUtils.isEmpty(null)) {
            setContentDescription(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a3  */
    public final void g(TextView textView, ImageView imageView, boolean z5) {
        boolean z11;
        if (imageView != null) {
            imageView.setVisibility(8);
            imageView.setImageDrawable(null);
        }
        boolean zIsEmpty = TextUtils.isEmpty(null);
        if (textView != null) {
            if (zIsEmpty) {
                z11 = false;
            } else {
                this.f23320b.getClass();
                z11 = true;
            }
            textView.setText((CharSequence) null);
            textView.setVisibility(z11 ? 0 : 8);
            if (!zIsEmpty) {
                setVisibility(0);
            }
            if (!z5 && imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int iG = (z11 && imageView.getVisibility() == 0) ? (int) r.g(getContext(), 8) : 0;
                if (this.f23329l.E) {
                    if (iG != marginLayoutParams.getMarginEnd()) {
                        marginLayoutParams.setMarginEnd(iG);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (iG != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iG;
                    marginLayoutParams.setMarginEnd(0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            z2.a(this, null);
        }
        z11 = false;
        if (!z5) {
        }
        z2.a(this, null);
    }

    public int getContentHeight() {
        View[] viewArr = {this.f23321c, this.f23322d, this.f23325g};
        int iMax = 0;
        int iMin = 0;
        boolean z5 = false;
        for (int i11 = 0; i11 < 3; i11++) {
            View view = viewArr[i11];
            if (view != null && view.getVisibility() == 0) {
                iMin = z5 ? Math.min(iMin, view.getTop()) : view.getTop();
                iMax = z5 ? Math.max(iMax, view.getBottom()) : view.getBottom();
                z5 = true;
            }
        }
        return iMax - iMin;
    }

    public int getContentWidth() {
        View[] viewArr = {this.f23321c, this.f23322d, this.f23325g};
        int iMax = 0;
        int iMin = 0;
        boolean z5 = false;
        for (int i11 = 0; i11 < 3; i11++) {
            View view = viewArr[i11];
            if (view != null && view.getVisibility() == 0) {
                iMin = z5 ? Math.min(iMin, view.getLeft()) : view.getLeft();
                iMax = z5 ? Math.max(iMax, view.getRight()) : view.getRight();
                z5 = true;
            }
        }
        return iMax - iMin;
    }

    public f getTab() {
        return this.f23320b;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        db.a aVar = this.f23324f;
        if (aVar != null && aVar.isVisible()) {
            accessibilityNodeInfo.setContentDescription(this.f23324f.d());
        }
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) ki.d.j(isSelected(), 0, 1, this.f23320b.f23313a, 1).f26528a);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) w0.c.f43717e.f43727a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.yygg.note.app.R.string.item_view_role_description));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i11, int i12) {
        int size = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i11);
        TabLayout tabLayout = this.f23329l;
        int tabMaxWidth = tabLayout.getTabMaxWidth();
        if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
            i11 = View.MeasureSpec.makeMeasureSpec(tabLayout.f9139v, IntCompanionObject.MIN_VALUE);
        }
        super.onMeasure(i11, i12);
        if (this.f23321c != null) {
            float f10 = tabLayout.f9135r;
            if (isSelected() && tabLayout.f9124l != -1) {
                f10 = tabLayout.f9136s;
            }
            int i13 = this.k;
            ImageView imageView = this.f23322d;
            if (imageView == null || imageView.getVisibility() != 0) {
                TextView textView = this.f23321c;
                if (textView != null && textView.getLineCount() > 1) {
                    f10 = tabLayout.f9137t;
                }
            } else {
                i13 = 1;
            }
            float textSize = this.f23321c.getTextSize();
            int lineCount = this.f23321c.getLineCount();
            int maxLines = this.f23321c.getMaxLines();
            if (f10 != textSize || (maxLines >= 0 && i13 != maxLines)) {
                if (tabLayout.D == 1 && f10 > textSize && lineCount == 1) {
                    Layout layout = this.f23321c.getLayout();
                    if (layout != null) {
                        if ((f10 / layout.getPaint().getTextSize()) * layout.getLineWidth(0) > (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight()) {
                        }
                    }
                    return;
                }
                this.f23321c.setTextSize(0, f10);
                this.f23321c.setMaxLines(i13);
                super.onMeasure(i11, i12);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.View
    public final boolean performClick() {
        boolean zPerformClick = super.performClick();
        if (this.f23320b == null) {
            return zPerformClick;
        }
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        f fVar = this.f23320b;
        TabLayout tabLayout = fVar.f23315c;
        if (tabLayout == null) {
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }
        tabLayout.g(fVar, true);
        return true;
    }

    @Override // android.view.View
    public void setSelected(boolean z5) {
        isSelected();
        super.setSelected(z5);
        TextView textView = this.f23321c;
        if (textView != null) {
            textView.setSelected(z5);
        }
        ImageView imageView = this.f23322d;
        if (imageView != null) {
            imageView.setSelected(z5);
        }
        View view = this.f23325g;
        if (view != null) {
            view.setSelected(z5);
        }
    }

    public void setTab(f fVar) {
        if (fVar != this.f23320b) {
            this.f23320b = fVar;
            d();
        }
    }
}
