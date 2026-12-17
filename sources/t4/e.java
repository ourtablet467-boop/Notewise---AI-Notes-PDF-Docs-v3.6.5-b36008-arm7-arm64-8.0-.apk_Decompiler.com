package t4;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.yygg.note.app.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import k2.o0;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends View implements h0 {
    public final float A;
    public int B;
    public long C;
    public int D;
    public Rect E;
    public final ValueAnimator F;
    public float G;
    public boolean H;
    public boolean I;
    public long J;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f39778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f39779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f39780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f39781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Paint f39782f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f39783g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f39784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f39785i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Paint f39786j;
    public final Paint k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Drawable f39787l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public long f39788l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f39789m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public long f39790m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f39791n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public long f39792n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f39793o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f39794o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f39795p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public long[] f39796p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f39797q;
    public boolean[] q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f39798r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f39799s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f39800t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f39801u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final StringBuilder f39802v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Formatter f39803w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final t2.c f39804x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final CopyOnWriteArraySet f39805y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Point f39806z;

    public e(Context context, AttributeSet attributeSet) {
        super(context, null, 0);
        this.f39778b = new Rect();
        this.f39779c = new Rect();
        this.f39780d = new Rect();
        this.f39781e = new Rect();
        Paint paint = new Paint();
        this.f39782f = paint;
        Paint paint2 = new Paint();
        this.f39783g = paint2;
        Paint paint3 = new Paint();
        this.f39784h = paint3;
        Paint paint4 = new Paint();
        this.f39785i = paint4;
        Paint paint5 = new Paint();
        this.f39786j = paint5;
        Paint paint6 = new Paint();
        this.k = paint6;
        paint6.setAntiAlias(true);
        this.f39805y = new CopyOnWriteArraySet();
        this.f39806z = new Point();
        float f10 = context.getResources().getDisplayMetrics().density;
        this.A = f10;
        this.f39801u = a(-50, f10);
        int iA = a(4, f10);
        int iA2 = a(26, f10);
        int iA3 = a(4, f10);
        int iA4 = a(12, f10);
        int iA5 = a(0, f10);
        int iA6 = a(16, f10);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, b0.f39755b, 0, R.style.ExoStyledControls_TimeBar);
            try {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(10);
                this.f39787l = drawable;
                if (drawable != null) {
                    drawable.setLayoutDirection(getLayoutDirection());
                    iA2 = Math.max(drawable.getMinimumHeight(), iA2);
                }
                this.f39789m = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, iA);
                this.f39791n = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, iA2);
                this.f39793o = typedArrayObtainStyledAttributes.getInt(2, 0);
                this.f39795p = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, iA3);
                this.f39797q = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, iA4);
                this.f39798r = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, iA5);
                this.f39799s = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, iA6);
                int i11 = typedArrayObtainStyledAttributes.getInt(6, -1);
                int i12 = typedArrayObtainStyledAttributes.getInt(7, -1);
                int i13 = typedArrayObtainStyledAttributes.getInt(4, -855638017);
                int i14 = typedArrayObtainStyledAttributes.getInt(13, 872415231);
                int i15 = typedArrayObtainStyledAttributes.getInt(0, -1291845888);
                int i16 = typedArrayObtainStyledAttributes.getInt(5, 872414976);
                paint.setColor(i11);
                paint6.setColor(i12);
                paint2.setColor(i13);
                paint3.setColor(i14);
                paint4.setColor(i15);
                paint5.setColor(i16);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                typedArrayObtainStyledAttributes.recycle();
                throw th2;
            }
        } else {
            this.f39789m = iA;
            this.f39791n = iA2;
            this.f39793o = 0;
            this.f39795p = iA3;
            this.f39797q = iA4;
            this.f39798r = iA5;
            this.f39799s = iA6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.f39787l = null;
        }
        StringBuilder sb2 = new StringBuilder();
        this.f39802v = sb2;
        this.f39803w = new Formatter(sb2, Locale.getDefault());
        this.f39804x = new t2.c(this, 3);
        Drawable drawable2 = this.f39787l;
        if (drawable2 != null) {
            this.f39800t = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.f39800t = (Math.max(this.f39798r, Math.max(this.f39797q, this.f39799s)) + 1) / 2;
        }
        this.G = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.F = valueAnimator;
        valueAnimator.addUpdateListener(new bc.p(this, 14));
        this.f39788l0 = -9223372036854775807L;
        this.C = -9223372036854775807L;
        this.B = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static int a(int i11, float f10) {
        return (int) ((i11 * f10) + 0.5f);
    }

    private long getPositionIncrement() {
        long j11 = this.C;
        if (j11 == -9223372036854775807L) {
            long j12 = this.f39788l0;
            if (j12 == -9223372036854775807L) {
                return 0L;
            }
            j11 = j12 / ((long) this.B);
        }
        return j11;
    }

    private String getProgressText() {
        return n2.d0.z(this.f39802v, this.f39803w, this.f39790m0);
    }

    private long getScrubberPosition() {
        Rect rect = this.f39779c;
        if (rect.width() <= 0 || this.f39788l0 == -9223372036854775807L) {
            return 0L;
        }
        return (((long) this.f39781e.width()) * this.f39788l0) / ((long) rect.width());
    }

    public final boolean b(long j11) {
        long j12 = this.f39788l0;
        if (j12 > 0) {
            long j13 = this.I ? this.J : this.f39790m0;
            long jI = n2.d0.i(j13 + j11, 0L, j12);
            if (jI != j13) {
                if (this.I) {
                    f(jI);
                } else {
                    c(jI);
                }
                e();
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final void c(long j11) {
        this.J = j11;
        this.I = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator it = this.f39805y.iterator();
        while (true) {
            while (it.hasNext()) {
                q qVar = ((h) it.next()).f39839b;
                qVar.V0 = true;
                TextView textView = qVar.f39884m0;
                if (textView != null) {
                    textView.setText(n2.d0.z(qVar.f39888o0, qVar.f39890p0, j11));
                }
                qVar.f39868b.f();
                o0 o0Var = qVar.P0;
                if (o0Var != null && qVar.X0) {
                    if (qVar.i(o0Var)) {
                        try {
                            Method method = qVar.f39877g;
                            method.getClass();
                            method.invoke(qVar.P0, Boolean.TRUE);
                        } catch (IllegalAccessException | InvocationTargetException e10) {
                            throw new RuntimeException(e10);
                        }
                    } else if (qVar.h(qVar.P0)) {
                        try {
                            Method method2 = qVar.f39880j;
                            method2.getClass();
                            method2.invoke(qVar.P0, Boolean.TRUE);
                        } catch (IllegalAccessException | InvocationTargetException e11) {
                            throw new RuntimeException(e11);
                        }
                    } else {
                        StringBuilder sb2 = new StringBuilder("Time bar scrubbing is enabled, but player is not an ExoPlayer or CompositionPlayer instance, so ignoring (because we can't enable scrubbing mode). player.class=");
                        o0 o0Var2 = qVar.P0;
                        o0Var2.getClass();
                        sb2.append(o0Var2.getClass());
                        n2.a.u(sb2.toString());
                    }
                }
                if (qVar.k(qVar.P0)) {
                    q.a(qVar, qVar.P0, j11);
                }
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00ab  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final void d(boolean z5) {
        removeCallbacks(this.f39804x);
        this.I = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        for (h hVar : this.f39805y) {
            long j11 = this.J;
            q qVar = hVar.f39839b;
            qVar.V0 = false;
            o0 o0Var = qVar.P0;
            if (o0Var != null) {
                if (!z5) {
                    q.a(qVar, o0Var, j11);
                }
                if (qVar.i(qVar.P0)) {
                    try {
                        Method method = qVar.f39877g;
                        method.getClass();
                        method.invoke(qVar.P0, Boolean.FALSE);
                    } catch (IllegalAccessException | InvocationTargetException e10) {
                        throw new RuntimeException(e10);
                    }
                } else if (qVar.h(qVar.P0)) {
                    try {
                        Method method2 = qVar.f39880j;
                        method2.getClass();
                        method2.invoke(qVar.P0, Boolean.FALSE);
                    } catch (IllegalAccessException | InvocationTargetException e11) {
                        throw new RuntimeException(e11);
                    }
                }
            }
            qVar.f39868b.g();
        }
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f39787l;
        if (drawable != null && drawable.isStateful() && drawable.setState(getDrawableState())) {
            invalidate();
        }
    }

    public final void e() {
        Rect rect = this.f39780d;
        Rect rect2 = this.f39779c;
        rect.set(rect2);
        Rect rect3 = this.f39781e;
        rect3.set(rect2);
        long j11 = this.I ? this.J : this.f39790m0;
        if (this.f39788l0 > 0) {
            rect.right = Math.min(rect2.left + ((int) ((((long) rect2.width()) * this.f39792n0) / this.f39788l0)), rect2.right);
            rect3.right = Math.min(rect2.left + ((int) ((((long) rect2.width()) * j11) / this.f39788l0)), rect2.right);
        } else {
            int i11 = rect2.left;
            rect.right = i11;
            rect3.right = i11;
        }
        invalidate(this.f39778b);
    }

    public final void f(long j11) {
        if (this.J == j11) {
            return;
        }
        this.J = j11;
        Iterator it = this.f39805y.iterator();
        while (true) {
            while (it.hasNext()) {
                q qVar = ((h) it.next()).f39839b;
                TextView textView = qVar.f39884m0;
                if (textView != null) {
                    textView.setText(n2.d0.z(qVar.f39888o0, qVar.f39890p0, j11));
                }
                if (qVar.k(qVar.P0)) {
                    q.a(qVar, qVar.P0, j11);
                }
            }
            return;
        }
    }

    public long getPreferredUpdateDelay() {
        int iWidth = (int) (this.f39779c.width() / this.A);
        if (iWidth != 0) {
            long j11 = this.f39788l0;
            if (j11 != 0 && j11 != -9223372036854775807L) {
                return j11 / ((long) iWidth);
            }
        }
        return LongCompanionObject.MAX_VALUE;
    }

    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f39787l;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        int i11;
        canvas.save();
        Rect rect = this.f39779c;
        int iHeight = rect.height();
        int iCenterY = rect.centerY() - (iHeight / 2);
        int i12 = iCenterY + iHeight;
        long j11 = this.f39788l0;
        Paint paint = this.f39784h;
        Rect rect2 = this.f39781e;
        if (j11 <= 0) {
            canvas2 = canvas;
            canvas2.drawRect(rect.left, iCenterY, rect.right, i12, paint);
        } else {
            Rect rect3 = this.f39780d;
            int i13 = rect3.left;
            int i14 = rect3.right;
            int iMax = Math.max(Math.max(rect.left, i14), rect2.right);
            int i15 = rect.right;
            if (iMax < i15) {
                canvas.drawRect(iMax, iCenterY, i15, i12, paint);
            }
            int iMax2 = Math.max(i13, rect2.right);
            if (i14 > iMax2) {
                canvas.drawRect(iMax2, iCenterY, i14, i12, this.f39783g);
            }
            if (rect2.width() > 0) {
                canvas.drawRect(rect2.left, iCenterY, rect2.right, i12, this.f39782f);
            }
            if (this.f39794o0 != 0) {
                long[] jArr = this.f39796p0;
                jArr.getClass();
                boolean[] zArr = this.q0;
                zArr.getClass();
                int i16 = this.f39795p;
                int i17 = i16 / 2;
                int i18 = 0;
                int i19 = 0;
                while (i19 < this.f39794o0) {
                    int iMin = Math.min(rect.width() - i16, Math.max(i18, ((int) ((((long) rect.width()) * n2.d0.i(jArr[i19], 0L, this.f39788l0)) / this.f39788l0)) - i17)) + rect.left;
                    int i21 = i19;
                    canvas.drawRect(iMin, iCenterY, iMin + i16, i12, zArr[i19] ? this.f39786j : this.f39785i);
                    i19 = i21 + 1;
                    i18 = i18;
                }
            }
            canvas2 = canvas;
        }
        if (this.f39788l0 > 0) {
            int iH = n2.d0.h(rect2.right, rect2.left, rect.right);
            int iCenterY2 = rect2.centerY();
            Drawable drawable = this.f39787l;
            if (drawable == null) {
                if (this.I || isFocused()) {
                    i11 = this.f39799s;
                } else {
                    i11 = isEnabled() ? this.f39797q : this.f39798r;
                }
                canvas2.drawCircle(iH, iCenterY2, (int) ((i11 * this.G) / 2.0f), this.k);
            } else {
                int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.G)) / 2;
                int intrinsicHeight = ((int) (drawable.getIntrinsicHeight() * this.G)) / 2;
                drawable.setBounds(iH - intrinsicWidth, iCenterY2 - intrinsicHeight, iH + intrinsicWidth, iCenterY2 + intrinsicHeight);
                drawable.draw(canvas2);
            }
        }
        canvas2.restore();
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z5, int i11, Rect rect) {
        super.onFocusChanged(z5, i11, rect);
        if (this.I && !z5) {
            d(false);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.f39788l0 <= 0) {
            return;
        }
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i11, KeyEvent keyEvent) {
        if (isEnabled()) {
            long positionIncrement = getPositionIncrement();
            if (i11 != 66) {
                switch (i11) {
                    case 21:
                        positionIncrement = -positionIncrement;
                    case 22:
                        if (b(positionIncrement)) {
                            t2.c cVar = this.f39804x;
                            removeCallbacks(cVar);
                            postDelayed(cVar, 1000L);
                            return true;
                        }
                        break;
                    case 23:
                        break;
                    default:
                        break;
                }
            }
            if (this.I) {
                d(false);
                return true;
            }
        }
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.view.View
    public final void onLayout(boolean z5, int i11, int i12, int i13, int i14) {
        int paddingBottom;
        int paddingBottom2;
        Rect rect;
        int i15 = i13 - i11;
        int i16 = i14 - i12;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i15 - getPaddingRight();
        int i17 = this.H ? 0 : this.f39800t;
        int i18 = this.f39793o;
        int i19 = this.f39789m;
        int i21 = this.f39791n;
        if (i18 == 1) {
            paddingBottom = (i16 - getPaddingBottom()) - i21;
            paddingBottom2 = ((i16 - getPaddingBottom()) - i19) - Math.max(i17 - (i19 / 2), 0);
        } else {
            paddingBottom = (i16 - i21) / 2;
            paddingBottom2 = (i16 - i19) / 2;
        }
        Rect rect2 = this.f39778b;
        rect2.set(paddingLeft, paddingBottom, paddingRight, i21 + paddingBottom);
        this.f39779c.set(rect2.left + i17, paddingBottom2, rect2.right - i17, i19 + paddingBottom2);
        if (Build.VERSION.SDK_INT >= 29 && ((rect = this.E) == null || rect.width() != i15 || this.E.height() != i16)) {
            Rect rect3 = new Rect(0, 0, i15, i16);
            this.E = rect3;
            setSystemGestureExclusionRects(Collections.singletonList(rect3));
        }
        e();
    }

    @Override // android.view.View
    public final void onMeasure(int i11, int i12) {
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        int i13 = this.f39791n;
        if (mode == 0) {
            size = i13;
        } else if (mode != 1073741824) {
            size = Math.min(i13, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i11), size);
        Drawable drawable = this.f39787l;
        if (drawable != null && drawable.isStateful() && drawable.setState(getDrawableState())) {
            invalidate();
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i11) {
        Drawable drawable = this.f39787l;
        if (drawable != null && drawable.setLayoutDirection(i11)) {
            invalidate();
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b1  */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z5 = false;
        if (isEnabled() && this.f39788l0 > 0) {
            int x8 = (int) motionEvent.getX();
            int y7 = (int) motionEvent.getY();
            Point point = this.f39806z;
            point.set(x8, y7);
            int i11 = point.x;
            int i12 = point.y;
            int action = motionEvent.getAction();
            Rect rect = this.f39779c;
            Rect rect2 = this.f39781e;
            if (action == 0) {
                int i13 = i11;
                if (this.f39778b.contains(i13, i12)) {
                    rect2.right = n2.d0.h(i13, rect.left, rect.right);
                    c(getScrubberPosition());
                    e();
                    invalidate();
                    return true;
                }
            } else if (action == 1) {
                if (this.I) {
                    if (motionEvent.getAction() == 3) {
                        z5 = true;
                    }
                    d(z5);
                    return true;
                }
            } else if (action != 2) {
                if (action == 3) {
                    if (this.I) {
                        if (motionEvent.getAction() == 3) {
                            z5 = true;
                        }
                        d(z5);
                        return true;
                    }
                }
            } else if (this.I) {
                if (i12 < this.f39801u) {
                    int i14 = this.D;
                    rect2.right = n2.d0.h(n2.q.c(i11, i14, 3, i14), rect.left, rect.right);
                } else {
                    this.D = i11;
                    rect2.right = n2.d0.h(i11, rect.left, rect.right);
                }
                f(getScrubberPosition());
                e();
                invalidate();
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i11, Bundle bundle) {
        if (super.performAccessibilityAction(i11, bundle)) {
            return true;
        }
        if (this.f39788l0 <= 0) {
            return false;
        }
        if (i11 == 8192) {
            if (b(-getPositionIncrement())) {
                d(false);
            }
            sendAccessibilityEvent(4);
            return true;
        }
        if (i11 != 4096) {
            return false;
        }
        if (b(getPositionIncrement())) {
            d(false);
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public void setAdMarkerColor(int i11) {
        this.f39785i.setColor(i11);
        invalidate(this.f39778b);
    }

    public void setBufferedColor(int i11) {
        this.f39783g.setColor(i11);
        invalidate(this.f39778b);
    }

    public void setBufferedPosition(long j11) {
        if (this.f39792n0 == j11) {
            return;
        }
        this.f39792n0 = j11;
        e();
    }

    public void setDuration(long j11) {
        if (this.f39788l0 == j11) {
            return;
        }
        this.f39788l0 = j11;
        if (this.I && j11 == -9223372036854775807L) {
            d(true);
        }
        e();
    }

    @Override // android.view.View
    public void setEnabled(boolean z5) {
        super.setEnabled(z5);
        if (this.I && !z5) {
            d(true);
        }
    }

    public void setKeyCountIncrement(int i11) {
        tc.b.e(i11 > 0);
        this.B = i11;
        this.C = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j11) {
        tc.b.e(j11 > 0);
        this.B = -1;
        this.C = j11;
    }

    public void setPlayedAdMarkerColor(int i11) {
        this.f39786j.setColor(i11);
        invalidate(this.f39778b);
    }

    public void setPlayedColor(int i11) {
        this.f39782f.setColor(i11);
        invalidate(this.f39778b);
    }

    public void setPosition(long j11) {
        if (this.f39790m0 == j11) {
            return;
        }
        this.f39790m0 = j11;
        setContentDescription(getProgressText());
        e();
    }

    public void setScrubberColor(int i11) {
        this.k.setColor(i11);
        invalidate(this.f39778b);
    }

    public void setUnplayedColor(int i11) {
        this.f39784h.setColor(i11);
        invalidate(this.f39778b);
    }
}
