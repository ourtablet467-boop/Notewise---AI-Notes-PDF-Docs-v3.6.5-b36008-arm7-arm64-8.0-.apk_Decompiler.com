package fc;

import ae.q;
import am.m;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import bc.p;
import com.google.android.gms.common.api.internal.g0;
import com.google.android.gms.internal.mlkit_vision_digital_ink.bw;
import com.google.android.material.slider.Slider;
import com.huawei.hms.network.embedded.n3;
import com.yygg.note.app.R;
import com.yygg.note.app.note.toolbox.tooldetails.view.OpacitySliderView;
import dc.j;
import dw.b0;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;
import na.jf;
import na.nc;
import oa.kd;
import oa.ld;
import oa.ya;
import ub.o;
import ub.r;
import v0.q0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class e extends View {

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public static final /* synthetic */ int f19176u1 = 0;
    public int A;
    public ColorStateList A0;
    public final int B;
    public int B0;
    public int C;
    public final int C0;
    public int D;
    public final int D0;
    public int E;
    public float E0;
    public int F;
    public float F0;
    public int G;
    public MotionEvent G0;
    public int H;
    public f H0;
    public int I;
    public boolean I0;
    public int J;
    public float J0;
    public float K0;
    public ArrayList L0;
    public int M0;
    public int N0;
    public float O0;
    public float[] P0;
    public int Q0;
    public int R0;
    public int S0;
    public int T0;
    public boolean U0;
    public boolean V0;
    public ColorStateList W0;
    public ColorStateList X0;
    public ColorStateList Y0;
    public ColorStateList Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public ColorStateList f19177a1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f19178b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public final Path f19179b1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f19180c;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public final RectF f19181c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f19182d;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public final RectF f19183d1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f19184e;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public final RectF f19185e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f19186f;
    public final RectF f1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f19187g;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public final Rect f19188g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f19189h;
    public final RectF h1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f19190i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public final Rect f19191i1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AccessibilityManager f19192j;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public final Matrix f19193j1;
    public g0 k;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public final j f19194k1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f19195l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f19196l0;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public Drawable f19197l1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f19198m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f19199m0;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public List f19200m1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f19201n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f19202n0;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public float f19203n1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final ArrayList f19204o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f19205o0;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public int f19206o1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f19207p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f19208p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public final int f19209p1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ValueAnimator f19210q;
    public boolean q0;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public final b f19211q1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ValueAnimator f19212r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public Drawable f19213r0;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public final b0 f19214r1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f19215s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f19216s0;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public final q f19217s1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f19218t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public Drawable f19219t0;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public boolean f19220t1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f19221u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f19222u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f19223v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public ColorStateList f19224v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f19225w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public Drawable f19226w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f19227x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public boolean f19228x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f19229y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public Drawable f19230y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f19231z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public boolean f19232z0;

    /* JADX WARN: Type inference failed for: r1v11, types: [fc.b] */
    public e(Context context, AttributeSet attributeSet) {
        super(kc.a.a(context, attributeSet, R.attr.sliderStyle, R.style.Widget_MaterialComponents_Slider), attributeSet, R.attr.sliderStyle);
        this.f19198m = new ArrayList();
        this.f19201n = new ArrayList();
        this.f19204o = new ArrayList();
        this.f19207p = false;
        this.f19196l0 = -1;
        this.f19199m0 = -1;
        this.q0 = false;
        this.f19216s0 = false;
        this.f19222u0 = false;
        this.f19228x0 = false;
        this.f19232z0 = false;
        this.I0 = false;
        this.L0 = new ArrayList();
        this.M0 = -1;
        this.N0 = -1;
        this.O0 = 0.0f;
        this.U0 = false;
        this.f19179b1 = new Path();
        this.f19181c1 = new RectF();
        this.f19183d1 = new RectF();
        this.f19185e1 = new RectF();
        this.f1 = new RectF();
        this.f19188g1 = new Rect();
        this.h1 = new RectF();
        this.f19191i1 = new Rect();
        this.f19193j1 = new Matrix();
        j jVar = new j();
        this.f19194k1 = jVar;
        this.f19200m1 = Collections.EMPTY_LIST;
        this.f19206o1 = 0;
        final Slider slider = (Slider) this;
        this.f19211q1 = new ViewTreeObserver.OnScrollChangedListener() { // from class: fc.b
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                slider.E();
            }
        };
        this.f19214r1 = new b0(slider, 1);
        this.f19217s1 = new q(slider, 26);
        Context context2 = getContext();
        this.f19220t1 = isShown();
        this.f19178b = new Paint();
        this.f19180c = new Paint();
        Paint paint = new Paint(1);
        this.f19182d = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint2 = new Paint(1);
        this.f19184e = paint2;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.f19186f = paint3;
        Paint.Style style2 = Paint.Style.STROKE;
        paint3.setStyle(style2);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        Paint paint4 = new Paint();
        this.f19187g = paint4;
        paint4.setStyle(style2);
        paint4.setStrokeCap(cap);
        Paint paint5 = new Paint();
        this.f19189h = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        Resources resources = context2.getResources();
        this.B = resources.getDimensionPixelSize(R.dimen.mtrl_slider_widget_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_slider_track_side_padding);
        this.f19218t = dimensionPixelOffset;
        this.F = dimensionPixelOffset;
        this.f19221u = resources.getDimensionPixelSize(R.dimen.mtrl_slider_thumb_radius);
        this.f19223v = resources.getDimensionPixelSize(R.dimen.mtrl_slider_track_height);
        this.f19225w = resources.getDimensionPixelSize(R.dimen.mtrl_slider_tick_radius);
        this.f19227x = resources.getDimensionPixelSize(R.dimen.mtrl_slider_tick_radius);
        this.f19229y = resources.getDimensionPixelSize(R.dimen.mtrl_slider_tick_min_spacing);
        this.D0 = resources.getDimensionPixelSize(R.dimen.mtrl_slider_label_padding);
        this.C0 = resources.getDimensionPixelOffset(R.dimen.m3_slider_track_icon_padding);
        r.c(context2, attributeSet, R.attr.sliderStyle, R.style.Widget_MaterialComponents_Slider);
        int[] iArr = ab.a.T;
        r.d(context2, attributeSet, iArr, R.attr.sliderStyle, R.style.Widget_MaterialComponents_Slider, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, R.attr.sliderStyle, R.style.Widget_MaterialComponents_Slider);
        setOrientation(typedArrayObtainStyledAttributes.getInt(2, 0));
        this.f19195l = typedArrayObtainStyledAttributes.getResourceId(10, R.style.Widget_MaterialComponents_Tooltip);
        this.J0 = typedArrayObtainStyledAttributes.getFloat(4, 0.0f);
        this.K0 = typedArrayObtainStyledAttributes.getFloat(5, 1.0f);
        setValues(Float.valueOf(this.J0));
        setCentered(typedArrayObtainStyledAttributes.getBoolean(6, false));
        this.O0 = typedArrayObtainStyledAttributes.getFloat(3, 0.0f);
        this.f19231z = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(11, kd.c(context2)));
        int i11 = 27;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(27);
        int i12 = zHasValue ? 27 : 29;
        if (!zHasValue) {
            i11 = 28;
        }
        ColorStateList colorStateListA = ld.a(context2, typedArrayObtainStyledAttributes, i12);
        if (colorStateListA == null) {
            colorStateListA = j0.b.c(context2, R.color.material_slider_inactive_track_color);
        }
        setTrackInactiveTintList(colorStateListA);
        ColorStateList colorStateListA2 = ld.a(context2, typedArrayObtainStyledAttributes, i11);
        if (colorStateListA2 == null) {
            colorStateListA2 = j0.b.c(context2, R.color.material_slider_active_track_color);
        }
        setTrackActiveTintList(colorStateListA2);
        jVar.q(ld.a(context2, typedArrayObtainStyledAttributes, 12));
        if (typedArrayObtainStyledAttributes.hasValue(16)) {
            setThumbStrokeColor(ld.a(context2, typedArrayObtainStyledAttributes, 16));
        }
        setThumbStrokeWidth(typedArrayObtainStyledAttributes.getDimension(17, 0.0f));
        ColorStateList colorStateListA3 = ld.a(context2, typedArrayObtainStyledAttributes, 7);
        if (colorStateListA3 == null) {
            colorStateListA3 = j0.b.c(context2, R.color.material_slider_halo_color);
        }
        setHaloTintList(colorStateListA3);
        this.Q0 = typedArrayObtainStyledAttributes.hasValue(25) ? typedArrayObtainStyledAttributes.getInt(25, -1) : typedArrayObtainStyledAttributes.getBoolean(26, true) ? 0 : 2;
        int i13 = 20;
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(20);
        int i14 = zHasValue2 ? 20 : 22;
        if (!zHasValue2) {
            i13 = 21;
        }
        ColorStateList colorStateListA4 = ld.a(context2, typedArrayObtainStyledAttributes, i14);
        if (colorStateListA4 == null) {
            colorStateListA4 = j0.b.c(context2, R.color.material_slider_inactive_tick_marks_color);
        }
        setTickInactiveTintList(colorStateListA4);
        ColorStateList colorStateListA5 = ld.a(context2, typedArrayObtainStyledAttributes, i13);
        if (colorStateListA5 == null) {
            colorStateListA5 = j0.b.c(context2, R.color.material_slider_active_tick_marks_color);
        }
        setTickActiveTintList(colorStateListA5);
        setThumbTrackGapSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(18, 0));
        setTrackStopIndicatorSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(40, 0));
        setTrackCornerSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(30, -1));
        setTrackInsideCornerSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(39, 0));
        setTrackIconActiveStart(ld.d(context2, typedArrayObtainStyledAttributes, 34));
        setTrackIconActiveEnd(ld.d(context2, typedArrayObtainStyledAttributes, 33));
        setTrackIconActiveColor(ld.a(context2, typedArrayObtainStyledAttributes, 32));
        setTrackIconInactiveStart(ld.d(context2, typedArrayObtainStyledAttributes, 37));
        setTrackIconInactiveEnd(ld.d(context2, typedArrayObtainStyledAttributes, 36));
        setTrackIconInactiveColor(ld.a(context2, typedArrayObtainStyledAttributes, 35));
        setTrackIconSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(38, 0));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(15, 0) * 2;
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(19, dimensionPixelSize);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(14, dimensionPixelSize);
        setThumbWidth(dimensionPixelSize2);
        setThumbHeight(dimensionPixelSize3);
        setHaloRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0));
        setThumbElevation(typedArrayObtainStyledAttributes.getDimension(13, 0.0f));
        setTrackHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(31, 0));
        setTickActiveRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(23, this.f19202n0 / 2));
        setTickInactiveRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(24, this.f19202n0 / 2));
        setLabelBehavior(typedArrayObtainStyledAttributes.getInt(9, 0));
        if (!typedArrayObtainStyledAttributes.getBoolean(0, true)) {
            setEnabled(false);
        }
        typedArrayObtainStyledAttributes.recycle();
        setFocusable(true);
        setClickable(true);
        jVar.t();
        this.f19215s = ViewConfiguration.get(context2).getScaledTouchSlop();
        c cVar = new c(slider);
        this.f19190i = cVar;
        q0.m(this, cVar);
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.f19192j = accessibilityManager;
        if (Build.VERSION.SDK_INT >= 29) {
            this.f19209p1 = accessibilityManager.getRecommendedTimeoutMillis(10000, 6);
        } else {
            this.f19209p1 = n3.PING_TYPE_LOWER_CONSUMPTION_TIME;
        }
    }

    public final boolean A(int i11, float f10) {
        this.N0 = i11;
        int i12 = 0;
        if (Math.abs(f10 - ((Float) this.L0.get(i11)).floatValue()) < 1.0E-4d) {
            return false;
        }
        float minSeparation = getMinSeparation();
        if (this.f19206o1 == 0) {
            if (minSeparation == 0.0f) {
                minSeparation = 0.0f;
            } else {
                float f11 = (minSeparation - this.F) / this.T0;
                float f12 = this.J0;
                minSeparation = k2.a.S(f12, this.K0, f11, f12);
            }
        }
        if (s() || t()) {
            minSeparation = -minSeparation;
        }
        int i13 = i11 + 1;
        int i14 = i11 - 1;
        this.L0.set(i11, Float.valueOf(jf.a(f10, i14 < 0 ? this.J0 : minSeparation + ((Float) this.L0.get(i14)).floatValue(), i13 >= this.L0.size() ? this.K0 : ((Float) this.L0.get(i13)).floatValue() - minSeparation)));
        ArrayList arrayList = this.f19201n;
        int size = arrayList.size();
        while (i12 < size) {
            Object obj = arrayList.get(i12);
            i12++;
            g gVar = (g) obj;
            float fFloatValue = ((Float) this.L0.get(i11)).floatValue();
            gVar.getClass();
            gVar.a(fFloatValue, true);
        }
        AccessibilityManager accessibilityManager = this.f19192j;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            Runnable runnable = this.k;
            if (runnable == null) {
                this.k = new g0(this);
            } else {
                removeCallbacks(runnable);
            }
            g0 g0Var = this.k;
            g0Var.f4774c = i11;
            postDelayed(g0Var, 200L);
        }
        return true;
    }

    public final void B() {
        double dRound;
        float f10 = this.f19203n1;
        float f11 = this.O0;
        if (f11 > 0.0f) {
            int i11 = (int) ((this.K0 - this.J0) / f11);
            dRound = ((double) Math.round(f10 * i11)) / ((double) i11);
        } else {
            dRound = f10;
        }
        if (s() || t()) {
            dRound = 1.0d - dRound;
        }
        float f12 = this.K0;
        float f13 = this.J0;
        A(this.M0, (float) ((dRound * ((double) (f12 - f13))) + ((double) f13)));
    }

    public final void C(int i11, Rect rect) {
        int iW = this.F + ((int) (w(getValues().get(i11).floatValue()) * this.T0));
        int iD = d();
        int iMax = Math.max(this.G / 2, this.f19231z / 2);
        int iMax2 = Math.max(this.H / 2, this.f19231z / 2);
        RectF rectF = new RectF(iW - iMax, iD - iMax2, iW + iMax, iD + iMax2);
        if (t()) {
            this.f19193j1.mapRect(rectF);
        }
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    public final void D() {
        if ((getBackground() instanceof RippleDrawable) && getMeasuredWidth() > 0) {
            Drawable background = getBackground();
            if (background instanceof RippleDrawable) {
                float fW = (w(((Float) this.L0.get(this.N0)).floatValue()) * this.T0) + this.F;
                int iD = d();
                int i11 = this.I;
                float f10 = i11;
                float[] fArr = {fW - f10, iD - i11, fW + f10, iD + i11};
                if (t()) {
                    this.f19193j1.mapPoints(fArr);
                }
                background.setHotspotBounds((int) fArr[0], (int) fArr[1], (int) fArr[2], (int) fArr[3]);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void E() {
        float f10;
        boolean zT = t();
        boolean zS = s();
        float f11 = 0.5f;
        if (zT && zS) {
            f10 = 0.5f;
            f11 = -0.2f;
        } else {
            f10 = 1.2f;
            if (zT) {
                f11 = 1.2f;
                f10 = 0.5f;
            }
        }
        ArrayList arrayList = this.f19198m;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            lc.a aVar = (lc.a) obj;
            aVar.f27636v0 = f11;
            aVar.f27637w0 = f10;
            aVar.invalidateSelf();
        }
        int i12 = this.D;
        if (i12 == 0 || i12 == 1) {
            if (this.M0 == -1 || !isEnabled()) {
                l();
                return;
            } else {
                k();
                return;
            }
        }
        if (i12 == 2) {
            l();
            return;
        }
        if (i12 != 3) {
            throw new IllegalArgumentException("Unexpected labelBehavior: " + this.D);
        }
        if (isEnabled()) {
            Rect rect = new Rect();
            r.i(this).getHitRect(rect);
            if (getLocalVisibleRect(rect) && this.f19220t1) {
                k();
                return;
            }
        }
        l();
    }

    public final void F() {
        int i11 = this.J;
        if (i11 > 0) {
            int i12 = this.G;
            this.f19196l0 = i12;
            this.f19199m0 = i11;
            int iRound = Math.round(i12 * 0.5f);
            int i13 = this.G - iRound;
            setThumbWidth(iRound);
            setThumbTrackGapSize(this.J - (i13 / 2));
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void G() {
        O();
        float f10 = this.O0;
        int iMin = 0;
        if (f10 <= 0.0f) {
            H(0);
            return;
        }
        int i11 = this.Q0;
        if (i11 != 0) {
            if (i11 == 1) {
                int i12 = (int) (((this.K0 - this.J0) / f10) + 1.0f);
                if (i12 <= (this.T0 / this.f19229y) + 1) {
                    iMin = i12;
                }
            } else if (i11 != 2) {
                throw new IllegalStateException("Unexpected tickVisibilityMode: " + this.Q0);
            }
            H(iMin);
        }
        iMin = Math.min((int) (((this.K0 - this.J0) / f10) + 1.0f), (this.T0 / this.f19229y) + 1);
        H(iMin);
    }

    public final void H(int i11) {
        if (i11 == 0) {
            this.P0 = null;
            return;
        }
        float[] fArr = this.P0;
        if (fArr == null || fArr.length != i11 * 2) {
            this.P0 = new float[i11 * 2];
        }
        float f10 = this.T0 / (i11 - 1);
        float fD = d();
        for (int i12 = 0; i12 < i11 * 2; i12 += 2) {
            float[] fArr2 = this.P0;
            fArr2[i12] = ((i12 / 2.0f) * f10) + this.F;
            fArr2[i12 + 1] = fD;
        }
        if (t()) {
            this.f19193j1.mapPoints(this.P0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    public final void I(Canvas canvas, Paint paint, RectF rectF, float f10, int i11) {
        float fMax;
        float fMax2;
        if (rectF.isEmpty()) {
            return;
        }
        if (this.L0.isEmpty() || this.J <= 0) {
            fMax = f10;
        } else {
            float fQ = Q(((Float) this.L0.get((s() || t()) ? this.L0.size() - 1 : 0)).floatValue()) - this.F;
            if (fQ < f10) {
                fMax = Math.max(fQ, this.f19208p0);
            } else {
                fMax = f10;
            }
        }
        if (this.L0.isEmpty() || this.J <= 0) {
            fMax2 = f10;
        } else {
            float fQ2 = Q(((Float) this.L0.get((s() || t()) ? 0 : this.L0.size() - 1)).floatValue()) - this.F;
            float f11 = this.T0;
            if (fQ2 > f11 - f10) {
                fMax2 = Math.max(f11 - fQ2, this.f19208p0);
            } else {
                fMax2 = f10;
            }
        }
        int iE = z.d.e(i11);
        if (iE == 1) {
            fMax2 = this.f19208p0;
        } else if (iE == 2) {
            fMax = this.f19208p0;
        } else if (iE == 3) {
            fMax = this.f19208p0;
            fMax2 = fMax;
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.BUTT);
        if (this.J > 0) {
            paint.setAntiAlias(true);
        }
        RectF rectF2 = new RectF(rectF);
        boolean zT = t();
        Matrix matrix = this.f19193j1;
        if (zT) {
            matrix.mapRect(rectF2);
        }
        Path path = this.f19179b1;
        path.reset();
        if (rectF.width() >= fMax + fMax2) {
            path.addRoundRect(rectF2, t() ? new float[]{fMax, fMax, fMax, fMax, fMax2, fMax2, fMax2, fMax2} : new float[]{fMax, fMax, fMax2, fMax2, fMax2, fMax2, fMax, fMax}, Path.Direction.CW);
            canvas.drawPath(path, paint);
            return;
        }
        float fMin = Math.min(fMax, fMax2);
        float fMax3 = Math.max(fMax, fMax2);
        canvas.save();
        path.addRoundRect(rectF2, fMin, fMin, Path.Direction.CW);
        canvas.clipPath(path);
        int iE2 = z.d.e(i11);
        RectF rectF3 = this.f1;
        if (iE2 == 1) {
            float f12 = rectF.left;
            rectF3.set(f12, rectF.top, (2.0f * fMax3) + f12, rectF.bottom);
        } else if (iE2 != 2) {
            rectF3.set(rectF.centerX() - fMax3, rectF.top, rectF.centerX() + fMax3, rectF.bottom);
        } else {
            float f13 = rectF.right;
            rectF3.set(f13 - (2.0f * fMax3), rectF.top, f13, rectF.bottom);
        }
        if (t()) {
            matrix.mapRect(rectF3);
        }
        canvas.drawRoundRect(rectF3, fMax3, fMax3, paint);
        canvas.restore();
    }

    public final void J() {
        Drawable drawable = this.f19219t0;
        if (drawable != null) {
            if (!this.f19222u0 && this.f19224v0 != null) {
                this.f19219t0 = drawable.mutate();
                this.f19222u0 = true;
            }
            if (this.f19222u0) {
                this.f19219t0.setTintList(this.f19224v0);
            }
        }
    }

    public final void K() {
        Drawable drawable = this.f19213r0;
        if (drawable != null) {
            if (!this.f19216s0 && this.f19224v0 != null) {
                this.f19213r0 = drawable.mutate();
                this.f19216s0 = true;
            }
            if (this.f19216s0) {
                this.f19213r0.setTintList(this.f19224v0);
            }
        }
    }

    public final void L() {
        Drawable drawable = this.f19230y0;
        if (drawable != null) {
            if (!this.f19232z0 && this.A0 != null) {
                this.f19230y0 = drawable.mutate();
                this.f19232z0 = true;
            }
            if (this.f19232z0) {
                this.f19230y0.setTintList(this.A0);
            }
        }
    }

    public final void M() {
        Drawable drawable = this.f19226w0;
        if (drawable != null) {
            if (!this.f19228x0 && this.A0 != null) {
                this.f19226w0 = drawable.mutate();
                this.f19228x0 = true;
            }
            if (this.f19228x0) {
                this.f19226w0.setTintList(this.A0);
            }
        }
    }

    public final void N(boolean z5) {
        int paddingTop;
        int paddingBottom;
        boolean z11;
        if (t()) {
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
        } else {
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
        }
        int i11 = paddingBottom + paddingTop;
        int iMax = Math.max(this.B, Math.max(this.E + i11, this.H + i11));
        boolean z12 = true;
        if (iMax == this.C) {
            z11 = false;
        } else {
            this.C = iMax;
            z11 = true;
        }
        int iMax2 = Math.max(Math.max(Math.max((this.G / 2) - this.f19221u, 0), Math.max((this.E - this.f19223v) / 2, 0)), Math.max(Math.max(this.R0 - this.f19225w, 0), Math.max(this.S0 - this.f19227x, 0))) + this.f19218t;
        if (this.F == iMax2) {
            z12 = false;
        } else {
            this.F = iMax2;
            if (isLaidOut()) {
                this.T0 = Math.max((t() ? getHeight() : getWidth()) - (this.F * 2), 0);
                G();
            }
        }
        if (t()) {
            float fD = d();
            Matrix matrix = this.f19193j1;
            matrix.reset();
            matrix.setRotate(90.0f, fD, fD);
        }
        if (z11 || z5) {
            requestLayout();
        } else {
            if (z12) {
                postInvalidate();
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 7, instructions: 7 */
    public final void O() {
        if (!this.V0) {
            return;
        }
        if (this.J0 >= this.K0) {
            throw new IllegalStateException("valueFrom(" + this.J0 + ") must be smaller than valueTo(" + this.K0 + ")");
        }
        ArrayList arrayList = this.L0;
        int size = arrayList.size();
        int i11 = 0;
        while (true) {
            while (true) {
                if (i11 >= size) {
                    if (this.O0 > 0.0f && !P(this.K0)) {
                        throw new IllegalStateException("The stepSize(" + this.O0 + ") must be 0, or a factor of the valueFrom(" + this.J0 + ")-valueTo(" + this.K0 + ") range");
                    }
                    float minSeparation = getMinSeparation();
                    if (minSeparation < 0.0f) {
                        throw new IllegalStateException("minSeparation(" + minSeparation + ") must be greater or equal to 0");
                    }
                    float f10 = this.O0;
                    if (f10 > 0.0f && minSeparation > 0.0f) {
                        if (this.f19206o1 != 1) {
                            throw new IllegalStateException("minSeparation(" + minSeparation + ") cannot be set as a dimension when using stepSize(" + this.O0 + ")");
                        }
                        if (minSeparation < f10 || !p(minSeparation)) {
                            float f11 = this.O0;
                            throw new IllegalStateException("minSeparation(" + minSeparation + ") must be greater or equal and a multiple of stepSize(" + f11 + ") when using stepSize(" + f11 + ")");
                        }
                    }
                    if (this.O0 != 0.0f) {
                        float f12 = this.K0;
                        int i12 = (((int) f12) > f12 ? 1 : (((int) f12) == f12 ? 0 : -1));
                    }
                    this.V0 = false;
                    return;
                }
                Object obj = arrayList.get(i11);
                i11++;
                Float f13 = (Float) obj;
                if (f13.floatValue() < this.J0 || f13.floatValue() > this.K0) {
                    throw new IllegalStateException("Slider value(" + f13 + ") must be greater or equal to valueFrom(" + this.J0 + "), and lower or equal to valueTo(" + this.K0 + ")");
                }
                if (this.O0 > 0.0f) {
                    if (!P(f13.floatValue())) {
                        float f14 = this.J0;
                        float f15 = this.O0;
                        throw new IllegalStateException("Value(" + f13 + ") must be equal to valueFrom(" + f14 + ") plus a multiple of stepSize(" + f15 + ") when using stepSize(" + f15 + ")");
                    }
                }
            }
        }
    }

    public final boolean P(float f10) {
        return p(new BigDecimal(Float.toString(f10)).subtract(new BigDecimal(Float.toString(this.J0)), MathContext.DECIMAL64).doubleValue());
    }

    public final float Q(float f10) {
        return (w(f10) * this.T0) + this.F;
    }

    public final void a(g gVar) {
        this.f19201n.add(gVar);
    }

    public final void b(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawable.setBounds(0, 0, this.G, this.H);
        } else {
            float fMax = Math.max(this.G, this.H) / Math.max(intrinsicWidth, intrinsicHeight);
            drawable.setBounds(0, 0, (int) (intrinsicWidth * fMax), (int) (intrinsicHeight * fMax));
        }
    }

    public final void c(Canvas canvas, RectF rectF, Drawable drawable, boolean z5) {
        if (drawable != null) {
            int i11 = this.B0;
            float f10 = rectF.right - rectF.left;
            int i12 = this.C0;
            float f11 = (i12 * 2) + i11;
            RectF rectF2 = this.h1;
            if (f10 >= f11) {
                float f12 = z5 ^ (s() || t()) ? rectF.left + i12 : (rectF.right - i12) - i11;
                float f13 = i11;
                float fD = d() - (f13 / 2.0f);
                rectF2.set(f12, fD, f12 + f13, f13 + fD);
            } else {
                rectF2.setEmpty();
            }
            if (!rectF2.isEmpty()) {
                if (t()) {
                    this.f19193j1.mapRect(rectF2);
                }
                Rect rect = this.f19191i1;
                rectF2.round(rect);
                drawable.setBounds(rect);
                drawable.draw(canvas);
            }
        }
    }

    public final int d() {
        int i11 = this.C / 2;
        int i12 = this.D;
        int intrinsicHeight = 0;
        if (i12 == 1 || i12 == 3) {
            intrinsicHeight = ((lc.a) this.f19198m.get(0)).getIntrinsicHeight();
        }
        return i11 + intrinsicHeight;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.f19190i.m(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.f19178b.setColor(o(this.f19177a1));
        this.f19180c.setColor(o(this.Z0));
        this.f19186f.setColor(o(this.Y0));
        this.f19187g.setColor(o(this.X0));
        this.f19189h.setColor(o(this.Y0));
        ArrayList arrayList = this.f19198m;
        int size = arrayList.size();
        int i11 = 0;
        loop0: while (true) {
            while (true) {
                if (i11 >= size) {
                    break loop0;
                }
                Object obj = arrayList.get(i11);
                i11++;
                lc.a aVar = (lc.a) obj;
                if (aVar.isStateful()) {
                    aVar.setState(getDrawableState());
                }
            }
        }
        j jVar = this.f19194k1;
        if (jVar.isStateful()) {
            jVar.setState(getDrawableState());
        }
        int iO = o(this.W0);
        Paint paint = this.f19184e;
        paint.setColor(iO);
        paint.setAlpha(63);
    }

    public final ValueAnimator e(boolean z5) {
        int iC;
        TimeInterpolator timeInterpolatorD;
        float f10 = 1.0f;
        float fFloatValue = z5 ? 0.0f : 1.0f;
        ValueAnimator valueAnimator = z5 ? this.f19212r : this.f19210q;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            valueAnimator.cancel();
        }
        if (!z5) {
            f10 = 0.0f;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, f10);
        if (z5) {
            iC = ya.c(getContext(), R.attr.motionDurationMedium4, 83);
            timeInterpolatorD = ya.d(getContext(), R.attr.motionEasingEmphasizedInterpolator, bb.a.f2601e);
        } else {
            iC = ya.c(getContext(), R.attr.motionDurationShort3, 117);
            timeInterpolatorD = ya.d(getContext(), R.attr.motionEasingEmphasizedAccelerateInterpolator, bb.a.f2599c);
        }
        valueAnimatorOfFloat.setDuration(iC);
        valueAnimatorOfFloat.setInterpolator(timeInterpolatorD);
        valueAnimatorOfFloat.addUpdateListener(new p(this, 7));
        return valueAnimatorOfFloat;
    }

    public final void f(float f10, float f11, float f12, float f13, Canvas canvas, RectF rectF, int i11) {
        if (f11 - f10 > getTrackCornerSize() - this.J) {
            rectF.set(f10, f12, f11, f13);
        } else {
            rectF.setEmpty();
        }
        I(canvas, this.f19178b, rectF, getTrackCornerSize(), i11);
    }

    public final void g(Canvas canvas, float f10, float f11) {
        ArrayList arrayList = this.L0;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            float fQ = Q(((Float) obj).floatValue());
            float f12 = (this.G / 2.0f) + this.J;
            if (f10 >= fQ - f12 && f10 <= fQ + f12) {
                return;
            }
        }
        boolean zT = t();
        Paint paint = this.f19189h;
        if (zT) {
            canvas.drawPoint(f11, f10, paint);
        } else {
            canvas.drawPoint(f10, f11, paint);
        }
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.f19190i.k;
    }

    public float getMinSeparation() {
        return 0.0f;
    }

    public abstract int getThumbRadius();

    public abstract int getTrackCornerSize();

    public List<Float> getValues() {
        return new ArrayList(this.L0);
    }

    public final void h(Canvas canvas, int i11, int i12, float f10, Drawable drawable) {
        canvas.save();
        if (t()) {
            canvas.concat(this.f19193j1);
        }
        canvas.translate((this.F + ((int) (w(f10) * i11))) - (drawable.getBounds().width() / 2.0f), i12 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0062  */
    /* JADX WARN: Code duplicated, block: B:17:0x0068  */
    /* JADX WARN: Code duplicated, block: B:22:0x0098  */
    public final void i(int i11, int i12, Canvas canvas, Paint paint) {
        float f10;
        float f11;
        while (i11 < i12) {
            float f12 = t() ? this.P0[i11 + 1] : this.P0[i11];
            float f13 = (this.G / 2.0f) + this.J;
            Iterator it = this.L0.iterator();
            if (it.hasNext()) {
                float fQ = Q(((Float) it.next()).floatValue());
                if (f12 < fQ - f13 || f12 > fQ + f13) {
                    if (this.q0) {
                        f10 = (this.G / 2.0f) + this.J;
                        f11 = ((this.F * 2) + this.T0) / 2.0f;
                        if (f12 >= f11 - f10 || f12 > f11 + f10) {
                            float[] fArr = this.P0;
                            canvas.drawPoint(fArr[i11], fArr[i11 + 1], paint);
                        }
                    } else {
                        float[] fArr2 = this.P0;
                        canvas.drawPoint(fArr2[i11], fArr2[i11 + 1], paint);
                    }
                }
            } else if (this.q0) {
                f10 = (this.G / 2.0f) + this.J;
                f11 = ((this.F * 2) + this.T0) / 2.0f;
                if (f12 >= f11 - f10) {
                    float[] fArr3 = this.P0;
                    canvas.drawPoint(fArr3[i11], fArr3[i11 + 1], paint);
                } else {
                    float[] fArr4 = this.P0;
                    canvas.drawPoint(fArr4[i11], fArr4[i11 + 1], paint);
                }
            } else {
                float[] fArr5 = this.P0;
                canvas.drawPoint(fArr5[i11], fArr5[i11 + 1], paint);
            }
            i11 += 2;
        }
    }

    public final void j(Canvas canvas, RectF rectF, RectF rectF2) {
        if (this.f19213r0 == null && this.f19219t0 == null && this.f19226w0 == null && this.f19230y0 == null) {
            return;
        }
        this.L0.size();
        c(canvas, rectF, this.f19213r0, true);
        c(canvas, rectF2, this.f19226w0, true);
        c(canvas, rectF, this.f19219t0, false);
        c(canvas, rectF2, this.f19230y0, false);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void k() {
        if (!this.f19207p) {
            this.f19207p = true;
            ValueAnimator valueAnimatorE = e(true);
            this.f19210q = valueAnimatorE;
            this.f19212r = null;
            valueAnimatorE.start();
        }
        ArrayList arrayList = this.f19198m;
        Iterator it = arrayList.iterator();
        for (int i11 = 0; i11 < this.L0.size() && it.hasNext(); i11++) {
            if (i11 != this.N0) {
                y((lc.a) it.next(), ((Float) this.L0.get(i11)).floatValue());
            }
        }
        if (!it.hasNext()) {
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(arrayList.size()), Integer.valueOf(this.L0.size())));
        }
        y((lc.a) it.next(), ((Float) this.L0.get(this.N0)).floatValue());
    }

    public final void l() {
        if (this.f19207p) {
            this.f19207p = false;
            ValueAnimator valueAnimatorE = e(false);
            this.f19212r = valueAnimatorE;
            this.f19210q = null;
            valueAnimatorE.addListener(new m(this, 6));
            this.f19212r.start();
        }
    }

    public final String m(float f10) {
        f fVar = this.H0;
        if (fVar == null) {
            return String.format(((float) ((int) f10)) == f10 ? "%.0f" : "%.2f", Float.valueOf(f10));
        }
        ((d5.d) fVar).getClass();
        return OpacitySliderView.a(f10);
    }

    public final float[] n() {
        float fFloatValue = ((Float) this.L0.get(0)).floatValue();
        float fFloatValue2 = ((Float) n2.q.f(1, this.L0)).floatValue();
        if (this.L0.size() == 1) {
            fFloatValue = this.J0;
        }
        float fW = w(fFloatValue);
        float fW2 = w(fFloatValue2);
        if (this.q0) {
            float fMin = Math.min(0.5f, fW2);
            fW2 = Math.max(0.5f, fW2);
            fW = fMin;
        }
        if (this.q0 || (!s() && !t())) {
            return new float[]{fW, fW2};
        }
        return new float[]{fW2, fW};
    }

    public final int o(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f19220t1 = isShown();
        getViewTreeObserver().addOnScrollChangedListener(this.f19211q1);
        getViewTreeObserver().addOnGlobalLayoutListener(this.f19214r1);
        ArrayList arrayList = this.f19198m;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            lc.a aVar = (lc.a) obj;
            ViewGroup viewGroupI = r.i(this);
            if (viewGroupI == null) {
                aVar.getClass();
            } else {
                aVar.getClass();
                int[] iArr = new int[2];
                viewGroupI.getLocationOnScreen(iArr);
                aVar.f27633s0 = iArr[0];
                viewGroupI.getWindowVisibleDisplayFrame(aVar.f27627l0);
                viewGroupI.addOnLayoutChangeListener(aVar.Z);
            }
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        g0 g0Var = this.k;
        if (g0Var != null) {
            removeCallbacks(g0Var);
        }
        int i11 = 0;
        this.f19207p = false;
        ArrayList arrayList = this.f19198m;
        int size = arrayList.size();
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            lc.a aVar = (lc.a) obj;
            ViewGroup viewGroupI = r.i(this);
            if (viewGroupI != null) {
                viewGroupI.getOverlay().remove(aVar);
                viewGroupI.removeOnLayoutChangeListener(aVar.Z);
            }
        }
        getViewTreeObserver().removeOnScrollChangedListener(this.f19211q1);
        getViewTreeObserver().removeOnGlobalLayoutListener(this.f19214r1);
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x022b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0139  */
    /* JADX WARN: Code duplicated, block: B:58:0x0145  */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i11;
        float f10;
        float f11;
        float f12;
        int i12;
        int i13;
        float f13;
        char c8;
        int i14;
        e eVar = this;
        if (eVar.V0) {
            eVar.O();
            eVar.G();
        }
        super.onDraw(canvas);
        int iD = eVar.d();
        int i15 = eVar.T0;
        float[] fArrN = eVar.n();
        float f14 = iD;
        float f15 = 2.0f;
        float f16 = eVar.E / 2.0f;
        float f17 = f14 - f16;
        float f18 = f16 + f14;
        float trackCornerSize = eVar.F - eVar.getTrackCornerSize();
        int i16 = 0;
        float f19 = i15;
        float f21 = ((fArrN[0] * f19) + eVar.F) - eVar.J;
        RectF rectF = eVar.f19183d1;
        eVar.f(trackCornerSize, f21, f17, f18, canvas, rectF, 2);
        int i17 = eVar.F;
        float f22 = (fArrN[1] * f19) + i17 + eVar.J;
        int trackCornerSize2 = eVar.getTrackCornerSize();
        RectF rectF2 = eVar.f19185e1;
        int i18 = 3;
        int i19 = 1;
        eVar.f(f22, trackCornerSize2 + i17 + i15, f17, f18, canvas, rectF2, 3);
        int i21 = eVar.T0;
        float[] fArrN2 = eVar.n();
        float f23 = eVar.F;
        float f24 = i21;
        float f25 = (fArrN2[1] * f24) + f23;
        float f26 = (fArrN2[0] * f24) + f23;
        int i22 = 2;
        float fQ = f25;
        RectF rectF3 = eVar.f19181c1;
        if (f26 >= f25) {
            rectF3.setEmpty();
        } else {
            if (eVar.L0.size() != 1 || eVar.q0) {
                i18 = 4;
            } else if (!eVar.s() && !eVar.t()) {
                i18 = 2;
            }
            int i23 = 0;
            while (i23 < eVar.L0.size()) {
                if (eVar.L0.size() > i19) {
                    fQ = i23 > 0 ? eVar.Q(((Float) eVar.L0.get(i23 - 1)).floatValue()) : f26;
                    float fQ2 = eVar.Q(((Float) eVar.L0.get(i23)).floatValue());
                    if (eVar.s() || eVar.t()) {
                        f26 = fQ2;
                    } else {
                        f26 = fQ;
                        fQ = fQ2;
                    }
                }
                int trackCornerSize3 = eVar.getTrackCornerSize();
                float f27 = f15;
                int iE = z.d.e(i18);
                if (iE != i19) {
                    if (iE == i22) {
                        f26 += eVar.J;
                        fQ += trackCornerSize3;
                    } else if (iE == 3) {
                        if (!eVar.q0) {
                            f13 = eVar.J;
                            f26 += f13;
                            fQ -= f13;
                        } else if (fArrN2[i19] == 0.5f) {
                            f26 += eVar.J;
                        } else if (fArrN2[0] == 0.5f) {
                            i11 = eVar.J;
                        }
                    }
                    f10 = f26;
                    f11 = fQ;
                    if (f10 >= f11) {
                        rectF3.setEmpty();
                        i12 = i18;
                        i13 = 2;
                        f12 = f11;
                    } else {
                        float f28 = eVar.E / f27;
                        rectF3.set(f10, f14 - f28, f11, f28 + f14);
                        float f29 = trackCornerSize3;
                        int i24 = i18;
                        f12 = f11;
                        i12 = i24;
                        i13 = 2;
                        eVar.I(canvas, eVar.f19180c, rectF3, f29, i12);
                    }
                    i23++;
                    float f31 = f12;
                    i18 = i12;
                    fQ = f31;
                    i22 = i13;
                    f26 = f10;
                    f15 = f27;
                    i19 = i19;
                } else {
                    f26 -= trackCornerSize3;
                    i11 = eVar.J;
                }
                f13 = i11;
                fQ -= f13;
                f10 = f26;
                f11 = fQ;
                if (f10 >= f11) {
                    rectF3.setEmpty();
                    i12 = i18;
                    i13 = 2;
                    f12 = f11;
                } else {
                    float f210 = eVar.E / f27;
                    rectF3.set(f10, f14 - f210, f11, f210 + f14);
                    float f211 = trackCornerSize3;
                    int i25 = i18;
                    f12 = f11;
                    i12 = i25;
                    i13 = 2;
                    eVar.I(canvas, eVar.f19180c, rectF3, f211, i12);
                }
                i23++;
                float f32 = f12;
                i18 = i12;
                fQ = f32;
                i22 = i13;
                f26 = f10;
                f15 = f27;
                i19 = i19;
            }
        }
        Canvas canvas2 = canvas;
        int i26 = i19;
        float f33 = f15;
        int i27 = i22;
        if (eVar.s() || eVar.t()) {
            eVar.j(canvas2, rectF3, rectF);
        } else {
            eVar.j(canvas2, rectF3, rectF2);
        }
        float[] fArr = eVar.P0;
        if (fArr != null && fArr.length != 0) {
            float[] fArrN3 = eVar.n();
            int iCeil = (int) Math.ceil(((eVar.P0.length / f33) - 1.0f) * fArrN3[0]);
            int iFloor = (int) Math.floor(((eVar.P0.length / f33) - 1.0f) * fArrN3[i26]);
            Paint paint = eVar.f19186f;
            if (iCeil > 0) {
                eVar.i(0, iCeil * 2, canvas2, paint);
            }
            if (iCeil <= iFloor) {
                eVar.i(iCeil * i27, (iFloor + 1) * i27, canvas2, eVar.f19187g);
            }
            int i28 = (iFloor + 1) * i27;
            float[] fArr2 = eVar.P0;
            if (i28 < fArr2.length) {
                eVar.i(i28, fArr2.length, canvas2, paint);
            }
        }
        if (eVar.f19202n0 > 0 && !eVar.L0.isEmpty()) {
            float fFloatValue = ((Float) n2.q.f(i26, eVar.L0)).floatValue();
            float f34 = eVar.K0;
            if (fFloatValue < f34) {
                eVar.g(canvas2, eVar.Q(f34), f14);
            }
            if (eVar.q0 || (eVar.L0.size() > 1 && ((Float) eVar.L0.get(0)).floatValue() > eVar.J0)) {
                eVar.g(canvas2, eVar.Q(eVar.J0), f14);
            }
        }
        if ((eVar.I0 || eVar.isFocused()) && eVar.isEnabled()) {
            int i29 = eVar.T0;
            if (eVar.getBackground() instanceof RippleDrawable) {
                eVar = eVar;
            } else {
                float[] fArr3 = new float[i27];
                fArr3[0] = (eVar.w(((Float) eVar.L0.get(eVar.N0)).floatValue()) * i29) + eVar.F;
                fArr3[1] = f14;
                if (eVar.t()) {
                    eVar.f19193j1.mapPoints(fArr3);
                }
                if (Build.VERSION.SDK_INT < 28) {
                    float f35 = fArr3[0];
                    float f36 = eVar.I;
                    c8 = 1;
                    float f37 = fArr3[1];
                    canvas.clipRect(f35 - f36, f37 - f36, f35 + f36, f37 + f36, Region.Op.UNION);
                    canvas2 = canvas;
                } else {
                    c8 = 1;
                }
                canvas2.drawCircle(fArr3[0], fArr3[c8], eVar.I, eVar.f19184e);
            }
        } else {
            eVar = eVar;
        }
        eVar.E();
        int i31 = eVar.T0;
        while (i16 < eVar.L0.size()) {
            float fFloatValue2 = ((Float) eVar.L0.get(i16)).floatValue();
            Drawable drawable = eVar.f19197l1;
            if (drawable != null) {
                i14 = iD;
                eVar.h(canvas2, i31, i14, fFloatValue2, drawable);
            } else {
                e eVar2 = eVar;
                i14 = iD;
                if (i16 < eVar2.f19200m1.size()) {
                    eVar2.h(canvas, i31, i14, fFloatValue2, (Drawable) eVar2.f19200m1.get(i16));
                } else {
                    if (!eVar2.isEnabled()) {
                        canvas.drawCircle((eVar2.w(fFloatValue2) * i31) + eVar2.F, f14, eVar2.getThumbRadius(), eVar2.f19182d);
                    }
                    eVar2.h(canvas, i31, i14, fFloatValue2, eVar2.f19194k1);
                }
            }
            i16++;
            eVar = this;
            canvas2 = canvas;
            iD = i14;
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z5, int i11, Rect rect) {
        super.onFocusChanged(z5, i11, rect);
        c cVar = this.f19190i;
        if (!z5) {
            this.M0 = -1;
            cVar.j(this.N0);
            return;
        }
        if (i11 == 1) {
            u(Integer.MAX_VALUE);
        } else if (i11 == 2) {
            u(IntCompanionObject.MIN_VALUE);
        } else if (i11 == 17) {
            v(Integer.MAX_VALUE);
        } else if (i11 == 66) {
            v(IntCompanionObject.MIN_VALUE);
        }
        cVar.w(this.N0);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setVisibleToUser(false);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i11, KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i11, keyEvent);
        }
        if (this.L0.size() == 1) {
            this.M0 = 0;
        }
        Float fValueOf = null;
        Boolean boolValueOf = null;
        fValueOf = null;
        fValueOf = null;
        if (this.M0 == -1) {
            if (i11 != 61) {
                if (i11 == 66) {
                    this.M0 = this.N0;
                    postInvalidate();
                    boolValueOf = Boolean.TRUE;
                } else if (i11 == 81) {
                    u(1);
                    boolValueOf = Boolean.TRUE;
                } else if (i11 == 69) {
                    u(-1);
                    boolValueOf = Boolean.TRUE;
                } else if (i11 != 70) {
                    switch (i11) {
                        case 21:
                            v(-1);
                            boolValueOf = Boolean.TRUE;
                            break;
                        case 22:
                            v(1);
                            boolValueOf = Boolean.TRUE;
                            break;
                        case 23:
                            this.M0 = this.N0;
                            postInvalidate();
                            boolValueOf = Boolean.TRUE;
                            break;
                    }
                } else {
                    u(1);
                    boolValueOf = Boolean.TRUE;
                }
            } else if (keyEvent.hasNoModifiers()) {
                boolValueOf = Boolean.valueOf(u(1));
            } else {
                boolValueOf = keyEvent.isShiftPressed() ? Boolean.valueOf(u(-1)) : Boolean.FALSE;
            }
            return boolValueOf != null ? boolValueOf.booleanValue() : super.onKeyDown(i11, keyEvent);
        }
        boolean zIsLongPress = this.U0 | keyEvent.isLongPress();
        this.U0 = zIsLongPress;
        float fRound = 1.0f;
        if (zIsLongPress) {
            float f10 = this.O0;
            fRound = f10 != 0.0f ? f10 : 1.0f;
            float f11 = (this.K0 - this.J0) / fRound;
            float f12 = 20;
            if (f11 > f12) {
                fRound *= Math.round(f11 / f12);
            }
        } else {
            float f13 = this.O0;
            if (f13 != 0.0f) {
                fRound = f13;
            }
        }
        if (i11 == 69) {
            fValueOf = Float.valueOf(-fRound);
        } else if (i11 != 70 && i11 != 81) {
            switch (i11) {
                case 19:
                    if (t()) {
                        fValueOf = Float.valueOf(fRound);
                    }
                    break;
                case 20:
                    if (t()) {
                        fValueOf = Float.valueOf(-fRound);
                    }
                    break;
                case 21:
                    if (!s()) {
                        fRound = -fRound;
                    }
                    fValueOf = Float.valueOf(fRound);
                    break;
                case 22:
                    if (s()) {
                        fRound = -fRound;
                    }
                    fValueOf = Float.valueOf(fRound);
                    break;
            }
        } else {
            fValueOf = Float.valueOf(fRound);
        }
        if (fValueOf != null) {
            if (A(this.M0, fValueOf.floatValue() + ((Float) this.L0.get(this.M0)).floatValue())) {
                D();
                postInvalidate();
            }
            return true;
        }
        if (i11 != 23) {
            if (i11 == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return u(1);
                }
                if (keyEvent.isShiftPressed()) {
                    return u(-1);
                }
                return false;
            }
            if (i11 != 66) {
                return super.onKeyDown(i11, keyEvent);
            }
        }
        this.M0 = -1;
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i11, KeyEvent keyEvent) {
        this.U0 = false;
        return super.onKeyUp(i11, keyEvent);
    }

    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        int i13 = this.D;
        int intrinsicHeight = 0;
        if (i13 == 1 || i13 == 3) {
            intrinsicHeight = ((lc.a) this.f19198m.get(0)).getIntrinsicHeight();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.C + intrinsicHeight, 1073741824);
        if (t()) {
            super.onMeasure(iMakeMeasureSpec, i12);
        } else {
            super.onMeasure(i11, iMakeMeasureSpec);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.getSuperState());
        this.J0 = dVar.f19171b;
        this.K0 = dVar.f19172c;
        z(dVar.f19173d);
        this.O0 = dVar.f19174e;
        if (dVar.f19175f) {
            requestFocus();
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        dVar.f19171b = this.J0;
        dVar.f19172c = this.K0;
        dVar.f19173d = new ArrayList(this.L0);
        dVar.f19174e = this.O0;
        dVar.f19175f = hasFocus();
        return dVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i11, int i12, int i13, int i14) {
        if (t()) {
            i11 = i12;
        }
        this.T0 = Math.max(i11 - (this.F * 2), 0);
        G();
        D();
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0105  */
    /* JADX WARN: Code duplicated, block: B:55:0x0158  */
    /* JADX WARN: Code duplicated, block: B:56:0x015a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0169  */
    /* JADX WARN: Code duplicated, block: B:69:0x019d A[LOOP:0: B:68:0x019b->B:69:0x019d, LOOP_END] */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        ArrayList arrayList;
        int size;
        int i11;
        float f10;
        Slider slider;
        int i12 = 0;
        if (isEnabled()) {
            float y7 = t() ? motionEvent.getY() : motionEvent.getX();
            float x8 = t() ? motionEvent.getX() : motionEvent.getY();
            float f11 = (y7 - this.F) / this.T0;
            this.f19203n1 = f11;
            float fMax = Math.max(0.0f, f11);
            this.f19203n1 = fMax;
            this.f19203n1 = Math.min(1.0f, fMax);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                int i13 = this.f19215s;
                if (actionMasked == 1) {
                    this.I0 = false;
                    motionEvent2 = this.G0;
                    if (motionEvent2 != null && motionEvent2.getActionMasked() == 0) {
                        f10 = i13;
                        if (Math.abs(this.G0.getX() - motionEvent.getX()) <= f10 && Math.abs(this.G0.getY() - motionEvent.getY()) <= f10) {
                            slider = (Slider) this;
                            if (slider.getActiveThumbIndex() != -1) {
                                slider.setActiveThumbIndex(0);
                            }
                            x();
                        }
                    }
                    if (this.M0 != -1) {
                        B();
                        D();
                        if (this.J > 0 && (i11 = this.f19196l0) != -1 && this.f19199m0 != -1) {
                            setThumbWidth(i11);
                            setThumbTrackGapSize(this.f19199m0);
                        }
                        this.M0 = -1;
                        arrayList = this.f19204o;
                        size = arrayList.size();
                        while (i12 < size) {
                            Object obj = arrayList.get(i12);
                            i12++;
                            ((a) obj).b(this);
                        }
                    }
                    invalidate();
                } else if (actionMasked == 2) {
                    if (!this.I0) {
                        if ((t() || !r(motionEvent) || Math.abs(y7 - this.E0) >= i13) && (!t() || !q(motionEvent) || Math.abs(x8 - this.F0) >= i13 * 0.8f)) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                            Slider slider2 = (Slider) this;
                            if (slider2.getActiveThumbIndex() == -1) {
                                slider2.setActiveThumbIndex(0);
                            }
                            this.I0 = true;
                            F();
                            x();
                        }
                    }
                    B();
                    D();
                    invalidate();
                } else if (actionMasked == 3) {
                    this.I0 = false;
                    motionEvent2 = this.G0;
                    if (motionEvent2 != null) {
                        f10 = i13;
                        if (Math.abs(this.G0.getX() - motionEvent.getX()) <= f10) {
                            slider = (Slider) this;
                            if (slider.getActiveThumbIndex() != -1) {
                                slider.setActiveThumbIndex(0);
                            }
                            x();
                        }
                    }
                    if (this.M0 != -1) {
                        B();
                        D();
                        if (this.J > 0) {
                            setThumbWidth(i11);
                            setThumbTrackGapSize(this.f19199m0);
                        }
                        this.M0 = -1;
                        arrayList = this.f19204o;
                        size = arrayList.size();
                        while (i12 < size) {
                            Object obj2 = arrayList.get(i12);
                            i12++;
                            ((a) obj2).b(this);
                        }
                    }
                    invalidate();
                }
            } else {
                this.E0 = y7;
                this.F0 = x8;
                if ((t() || !r(motionEvent)) && (!t() || !q(motionEvent))) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    Slider slider3 = (Slider) this;
                    if (slider3.getActiveThumbIndex() == -1) {
                        slider3.setActiveThumbIndex(0);
                    }
                    requestFocus();
                    this.I0 = true;
                    F();
                    x();
                    B();
                    D();
                    invalidate();
                }
            }
            setPressed(this.I0);
            this.G0 = MotionEvent.obtain(motionEvent);
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z5) {
        super.onVisibilityAggregated(z5);
        this.f19220t1 = z5;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i11) {
        super.onVisibilityChanged(view, i11);
        if (i11 != 0) {
            ViewGroup viewGroupI = r.i(this);
            ViewOverlay overlay = viewGroupI == null ? null : viewGroupI.getOverlay();
            if (overlay == null) {
                return;
            }
            ArrayList arrayList = this.f19198m;
            int size = arrayList.size();
            int i12 = 0;
            while (i12 < size) {
                Object obj = arrayList.get(i12);
                i12++;
                overlay.remove((lc.a) obj);
            }
        }
    }

    public final boolean p(double d11) {
        double dDoubleValue = new BigDecimal(Double.toString(d11)).divide(new BigDecimal(Float.toString(this.O0)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < 1.0E-4d;
    }

    public final boolean q(MotionEvent motionEvent) {
        if (motionEvent.getToolType(0) != 3) {
            ViewParent parent = getParent();
            while (true) {
                ViewParent viewParent = parent;
                if (!(viewParent instanceof ViewGroup)) {
                    break;
                }
                ViewGroup viewGroup = (ViewGroup) viewParent;
                if (viewGroup.canScrollHorizontally(1) || viewGroup.canScrollHorizontally(-1)) {
                    if (viewGroup.shouldDelayChildPressedState()) {
                        return true;
                    }
                }
                parent = viewParent.getParent();
            }
        }
        return false;
    }

    public final boolean r(MotionEvent motionEvent) {
        if (motionEvent.getToolType(0) != 3) {
            ViewParent parent = getParent();
            while (true) {
                ViewParent viewParent = parent;
                if (!(viewParent instanceof ViewGroup)) {
                    break;
                }
                ViewGroup viewGroup = (ViewGroup) viewParent;
                if (viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) {
                    if (viewGroup.shouldDelayChildPressedState()) {
                        return true;
                    }
                }
                parent = viewParent.getParent();
            }
        }
        return false;
    }

    public final boolean s() {
        return getLayoutDirection() == 1;
    }

    public void setActiveThumbIndex(int i11) {
        this.M0 = i11;
    }

    public abstract void setCentered(boolean z5);

    public void setCustomThumbDrawablesForValues(int... iArr) {
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            drawableArr[i11] = getResources().getDrawable(iArr[i11]);
        }
        setCustomThumbDrawablesForValues(drawableArr);
    }

    @Override // android.view.View
    public void setEnabled(boolean z5) {
        super.setEnabled(z5);
        setLayerType(z5 ? 0 : 2, null);
    }

    public abstract void setHaloRadius(int i11);

    public abstract void setHaloTintList(ColorStateList colorStateList);

    public abstract void setLabelBehavior(int i11);

    public abstract void setOrientation(int i11);

    public void setSeparationUnit(int i11) {
        this.f19206o1 = i11;
        this.V0 = true;
        postInvalidate();
    }

    public abstract void setThumbElevation(float f10);

    public abstract void setThumbHeight(int i11);

    public abstract void setThumbStrokeColor(ColorStateList colorStateList);

    public abstract void setThumbStrokeWidth(float f10);

    public abstract void setThumbTrackGapSize(int i11);

    public abstract void setThumbWidth(int i11);

    public abstract void setTickActiveRadius(int i11);

    public abstract void setTickActiveTintList(ColorStateList colorStateList);

    public abstract void setTickInactiveRadius(int i11);

    public abstract void setTickInactiveTintList(ColorStateList colorStateList);

    public abstract void setTrackActiveTintList(ColorStateList colorStateList);

    public abstract void setTrackCornerSize(int i11);

    public abstract void setTrackHeight(int i11);

    public abstract void setTrackIconActiveColor(ColorStateList colorStateList);

    public abstract void setTrackIconActiveEnd(Drawable drawable);

    public abstract void setTrackIconActiveStart(Drawable drawable);

    public abstract void setTrackIconInactiveColor(ColorStateList colorStateList);

    public abstract void setTrackIconInactiveEnd(Drawable drawable);

    public abstract void setTrackIconInactiveStart(Drawable drawable);

    public abstract void setTrackIconSize(int i11);

    public abstract void setTrackInactiveTintList(ColorStateList colorStateList);

    public abstract void setTrackInsideCornerSize(int i11);

    public abstract void setTrackStopIndicatorSize(int i11);

    public void setValues(Float... fArr) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fArr);
        z(arrayList);
    }

    public final boolean t() {
        return this.A == 1;
    }

    public final boolean u(int i11) {
        int i12 = this.N0;
        long j11 = ((long) i12) + ((long) i11);
        long size = this.L0.size() - 1;
        if (j11 < 0) {
            j11 = 0;
        } else if (j11 > size) {
            j11 = size;
        }
        int i13 = (int) j11;
        this.N0 = i13;
        if (i13 == i12) {
            return false;
        }
        if (this.M0 != -1) {
            this.M0 = i13;
        }
        D();
        postInvalidate();
        return true;
    }

    public final void v(int i11) {
        if (s() || t()) {
            if (i11 == Integer.MIN_VALUE) {
                i11 = Integer.MAX_VALUE;
            } else {
                i11 = -i11;
            }
        }
        u(i11);
    }

    public final float w(float f10) {
        float f11 = this.J0;
        float f12 = (f10 - f11) / (this.K0 - f11);
        return (s() || t()) ? 1.0f - f12 : f12;
    }

    public final void x() {
        ArrayList arrayList = this.f19204o;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            ((a) obj).a(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:18:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:19:0x0101  */
    /* JADX WARN: Code duplicated, block: B:21:0x0109  */
    /* JADX WARN: Code duplicated, block: B:23:0x010b  */
    public final void y(lc.a aVar, float f10) {
        int iW;
        int intrinsicWidth;
        int iD;
        int intrinsicHeight;
        int iD2;
        Rect rect;
        ViewGroup viewGroupI;
        ViewOverlay overlay;
        String strM = m(f10);
        if (!TextUtils.equals(aVar.I, strM)) {
            aVar.I = strM;
            aVar.Y.f41102e = true;
            aVar.invalidateSelf();
        }
        if (t()) {
            iW = (this.F + ((int) (w(f10) * this.T0))) - (aVar.getIntrinsicHeight() / 2);
            intrinsicWidth = aVar.getIntrinsicHeight() + iW;
            if (s()) {
                iD = d() - ((this.H / 2) + this.D0);
                intrinsicHeight = aVar.getIntrinsicWidth();
            } else {
                iD2 = (this.H / 2) + this.D0 + d();
                iD = aVar.getIntrinsicWidth() + iD2;
            }
            rect = this.f19188g1;
            rect.set(iW, iD2, intrinsicWidth, iD);
            if (t()) {
                RectF rectF = new RectF(rect);
                this.f19193j1.mapRect(rectF);
                rectF.round(rect);
            }
            ub.c.c(r.i(this), this, rect);
            aVar.setBounds(rect);
            viewGroupI = r.i(this);
            if (viewGroupI == null) {
                overlay = null;
            } else {
                overlay = viewGroupI.getOverlay();
            }
            if (overlay == null) {
                return;
            }
            overlay.add(aVar);
        }
        iW = (this.F + ((int) (w(f10) * this.T0))) - (aVar.getIntrinsicWidth() / 2);
        intrinsicWidth = aVar.getIntrinsicWidth() + iW;
        iD = d() - ((this.H / 2) + this.D0);
        intrinsicHeight = aVar.getIntrinsicHeight();
        iD2 = iD - intrinsicHeight;
        rect = this.f19188g1;
        rect.set(iW, iD2, intrinsicWidth, iD);
        if (t()) {
            RectF rectF2 = new RectF(rect);
            this.f19193j1.mapRect(rectF2);
            rectF2.round(rect);
        }
        ub.c.c(r.i(this), this, rect);
        aVar.setBounds(rect);
        viewGroupI = r.i(this);
        if (viewGroupI == null) {
            overlay = null;
        } else {
            overlay = viewGroupI.getOverlay();
        }
        if (overlay == null) {
            return;
        }
        overlay.add(aVar);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void z(ArrayList arrayList) {
        int resourceId;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.L0.size() == arrayList.size() && this.L0.equals(arrayList)) {
            return;
        }
        this.L0 = arrayList;
        int i11 = 1;
        this.V0 = true;
        this.N0 = 0;
        D();
        ArrayList arrayList2 = this.f19198m;
        if (arrayList2.size() > this.L0.size()) {
            List listSubList = arrayList2.subList(this.L0.size(), arrayList2.size());
            Iterator it = listSubList.iterator();
            loop0: while (true) {
                while (true) {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    lc.a aVar = (lc.a) it.next();
                    if (isAttachedToWindow()) {
                        ViewGroup viewGroupI = r.i(this);
                        if (viewGroupI != null) {
                            viewGroupI.getOverlay().remove(aVar);
                            viewGroupI.removeOnLayoutChangeListener(aVar.Z);
                        }
                    }
                }
            }
            listSubList.clear();
        }
        loop2: while (true) {
            while (true) {
                if (arrayList2.size() >= this.L0.size()) {
                    break loop2;
                }
                Context context = getContext();
                int i12 = this.f19195l;
                lc.a aVar2 = new lc.a(context, i12);
                TypedArray typedArrayL = r.l(aVar2.J, null, ab.a.f268a0, 0, i12, new int[0]);
                Context context2 = aVar2.J;
                aVar2.f27632r0 = context2.getResources().getDimensionPixelSize(R.dimen.mtrl_tooltip_arrowSize);
                boolean z5 = typedArrayL.getBoolean(8, true);
                aVar2.q0 = z5;
                if (z5) {
                    bw bwVarH = aVar2.f16770c.f16751a.h();
                    bwVarH.k = aVar2.D();
                    aVar2.setShapeAppearanceModel(bwVarH.a());
                } else {
                    aVar2.f27632r0 = 0;
                }
                CharSequence text = typedArrayL.getText(6);
                boolean zEquals = TextUtils.equals(aVar2.I, text);
                o oVar = aVar2.Y;
                if (!zEquals) {
                    aVar2.I = text;
                    oVar.f41102e = true;
                    aVar2.invalidateSelf();
                }
                zb.d dVar = (!typedArrayL.hasValue(0) || (resourceId = typedArrayL.getResourceId(0, 0)) == 0) ? null : new zb.d(context2, resourceId);
                if (dVar != null && typedArrayL.hasValue(1)) {
                    dVar.k = ld.a(context2, typedArrayL, 1);
                }
                oVar.c(dVar, context2);
                aVar2.q(ColorStateList.valueOf(typedArrayL.getColor(7, m0.a.e(m0.a.h(nc.c(context2, R.attr.colorOnBackground, lc.a.class.getCanonicalName()), 153), m0.a.h(nc.c(context2, android.R.attr.colorBackground, lc.a.class.getCanonicalName()), 229)))));
                aVar2.w(ColorStateList.valueOf(nc.c(context2, R.attr.colorSurface, lc.a.class.getCanonicalName())));
                aVar2.f27628m0 = typedArrayL.getDimensionPixelSize(2, 0);
                aVar2.f27629n0 = typedArrayL.getDimensionPixelSize(4, 0);
                aVar2.f27630o0 = typedArrayL.getDimensionPixelSize(5, 0);
                aVar2.f27631p0 = typedArrayL.getDimensionPixelSize(3, 0);
                typedArrayL.recycle();
                arrayList2.add(aVar2);
                if (isAttachedToWindow()) {
                    ViewGroup viewGroupI2 = r.i(this);
                    if (viewGroupI2 != null) {
                        int[] iArr = new int[2];
                        viewGroupI2.getLocationOnScreen(iArr);
                        aVar2.f27633s0 = iArr[0];
                        viewGroupI2.getWindowVisibleDisplayFrame(aVar2.f27627l0);
                        viewGroupI2.addOnLayoutChangeListener(aVar2.Z);
                    }
                }
            }
        }
        if (arrayList2.size() == 1) {
            i11 = 0;
        }
        int size = arrayList2.size();
        int i13 = 0;
        while (i13 < size) {
            Object obj = arrayList2.get(i13);
            i13++;
            ((lc.a) obj).x(i11);
        }
        ArrayList arrayList3 = this.f19201n;
        int size2 = arrayList3.size();
        int i14 = 0;
        while (i14 < size2) {
            Object obj2 = arrayList3.get(i14);
            i14++;
            g gVar = (g) obj2;
            ArrayList arrayList4 = this.L0;
            int size3 = arrayList4.size();
            int i15 = 0;
            while (i15 < size3) {
                Object obj3 = arrayList4.get(i15);
                i15++;
                float fFloatValue = ((Float) obj3).floatValue();
                gVar.getClass();
                gVar.a(fFloatValue, false);
            }
        }
        postInvalidate();
    }

    public void setValues(List<Float> list) {
        z(new ArrayList(list));
    }

    public void setCustomThumbDrawablesForValues(Drawable... drawableArr) {
        this.f19197l1 = null;
        this.f19200m1 = new ArrayList();
        for (Drawable drawable : drawableArr) {
            List list = this.f19200m1;
            Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
            b(drawableNewDrawable);
            list.add(drawableNewDrawable);
        }
        postInvalidate();
    }
}
