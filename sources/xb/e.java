package xb;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.common.api.internal.g0;
import com.google.android.material.internal.BaselineLayout;
import oa.ld;
import oa.ya;
import p.z2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class e extends FrameLayout implements h {
    public static final int[] I0 = {R.attr.state_checked};
    public static final v0.k J0;
    public static final d K0;
    public final TextView A;
    public int A0;
    public BaselineLayout B;
    public int B0;
    public int C;
    public int C0;
    public int D;
    public boolean D0;
    public int E;
    public boolean E0;
    public int F;
    public boolean F0;
    public int G;
    public boolean G0;
    public ColorStateList H;
    public Rect H0;
    public boolean I;
    public o.m J;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f45116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f45117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f45118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f45119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f45120f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f45121g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f45122h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f45123i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f45124j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f45125l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public ColorStateList f45126l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f45127m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public Drawable f45128m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f45129n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public Drawable f45130n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f45131o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public ValueAnimator f45132o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f45133p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public v0.k f45134p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final LinearLayout f45135q;
    public float q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final LinearLayout f45136r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean f45137r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final View f45138s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f45139s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final FrameLayout f45140t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f45141t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ImageView f45142u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f45143u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final BaselineLayout f45144v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f45145v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final TextView f45146w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f45147w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final TextView f45148x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f45149x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final BaselineLayout f45150y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public int f45151y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final TextView f45152z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public db.a f45153z0;

    static {
        int i11 = 21;
        J0 = new v0.k(i11);
        K0 = new d(i11);
    }

    public e(Context context) {
        super(context);
        this.f45116b = false;
        this.C = -1;
        this.D = 0;
        this.E = 0;
        this.F = 0;
        this.G = 0;
        this.I = false;
        this.f45134p0 = J0;
        this.q0 = 0.0f;
        this.f45137r0 = false;
        this.f45139s0 = 0;
        this.f45141t0 = 0;
        this.f45143u0 = -2;
        this.f45145v0 = 0;
        this.f45147w0 = false;
        this.f45149x0 = 0;
        this.f45151y0 = 0;
        this.B0 = 0;
        this.C0 = 49;
        this.D0 = false;
        this.E0 = false;
        this.F0 = false;
        this.G0 = false;
        this.H0 = new Rect();
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.f45135q = (LinearLayout) findViewById(com.yygg.note.app.R.id.navigation_bar_item_content_container);
        LinearLayout linearLayout = (LinearLayout) findViewById(com.yygg.note.app.R.id.navigation_bar_item_inner_content_container);
        this.f45136r = linearLayout;
        this.f45138s = findViewById(com.yygg.note.app.R.id.navigation_bar_item_active_indicator_view);
        this.f45140t = (FrameLayout) findViewById(com.yygg.note.app.R.id.navigation_bar_item_icon_container);
        this.f45142u = (ImageView) findViewById(com.yygg.note.app.R.id.navigation_bar_item_icon_view);
        BaselineLayout baselineLayout = (BaselineLayout) findViewById(com.yygg.note.app.R.id.navigation_bar_item_labels_group);
        this.f45144v = baselineLayout;
        TextView textView = (TextView) findViewById(com.yygg.note.app.R.id.navigation_bar_item_small_label_view);
        this.f45146w = textView;
        TextView textView2 = (TextView) findViewById(com.yygg.note.app.R.id.navigation_bar_item_large_label_view);
        this.f45148x = textView2;
        float dimension = getResources().getDimension(com.yygg.note.app.R.dimen.default_navigation_text_size);
        float dimension2 = getResources().getDimension(com.yygg.note.app.R.dimen.default_navigation_active_text_size);
        BaselineLayout baselineLayout2 = new BaselineLayout(getContext(), null, 0);
        baselineLayout2.f9035b = -1;
        this.f45150y = baselineLayout2;
        baselineLayout2.setVisibility(8);
        this.f45150y.setDuplicateParentStateEnabled(true);
        this.f45150y.setMeasurePaddingFromBaseline(this.F0);
        TextView textView3 = new TextView(getContext());
        this.f45152z = textView3;
        textView3.setMaxLines(1);
        TextView textView4 = this.f45152z;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView4.setEllipsize(truncateAt);
        this.f45152z.setDuplicateParentStateEnabled(true);
        this.f45152z.setIncludeFontPadding(false);
        this.f45152z.setGravity(16);
        this.f45152z.setTextSize(dimension);
        TextView textView5 = new TextView(getContext());
        this.A = textView5;
        textView5.setMaxLines(1);
        this.A.setEllipsize(truncateAt);
        this.A.setDuplicateParentStateEnabled(true);
        this.A.setVisibility(4);
        this.A.setIncludeFontPadding(false);
        this.A.setGravity(16);
        this.A.setTextSize(dimension2);
        this.f45150y.addView(this.f45152z);
        this.f45150y.addView(this.A);
        this.B = baselineLayout;
        setBackgroundResource(getItemBackgroundResId());
        this.f45119e = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.f45120f = baselineLayout.getPaddingBottom();
        this.f45121g = 0;
        this.f45122h = 0;
        textView.setImportantForAccessibility(2);
        textView2.setImportantForAccessibility(2);
        this.f45152z.setImportantForAccessibility(2);
        this.A.setImportantForAccessibility(2);
        setFocusable(true);
        b();
        this.f45145v0 = getResources().getDimensionPixelSize(com.yygg.note.app.R.dimen.m3_navigation_item_expanded_active_indicator_height_default);
        linearLayout.addOnLayoutChangeListener(new kb.a((gb.a) this, 5));
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i11 = 0;
        for (int i12 = 0; i12 < iIndexOfChild; i12++) {
            View childAt = viewGroup.getChildAt(i12);
            if ((childAt instanceof e) && childAt.getVisibility() == 0) {
                i11++;
            }
        }
        return i11;
    }

    private int getSuggestedIconWidth() {
        db.a aVar = this.f45153z0;
        int minimumWidth = aVar == null ? 0 : aVar.getMinimumWidth() - this.f45153z0.f16677f.f16710b.f16706x.intValue();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f45140t.getLayoutParams();
        return Math.max(minimumWidth, layoutParams.rightMargin) + this.f45142u.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.leftMargin);
    }

    public static void i(View view, int i11, int i12, int i13) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i11;
        layoutParams.bottomMargin = i12;
        layoutParams.gravity = i13;
        view.setLayoutParams(layoutParams);
    }

    private void setLabelPivots(TextView textView) {
        textView.setPivotX(textView.getWidth() / 2);
        textView.setPivotY(textView.getBaseline());
    }

    @Override // o.x
    public final void a(o.m mVar) {
        this.J = mVar;
        setCheckable(mVar.isCheckable());
        setChecked(mVar.isChecked());
        setEnabled(mVar.isEnabled());
        setIcon(mVar.getIcon());
        setTitle(mVar.f31203f);
        setId(mVar.f31199b);
        if (!TextUtils.isEmpty(mVar.f31214r)) {
            setContentDescription(mVar.f31214r);
        }
        z2.a(this, !TextUtils.isEmpty(mVar.f31215s) ? mVar.f31215s : mVar.f31203f);
        l();
        this.f45116b = true;
    }

    public final void b() {
        float textSize = this.f45146w.getTextSize();
        float textSize2 = this.f45148x.getTextSize();
        this.f45123i = textSize - textSize2;
        this.f45124j = (textSize2 * 1.0f) / textSize;
        this.k = (textSize * 1.0f) / textSize2;
        float textSize3 = this.f45152z.getTextSize();
        float textSize4 = this.A.getTextSize();
        this.f45125l = textSize3 - textSize4;
        this.f45127m = (textSize4 * 1.0f) / textSize3;
        this.f45129n = (textSize3 * 1.0f) / textSize4;
    }

    public final void c() {
        Drawable rippleDrawable = this.f45118d;
        RippleDrawable rippleDrawable2 = null;
        boolean z5 = true;
        if (this.f45117c != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.f45137r0 && getActiveIndicatorDrawable() != null && activeIndicatorDrawable != null) {
                rippleDrawable2 = new RippleDrawable(ac.a.c(this.f45117c), null, activeIndicatorDrawable);
                z5 = false;
            } else if (rippleDrawable == null) {
                rippleDrawable = new RippleDrawable(ac.a.a(this.f45117c), null, null);
            }
        }
        FrameLayout frameLayout = this.f45140t;
        frameLayout.setPadding(0, 0, 0, 0);
        frameLayout.setForeground(rippleDrawable2);
        setBackground(rippleDrawable);
        setDefaultFocusHighlightEnabled(z5);
    }

    public final void d(float f10, float f11) {
        v0.k kVar = this.f45134p0;
        kVar.getClass();
        float fA = bb.a.a(0.4f, 1.0f, f10);
        View view = this.f45138s;
        view.setScaleX(fA);
        view.setScaleY(kVar.a(f10));
        view.setAlpha(bb.a.b(0.0f, 1.0f, f11 == 0.0f ? 0.8f : 0.0f, f11 == 0.0f ? 1.0f : 0.2f, f10));
        this.q0 = f10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.f45137r0) {
            this.f45140t.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void e() {
        int i11 = 0;
        int i12 = this.f45142u.getLayoutParams().width > 0 ? this.f45122h : 0;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f45150y.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.rightMargin = getLayoutDirection() == 1 ? i12 : 0;
            if (getLayoutDirection() != 1) {
                i11 = i12;
            }
            layoutParams.leftMargin = i11;
        }
    }

    public final void f(TextView textView, TextView textView2, float f10, float f11) {
        i(this.f45135q, this.A0 == 0 ? (int) (this.f45119e + f11) : 0, 0, this.C0);
        int i11 = this.A0;
        i(this.f45136r, i11 == 0 ? 0 : this.H0.top, i11 == 0 ? 0 : this.H0.bottom, i11 == 0 ? 17 : 8388627);
        int i12 = this.f45120f;
        BaselineLayout baselineLayout = this.f45144v;
        baselineLayout.setPadding(baselineLayout.getPaddingLeft(), baselineLayout.getPaddingTop(), baselineLayout.getPaddingRight(), i12);
        this.B.setVisibility(0);
        textView.setScaleX(1.0f);
        textView.setScaleY(1.0f);
        textView.setVisibility(0);
        textView2.setScaleX(f10);
        textView2.setScaleY(f10);
        textView2.setVisibility(4);
    }

    public final void g() {
        int i11 = this.f45119e;
        i(this.f45135q, i11, i11, this.A0 == 0 ? 17 : this.C0);
        i(this.f45136r, 0, 0, 17);
        BaselineLayout baselineLayout = this.f45144v;
        baselineLayout.setPadding(baselineLayout.getPaddingLeft(), baselineLayout.getPaddingTop(), baselineLayout.getPaddingRight(), 0);
        this.B.setVisibility(8);
    }

    public Drawable getActiveIndicatorDrawable() {
        return this.f45138s.getBackground();
    }

    public db.a getBadge() {
        return this.f45153z0;
    }

    public BaselineLayout getExpandedLabelGroup() {
        return this.f45150y;
    }

    public int getItemBackgroundResId() {
        return com.yygg.note.app.R.drawable.mtrl_navigation_bar_item_background;
    }

    @Override // o.x
    public o.m getItemData() {
        return this.J;
    }

    public int getItemDefaultMarginResId() {
        return com.yygg.note.app.R.dimen.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.C;
    }

    public BaselineLayout getLabelGroup() {
        return this.f45144v;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        LinearLayout linearLayout = this.f45135q;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        return linearLayout.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        if (this.A0 == 1) {
            LinearLayout linearLayout = this.f45136r;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            return linearLayout.getMeasuredWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
        }
        BaselineLayout baselineLayout = this.f45144v;
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) baselineLayout.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), baselineLayout.getMeasuredWidth() + layoutParams2.leftMargin + layoutParams2.rightMargin);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0077  */
    public final void h(TextView textView, int i11) {
        int iRound;
        if (this.G0) {
            textView.setTextAppearance(i11);
            return;
        }
        textView.setTextAppearance(i11);
        Context context = textView.getContext();
        if (i11 != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i11, i.a.f22663x);
            TypedValue typedValue = new TypedValue();
            boolean value = typedArrayObtainStyledAttributes.getValue(0, typedValue);
            typedArrayObtainStyledAttributes.recycle();
            if (value) {
                iRound = typedValue.getComplexUnit() == 2 ? Math.round(TypedValue.complexToFloat(typedValue.data) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
            }
            if (iRound != 0) {
                textView.setTextSize(0, iRound);
            }
        }
        iRound = 0;
        if (iRound != 0) {
            textView.setTextSize(0, iRound);
        }
    }

    public final void j(int i11) {
        if (i11 > 0 || getVisibility() != 0) {
            int iMin = Math.min(this.f45139s0, i11 - (this.f45149x0 * 2));
            int iMax = this.f45141t0;
            if (this.A0 == 1) {
                int measuredWidth = i11 - (this.f45151y0 * 2);
                int i12 = this.f45143u0;
                if (i12 != -1) {
                    measuredWidth = i12 == -2 ? this.f45135q.getMeasuredWidth() : Math.min(i12, measuredWidth);
                }
                iMin = measuredWidth;
                iMax = Math.max(this.f45145v0, this.f45136r.getMeasuredHeight());
            }
            View view = this.f45138s;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            if (this.f45147w0 && this.f45131o == 2) {
                iMax = iMin;
            }
            layoutParams.height = iMax;
            layoutParams.width = Math.max(0, iMin);
            view.setLayoutParams(layoutParams);
        }
    }

    public final void k(TextView textView, int i11) {
        if (textView == null) {
            return;
        }
        h(textView, i11);
        b();
        textView.setMinimumHeight(ld.e(textView.getContext(), i11));
        ColorStateList colorStateList = this.H;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
        TextView textView2 = this.f45148x;
        textView2.setTypeface(textView2.getTypeface(), this.I ? 1 : 0);
        TextView textView3 = this.A;
        textView3.setTypeface(textView3.getTypeface(), this.I ? 1 : 0);
    }

    public final void l() {
        o.m mVar = this.J;
        if (mVar != null) {
            setVisibility((!mVar.isVisible() || (!this.D0 && this.E0)) ? 8 : 0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i11) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i11 + 1);
        o.m mVar = this.J;
        if (mVar != null && mVar.isCheckable() && this.J.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, I0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        db.a aVar = this.f45153z0;
        if (aVar != null && aVar.isVisible()) {
            o.m mVar = this.J;
            CharSequence charSequence = mVar.f31203f;
            if (!TextUtils.isEmpty(mVar.f31214r)) {
                charSequence = this.J.f31214r;
            }
            accessibilityNodeInfo.setContentDescription(((Object) charSequence) + ", " + ((Object) this.f45153z0.d()));
        }
        accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) ki.d.j(isSelected(), 0, 1, getItemVisiblePosition(), 1).f26528a);
        if (isSelected()) {
            accessibilityNodeInfo.setClickable(false);
            accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) w0.c.f43717e.f43727a);
        }
        accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.yygg.note.app.R.string.item_view_role_description));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i11, int i12, int i13, int i14) {
        super.onSizeChanged(i11, i12, i13, i14);
        post(new g0(i11, 8, this));
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        this.f45138s.setBackground(drawable);
        c();
    }

    public void setActiveIndicatorEnabled(boolean z5) {
        this.f45137r0 = z5;
        c();
        this.f45138s.setVisibility(z5 ? 0 : 8);
        requestLayout();
    }

    public void setActiveIndicatorExpandedHeight(int i11) {
        this.f45145v0 = i11;
        j(getWidth());
    }

    public void setActiveIndicatorExpandedMarginHorizontal(int i11) {
        this.f45151y0 = i11;
        if (this.A0 == 1) {
            setPadding(i11, 0, i11, 0);
        }
        j(getWidth());
    }

    public void setActiveIndicatorExpandedPadding(Rect rect) {
        this.H0 = rect;
    }

    public void setActiveIndicatorExpandedWidth(int i11) {
        this.f45143u0 = i11;
        j(getWidth());
    }

    public void setActiveIndicatorHeight(int i11) {
        this.f45141t0 = i11;
        j(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i11) {
        if (this.f45121g != i11) {
            this.f45121g = i11;
            ((LinearLayout.LayoutParams) this.f45144v.getLayoutParams()).topMargin = i11;
            if (this.f45150y.getLayoutParams() != null) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f45150y.getLayoutParams();
                layoutParams.rightMargin = getLayoutDirection() == 1 ? i11 : 0;
                if (getLayoutDirection() == 1) {
                    i11 = 0;
                }
                layoutParams.leftMargin = i11;
                requestLayout();
            }
        }
    }

    public void setActiveIndicatorMarginHorizontal(int i11) {
        this.f45149x0 = i11;
        j(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z5) {
        this.f45147w0 = z5;
    }

    public void setActiveIndicatorWidth(int i11) {
        this.f45139s0 = i11;
        j(getWidth());
    }

    public void setBadge(db.a aVar) {
        db.a aVar2 = this.f45153z0;
        if (aVar2 == aVar) {
            return;
        }
        ImageView imageView = this.f45142u;
        if (aVar2 != null && imageView != null && aVar2 != null) {
            setClipChildren(true);
            setClipToPadding(true);
            db.a aVar3 = this.f45153z0;
            if (aVar3 != null) {
                if (aVar3.e() != null) {
                    aVar3.e().setForeground(null);
                } else {
                    imageView.getOverlay().remove(aVar3);
                }
            }
            this.f45153z0 = null;
        }
        this.f45153z0 = aVar;
        int i11 = this.B0;
        db.c cVar = aVar.f16677f;
        if (cVar.f16719l != i11) {
            cVar.f16719l = i11;
            aVar.k();
        }
        if (imageView != null && this.f45153z0 != null) {
            setClipChildren(false);
            setClipToPadding(false);
            db.a aVar4 = this.f45153z0;
            Rect rect = new Rect();
            imageView.getDrawingRect(rect);
            aVar4.setBounds(rect);
            aVar4.j(imageView, null);
            if (aVar4.e() != null) {
                aVar4.e().setForeground(aVar4);
                return;
            }
            imageView.getOverlay().add(aVar4);
        }
    }

    public void setCheckable(boolean z5) {
        refreshDrawableState();
    }

    public void setChecked(boolean z5) {
        TextView textView = this.f45148x;
        setLabelPivots(textView);
        TextView textView2 = this.f45146w;
        setLabelPivots(textView2);
        TextView textView3 = this.A;
        setLabelPivots(textView3);
        TextView textView4 = this.f45152z;
        setLabelPivots(textView4);
        float f10 = z5 ? 1.0f : 0.0f;
        if (this.f45137r0 && this.f45116b && isAttachedToWindow()) {
            ValueAnimator valueAnimator = this.f45132o0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f45132o0 = null;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.q0, f10);
            this.f45132o0 = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new c(this, f10));
            this.f45132o0.setInterpolator(ya.d(getContext(), com.yygg.note.app.R.attr.motionEasingEmphasizedInterpolator, bb.a.f2598b));
            this.f45132o0.setDuration(ya.c(getContext(), com.yygg.note.app.R.attr.motionDurationLong2, getResources().getInteger(com.yygg.note.app.R.integer.material_motion_duration_long_1)));
            this.f45132o0.start();
        } else {
            d(f10, f10);
        }
        float f11 = this.f45123i;
        float f12 = this.f45124j;
        float f13 = this.k;
        if (this.A0 == 1) {
            f11 = this.f45125l;
            f12 = this.f45127m;
            f13 = this.f45129n;
            textView = textView3;
            textView2 = textView4;
        }
        int i11 = this.f45131o;
        if (i11 != -1) {
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        g();
                    }
                } else if (z5) {
                    f(textView, textView2, f12, f11);
                } else {
                    f(textView2, textView, f13, 0.0f);
                }
            } else if (z5) {
                f(textView, textView2, f12, 0.0f);
            } else {
                g();
            }
        } else if (this.f45133p) {
            if (z5) {
                f(textView, textView2, f12, 0.0f);
            } else {
                g();
            }
        } else if (z5) {
            f(textView, textView2, f12, f11);
        } else {
            f(textView2, textView, f13, 0.0f);
        }
        refreshDrawableState();
        setSelected(z5);
    }

    @Override // android.view.View
    public void setEnabled(boolean z5) {
        super.setEnabled(z5);
        this.f45146w.setEnabled(z5);
        this.f45148x.setEnabled(z5);
        this.f45152z.setEnabled(z5);
        this.A.setEnabled(z5);
        this.f45142u.setEnabled(z5);
    }

    @Override // xb.h
    public void setExpanded(boolean z5) {
        this.D0 = z5;
        l();
    }

    public void setHorizontalTextAppearanceActive(int i11) {
        this.F = i11;
        if (i11 == 0) {
            i11 = this.D;
        }
        k(this.A, i11);
    }

    public void setHorizontalTextAppearanceInactive(int i11) {
        this.G = i11;
        if (i11 == 0) {
            i11 = this.E;
        }
        TextView textView = this.f45152z;
        if (textView == null) {
            return;
        }
        h(textView, i11);
        b();
        textView.setMinimumHeight(ld.e(textView.getContext(), i11));
        ColorStateList colorStateList = this.H;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.f45128m0) {
            return;
        }
        this.f45128m0 = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = drawable.mutate();
            this.f45130n0 = drawable;
            ColorStateList colorStateList = this.f45126l0;
            if (colorStateList != null) {
                drawable.setTintList(colorStateList);
            }
        }
        this.f45142u.setImageDrawable(drawable);
    }

    public void setIconLabelHorizontalSpacing(int i11) {
        if (this.f45122h != i11) {
            this.f45122h = i11;
            e();
            requestLayout();
        }
    }

    public void setIconSize(int i11) {
        ImageView imageView = this.f45142u;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.width = i11;
        layoutParams.height = i11;
        imageView.setLayoutParams(layoutParams);
        e();
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.f45126l0 = colorStateList;
        if (this.J != null && (drawable = this.f45130n0) != null) {
            drawable.setTintList(colorStateList);
            this.f45130n0.invalidateSelf();
        }
    }

    public void setItemBackground(int i11) {
        setItemBackground(i11 == 0 ? null : getContext().getDrawable(i11));
    }

    public void setItemGravity(int i11) {
        this.C0 = i11;
        requestLayout();
    }

    public void setItemIconGravity(int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        if (this.A0 != i11) {
            this.A0 = i11;
            this.B0 = 0;
            BaselineLayout baselineLayout = this.f45144v;
            this.B = baselineLayout;
            LinearLayout linearLayout = this.f45136r;
            int i18 = 8;
            if (i11 == 1) {
                if (this.f45150y.getParent() == null) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 17;
                    linearLayout.addView(this.f45150y, layoutParams);
                    e();
                }
                Rect rect = this.H0;
                int i19 = rect.left;
                int i21 = rect.right;
                int i22 = rect.top;
                i12 = rect.bottom;
                this.B0 = 1;
                int i23 = this.f45151y0;
                this.B = this.f45150y;
                i16 = i22;
                i15 = i21;
                i14 = i19;
                i13 = i23;
                i17 = 0;
            } else {
                i12 = 0;
                i13 = 0;
                i14 = 0;
                i15 = 0;
                i16 = 0;
                i17 = 8;
                i18 = 0;
            }
            baselineLayout.setVisibility(i18);
            this.f45150y.setVisibility(i17);
            ((FrameLayout.LayoutParams) this.f45135q.getLayoutParams()).gravity = this.C0;
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
            layoutParams2.leftMargin = i14;
            layoutParams2.rightMargin = i15;
            layoutParams2.topMargin = i16;
            layoutParams2.bottomMargin = i12;
            setPadding(i13, 0, i13, 0);
            j(getWidth());
            c();
        }
    }

    public void setItemPaddingBottom(int i11) {
        if (this.f45120f != i11) {
            this.f45120f = i11;
            o.m mVar = this.J;
            if (mVar != null) {
                setChecked(mVar.isChecked());
            }
        }
    }

    public void setItemPaddingTop(int i11) {
        if (this.f45119e != i11) {
            this.f45119e = i11;
            o.m mVar = this.J;
            if (mVar != null) {
                setChecked(mVar.isChecked());
            }
        }
    }

    public void setItemPosition(int i11) {
        this.C = i11;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.f45117c = colorStateList;
        c();
    }

    public void setLabelFontScalingEnabled(boolean z5) {
        this.G0 = z5;
        setTextAppearanceActive(this.D);
        setTextAppearanceInactive(this.E);
        setHorizontalTextAppearanceActive(this.F);
        setHorizontalTextAppearanceInactive(this.G);
    }

    public void setLabelMaxLines(int i11) {
        TextView textView = this.f45146w;
        textView.setMaxLines(i11);
        TextView textView2 = this.f45148x;
        textView2.setMaxLines(i11);
        this.f45152z.setMaxLines(i11);
        this.A.setMaxLines(i11);
        if (Build.VERSION.SDK_INT > 34) {
            textView.setGravity(17);
            textView2.setGravity(17);
        } else if (i11 > 1) {
            textView.setEllipsize(null);
            textView2.setEllipsize(null);
            textView.setGravity(17);
            textView2.setGravity(17);
        } else {
            textView.setGravity(16);
            textView2.setGravity(16);
        }
        requestLayout();
    }

    public void setLabelVisibilityMode(int i11) {
        if (this.f45131o != i11) {
            this.f45131o = i11;
            if (this.f45147w0 && i11 == 2) {
                this.f45134p0 = K0;
            } else {
                this.f45134p0 = J0;
            }
            j(getWidth());
            o.m mVar = this.J;
            if (mVar != null) {
                setChecked(mVar.isChecked());
            }
        }
    }

    public void setMeasureBottomPaddingFromLabelBaseline(boolean z5) {
        this.F0 = z5;
        this.f45144v.setMeasurePaddingFromBaseline(z5);
        this.f45146w.setIncludeFontPadding(z5);
        this.f45148x.setIncludeFontPadding(z5);
        this.f45150y.setMeasurePaddingFromBaseline(z5);
        this.f45152z.setIncludeFontPadding(z5);
        this.A.setIncludeFontPadding(z5);
        requestLayout();
    }

    @Override // xb.h
    public void setOnlyShowWhenExpanded(boolean z5) {
        this.E0 = z5;
        l();
    }

    public void setShifting(boolean z5) {
        if (this.f45133p != z5) {
            this.f45133p = z5;
            o.m mVar = this.J;
            if (mVar != null) {
                setChecked(mVar.isChecked());
            }
        }
    }

    public void setTextAppearanceActive(int i11) {
        this.D = i11;
        k(this.f45148x, i11);
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z5) {
        this.I = z5;
        setTextAppearanceActive(this.D);
        setHorizontalTextAppearanceActive(this.F);
        TextView textView = this.f45148x;
        textView.setTypeface(textView.getTypeface(), this.I ? 1 : 0);
        TextView textView2 = this.A;
        textView2.setTypeface(textView2.getTypeface(), this.I ? 1 : 0);
    }

    public void setTextAppearanceInactive(int i11) {
        this.E = i11;
        TextView textView = this.f45146w;
        if (textView == null) {
            return;
        }
        h(textView, i11);
        b();
        textView.setMinimumHeight(ld.e(textView.getContext(), i11));
        ColorStateList colorStateList = this.H;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.H = colorStateList;
        if (colorStateList != null) {
            this.f45146w.setTextColor(colorStateList);
            this.f45148x.setTextColor(colorStateList);
            this.f45152z.setTextColor(colorStateList);
            this.A.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.f45146w.setText(charSequence);
        this.f45148x.setText(charSequence);
        this.f45152z.setText(charSequence);
        this.A.setText(charSequence);
        o.m mVar = this.J;
        if (mVar == null || TextUtils.isEmpty(mVar.f31214r)) {
            setContentDescription(charSequence);
        }
        o.m mVar2 = this.J;
        if (mVar2 != null && !TextUtils.isEmpty(mVar2.f31215s)) {
            charSequence = this.J.f31215s;
        }
        z2.a(this, charSequence);
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.f45118d = drawable;
        c();
    }
}
