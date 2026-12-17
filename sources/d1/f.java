package d1;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.OverScroller;
import com.huawei.hms.network.embedded.q0;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final d f16335v = new d(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f16337b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f16339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f16340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f16341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f16342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f16343h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f16344i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f16345j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public VelocityTracker f16346l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f16347m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f16348n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f16349o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final OverScroller f16350p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final e f16351q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f16352r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f16353s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ViewGroup f16354t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f16338c = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final bf.c f16355u = new bf.c(this, 9);

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public f(Context context, ViewGroup viewGroup, e eVar) {
        if (eVar == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f16354t = viewGroup;
        this.f16351q = eVar;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f16349o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f16337b = viewConfiguration.getScaledTouchSlop();
        this.f16347m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f16348n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f16350p = new OverScroller(context, f16335v);
    }

    public final void a() {
        this.f16338c = -1;
        float[] fArr = this.f16339d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f16340e, 0.0f);
            Arrays.fill(this.f16341f, 0.0f);
            Arrays.fill(this.f16342g, 0.0f);
            Arrays.fill(this.f16343h, 0);
            Arrays.fill(this.f16344i, 0);
            Arrays.fill(this.f16345j, 0);
            this.k = 0;
        }
        VelocityTracker velocityTracker = this.f16346l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f16346l = null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void b(View view, int i11) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.f16354t;
        if (parent != viewGroup) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
        }
        this.f16352r = view;
        this.f16338c = i11;
        this.f16351q.onViewCaptured(view, i11);
        m(1);
    }

    public final boolean c(View view, float f10, float f11) {
        if (view != null) {
            e eVar = this.f16351q;
            boolean z5 = eVar.getViewHorizontalDragRange(view) > 0;
            boolean z11 = eVar.getViewVerticalDragRange(view) > 0;
            if (z5 && z11) {
                float f12 = (f11 * f11) + (f10 * f10);
                int i11 = this.f16337b;
                if (f12 > i11 * i11) {
                    return true;
                }
            } else if (z5) {
                if (Math.abs(f10) > this.f16337b) {
                    return true;
                }
            } else if (z11 && Math.abs(f11) > this.f16337b) {
                return true;
            }
        }
        return false;
    }

    public final void d(int i11) {
        float[] fArr = this.f16339d;
        if (fArr != null) {
            int i12 = this.k;
            int i13 = 1 << i11;
            if ((i12 & i13) != 0) {
                fArr[i11] = 0.0f;
                this.f16340e[i11] = 0.0f;
                this.f16341f[i11] = 0.0f;
                this.f16342g[i11] = 0.0f;
                this.f16343h[i11] = 0;
                this.f16344i[i11] = 0;
                this.f16345j[i11] = 0;
                this.k = (~i13) & i12;
            }
        }
    }

    public final int e(int i11, int i12, int i13) {
        if (i11 == 0) {
            return 0;
        }
        int width = this.f16354t.getWidth();
        float f10 = width / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i11) / width) - 0.5f) * 0.47123894f)) * f10) + f10;
        int iAbs = Math.abs(i12);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i11) / i13) + 1.0f) * 256.0f), q0.f13307q);
    }

    public final boolean f() {
        if (this.f16336a == 2) {
            OverScroller overScroller = this.f16350p;
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f16352r.getLeft();
            int top = currY - this.f16352r.getTop();
            if (left != 0) {
                View view = this.f16352r;
                WeakHashMap weakHashMap = v0.q0.f41885a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.f16352r;
                WeakHashMap weakHashMap2 = v0.q0.f41885a;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f16351q.onViewPositionChanged(this.f16352r, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                this.f16354t.post(this.f16355u);
            }
        }
        return this.f16336a == 2;
    }

    public final View g(int i11, int i12) {
        ViewGroup viewGroup = this.f16354t;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(this.f16351q.getOrderedChildIndex(childCount));
            if (i11 >= childAt.getLeft() && i11 < childAt.getRight() && i12 >= childAt.getTop() && i12 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean h(int i11, int i12, int i13, int i14) {
        float f10;
        float f11;
        float f12;
        float f13;
        int left = this.f16352r.getLeft();
        int top = this.f16352r.getTop();
        int i15 = i11 - left;
        int i16 = i12 - top;
        OverScroller overScroller = this.f16350p;
        if (i15 == 0 && i16 == 0) {
            overScroller.abortAnimation();
            m(0);
            return false;
        }
        View view = this.f16352r;
        int i17 = (int) this.f16348n;
        int i18 = (int) this.f16347m;
        int iAbs = Math.abs(i13);
        if (iAbs < i17) {
            i13 = 0;
        } else if (iAbs > i18) {
            if (i13 > 0) {
                i13 = i18;
            } else {
                i13 = -i18;
            }
        }
        int iAbs2 = Math.abs(i14);
        if (iAbs2 < i17) {
            i14 = 0;
        } else if (iAbs2 > i18) {
            if (i14 > 0) {
                i14 = i18;
            } else {
                i14 = -i18;
            }
        }
        int iAbs3 = Math.abs(i15);
        int iAbs4 = Math.abs(i16);
        int iAbs5 = Math.abs(i13);
        int iAbs6 = Math.abs(i14);
        int i19 = iAbs5 + iAbs6;
        int i21 = iAbs3 + iAbs4;
        if (i13 != 0) {
            f10 = iAbs5;
            f11 = i19;
        } else {
            f10 = iAbs3;
            f11 = i21;
        }
        float f14 = f10 / f11;
        if (i14 != 0) {
            f12 = iAbs6;
            f13 = i19;
        } else {
            f12 = iAbs4;
            f13 = i21;
        }
        float f15 = f12 / f13;
        e eVar = this.f16351q;
        overScroller.startScroll(left, top, i15, i16, (int) ((e(i16, i14, eVar.getViewVerticalDragRange(view)) * f15) + (e(i15, i13, eVar.getViewHorizontalDragRange(view)) * f14)));
        m(2);
        return true;
    }

    public final void i(MotionEvent motionEvent) {
        int i11;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f16346l == null) {
            this.f16346l = VelocityTracker.obtain();
        }
        this.f16346l.addMovement(motionEvent);
        int i12 = 0;
        if (actionMasked == 0) {
            float x8 = motionEvent.getX();
            float y7 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewG = g((int) x8, (int) y7);
            k(x8, y7, pointerId);
            q(viewG, pointerId);
            int i13 = this.f16343h[pointerId];
            return;
        }
        if (actionMasked == 1) {
            if (this.f16336a == 1) {
                j();
            }
            a();
            return;
        }
        e eVar = this.f16351q;
        if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f16336a == 1) {
                    this.f16353s = true;
                    eVar.onViewReleased(this.f16352r, 0.0f, 0.0f);
                    this.f16353s = false;
                    if (this.f16336a == 1) {
                        m(0);
                    }
                }
                a();
                return;
            }
            if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x11 = motionEvent.getX(actionIndex);
                float y10 = motionEvent.getY(actionIndex);
                k(x11, y10, pointerId2);
                if (this.f16336a == 0) {
                    q(g((int) x11, (int) y10), pointerId2);
                    int i14 = this.f16343h[pointerId2];
                    return;
                }
                int i15 = (int) x11;
                int i16 = (int) y10;
                View view = this.f16352r;
                if (view != null && i15 >= view.getLeft() && i15 < view.getRight() && i16 >= view.getTop() && i16 < view.getBottom()) {
                    i12 = 1;
                }
                if (i12 != 0) {
                    q(this.f16352r, pointerId2);
                    return;
                }
                return;
            }
            if (actionMasked != 6) {
                return;
            }
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            if (this.f16336a == 1 && pointerId3 == this.f16338c) {
                int pointerCount = motionEvent.getPointerCount();
                while (true) {
                    if (i12 >= pointerCount) {
                        i11 = -1;
                        break;
                    }
                    int pointerId4 = motionEvent.getPointerId(i12);
                    if (pointerId4 != this.f16338c) {
                        View viewG2 = g((int) motionEvent.getX(i12), (int) motionEvent.getY(i12));
                        View view2 = this.f16352r;
                        if (viewG2 == view2 && q(view2, pointerId4)) {
                            i11 = this.f16338c;
                            break;
                        }
                    }
                    i12++;
                }
                if (i11 == -1) {
                    j();
                }
            }
            d(pointerId3);
            return;
        }
        if (this.f16336a == 1) {
            int i17 = this.f16338c;
            if (((this.k & (1 << i17)) != 0 ? 1 : 0) == 0) {
                return;
            }
            int iFindPointerIndex = motionEvent.findPointerIndex(i17);
            float x12 = motionEvent.getX(iFindPointerIndex);
            float y11 = motionEvent.getY(iFindPointerIndex);
            float[] fArr = this.f16341f;
            int i18 = this.f16338c;
            int i19 = (int) (x12 - fArr[i18]);
            int i21 = (int) (y11 - this.f16342g[i18]);
            int left = this.f16352r.getLeft() + i19;
            int top = this.f16352r.getTop() + i21;
            int left2 = this.f16352r.getLeft();
            int top2 = this.f16352r.getTop();
            if (i19 != 0) {
                left = eVar.clampViewPositionHorizontal(this.f16352r, left, i19);
                WeakHashMap weakHashMap = v0.q0.f41885a;
                this.f16352r.offsetLeftAndRight(left - left2);
            }
            int i22 = left;
            if (i21 != 0) {
                top = eVar.clampViewPositionVertical(this.f16352r, top, i21);
                WeakHashMap weakHashMap2 = v0.q0.f41885a;
                this.f16352r.offsetTopAndBottom(top - top2);
            }
            int i23 = top;
            if (i19 != 0 || i21 != 0) {
                this.f16351q.onViewPositionChanged(this.f16352r, i22, i23, i22 - left2, i23 - top2);
            }
            l(motionEvent);
            return;
        }
        int pointerCount2 = motionEvent.getPointerCount();
        for (int i24 = 0; i24 < pointerCount2; i24++) {
            int pointerId5 = motionEvent.getPointerId(i24);
            if ((this.k & (1 << pointerId5)) != 0) {
                float x13 = motionEvent.getX(i24);
                float y12 = motionEvent.getY(i24);
                float f10 = x13 - this.f16339d[pointerId5];
                float f11 = y12 - this.f16340e[pointerId5];
                Math.abs(f10);
                Math.abs(f11);
                int i25 = this.f16343h[pointerId5];
                Math.abs(f11);
                Math.abs(f10);
                int i26 = this.f16343h[pointerId5];
                Math.abs(f10);
                Math.abs(f11);
                int i27 = this.f16343h[pointerId5];
                Math.abs(f11);
                Math.abs(f10);
                int i28 = this.f16343h[pointerId5];
                if (this.f16336a == 1) {
                    break;
                }
                View viewG3 = g((int) x13, (int) y12);
                if (c(viewG3, f10, f11) && q(viewG3, pointerId5)) {
                    break;
                }
            }
        }
        l(motionEvent);
    }

    public final void j() {
        VelocityTracker velocityTracker = this.f16346l;
        float f10 = this.f16347m;
        velocityTracker.computeCurrentVelocity(1000, f10);
        float xVelocity = this.f16346l.getXVelocity(this.f16338c);
        float fAbs = Math.abs(xVelocity);
        float f11 = this.f16348n;
        if (fAbs < f11) {
            xVelocity = 0.0f;
        } else if (fAbs > f10) {
            if (xVelocity > 0.0f) {
                xVelocity = f10;
            } else {
                xVelocity = -f10;
            }
        }
        float yVelocity = this.f16346l.getYVelocity(this.f16338c);
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 < f11) {
            f10 = 0.0f;
        } else if (fAbs2 <= f10) {
            f10 = yVelocity;
        } else if (yVelocity <= 0.0f) {
            f10 = -f10;
        }
        this.f16353s = true;
        this.f16351q.onViewReleased(this.f16352r, xVelocity, f10);
        this.f16353s = false;
        if (this.f16336a == 1) {
            m(0);
        }
    }

    public final void k(float f10, float f11, int i11) {
        float[] fArr = this.f16339d;
        int i12 = 0;
        if (fArr == null || fArr.length <= i11) {
            int i13 = i11 + 1;
            float[] fArr2 = new float[i13];
            float[] fArr3 = new float[i13];
            float[] fArr4 = new float[i13];
            float[] fArr5 = new float[i13];
            int[] iArr = new int[i13];
            int[] iArr2 = new int[i13];
            int[] iArr3 = new int[i13];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f16340e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f16341f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f16342g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f16343h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f16344i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f16345j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f16339d = fArr2;
            this.f16340e = fArr3;
            this.f16341f = fArr4;
            this.f16342g = fArr5;
            this.f16343h = iArr;
            this.f16344i = iArr2;
            this.f16345j = iArr3;
        }
        float[] fArr9 = this.f16339d;
        this.f16341f[i11] = f10;
        fArr9[i11] = f10;
        float[] fArr10 = this.f16340e;
        this.f16342g[i11] = f11;
        fArr10[i11] = f11;
        int[] iArr7 = this.f16343h;
        int i14 = (int) f10;
        int i15 = (int) f11;
        ViewGroup viewGroup = this.f16354t;
        int left = viewGroup.getLeft();
        int i16 = this.f16349o;
        if (i14 < left + i16) {
            i12 = 1;
        }
        if (i15 < viewGroup.getTop() + i16) {
            i12 |= 4;
        }
        if (i14 > viewGroup.getRight() - i16) {
            i12 |= 2;
        }
        if (i15 > viewGroup.getBottom() - i16) {
            i12 |= 8;
        }
        iArr7[i11] = i12;
        this.k |= 1 << i11;
    }

    public final void l(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i11 = 0; i11 < pointerCount; i11++) {
            int pointerId = motionEvent.getPointerId(i11);
            if ((this.k & (1 << pointerId)) != 0) {
                float x8 = motionEvent.getX(i11);
                float y7 = motionEvent.getY(i11);
                this.f16341f[pointerId] = x8;
                this.f16342g[pointerId] = y7;
            }
        }
    }

    public final void m(int i11) {
        this.f16354t.removeCallbacks(this.f16355u);
        if (this.f16336a != i11) {
            this.f16336a = i11;
            this.f16351q.onViewDragStateChanged(i11);
            if (this.f16336a == 0) {
                this.f16352r = null;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final boolean n(int i11, int i12) {
        if (this.f16353s) {
            return h(i11, i12, (int) this.f16346l.getXVelocity(this.f16338c), (int) this.f16346l.getYVelocity(this.f16338c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:60:0x011b  */
    public final boolean o(MotionEvent motionEvent) {
        View viewG;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f16346l == null) {
            this.f16346l = VelocityTracker.obtain();
        }
        this.f16346l.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x8 = motionEvent.getX();
            float y7 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            k(x8, y7, pointerId);
            View viewG2 = g((int) x8, (int) y7);
            if (viewG2 == this.f16352r && this.f16336a == 2) {
                q(viewG2, pointerId);
            }
            int i11 = this.f16343h[pointerId];
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x11 = motionEvent.getX(actionIndex);
                float y10 = motionEvent.getY(actionIndex);
                k(x11, y10, pointerId2);
                int i12 = this.f16336a;
                if (i12 == 0) {
                    int i13 = this.f16343h[pointerId2];
                } else if (i12 == 2 && (viewG = g((int) x11, (int) y10)) == this.f16352r) {
                    q(viewG, pointerId2);
                }
            } else if (actionMasked == 6) {
                d(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f16339d != null && this.f16340e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i14 = 0; i14 < pointerCount; i14++) {
                int pointerId3 = motionEvent.getPointerId(i14);
                if ((this.k & (1 << pointerId3)) != 0) {
                    float x12 = motionEvent.getX(i14);
                    float y11 = motionEvent.getY(i14);
                    float f10 = x12 - this.f16339d[pointerId3];
                    float f11 = y11 - this.f16340e[pointerId3];
                    View viewG3 = g((int) x12, (int) y11);
                    boolean z5 = viewG3 != null && c(viewG3, f10, f11);
                    if (!z5) {
                        Math.abs(f10);
                        Math.abs(f11);
                        int i15 = this.f16343h[pointerId3];
                        Math.abs(f11);
                        Math.abs(f10);
                        int i16 = this.f16343h[pointerId3];
                        Math.abs(f10);
                        Math.abs(f11);
                        int i17 = this.f16343h[pointerId3];
                        Math.abs(f11);
                        Math.abs(f10);
                        int i18 = this.f16343h[pointerId3];
                        if (this.f16336a != 1) {
                            break;
                        }
                    } else {
                        int left = viewG3.getLeft();
                        int i19 = (int) f10;
                        e eVar = this.f16351q;
                        int iClampViewPositionHorizontal = eVar.clampViewPositionHorizontal(viewG3, left + i19, i19);
                        int top = viewG3.getTop();
                        int i21 = (int) f11;
                        int iClampViewPositionVertical = eVar.clampViewPositionVertical(viewG3, top + i21, i21);
                        int viewHorizontalDragRange = eVar.getViewHorizontalDragRange(viewG3);
                        int viewVerticalDragRange = eVar.getViewVerticalDragRange(viewG3);
                        if ((viewHorizontalDragRange == 0 || (viewHorizontalDragRange > 0 && iClampViewPositionHorizontal == left)) && (viewVerticalDragRange == 0 || (viewVerticalDragRange > 0 && iClampViewPositionVertical == top))) {
                            break;
                        }
                        Math.abs(f10);
                        Math.abs(f11);
                        int i110 = this.f16343h[pointerId3];
                        Math.abs(f11);
                        Math.abs(f10);
                        int i111 = this.f16343h[pointerId3];
                        Math.abs(f10);
                        Math.abs(f11);
                        int i112 = this.f16343h[pointerId3];
                        Math.abs(f11);
                        Math.abs(f10);
                        int i113 = this.f16343h[pointerId3];
                        if (this.f16336a != 1 || (z5 && q(viewG3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            l(motionEvent);
        }
        return this.f16336a == 1;
    }

    public final boolean p(View view, int i11, int i12) {
        this.f16352r = view;
        this.f16338c = -1;
        boolean zH = h(i11, i12, 0, 0);
        if (!zH && this.f16336a == 0 && this.f16352r != null) {
            this.f16352r = null;
        }
        return zH;
    }

    public final boolean q(View view, int i11) {
        if (view == this.f16352r && this.f16338c == i11) {
            return true;
        }
        if (view == null || !this.f16351q.tryCaptureView(view, i11)) {
            return false;
        }
        this.f16338c = i11;
        b(view, i11);
        return true;
    }
}
