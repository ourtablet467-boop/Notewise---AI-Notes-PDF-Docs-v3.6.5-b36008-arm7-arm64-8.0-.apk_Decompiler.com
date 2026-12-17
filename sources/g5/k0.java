package g5;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f20078a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RecyclerView f20079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.recyclerview.widget.a f20080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f20081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f20083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f3.e f20084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinearInterpolator f20085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DecelerateInterpolator f20086i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public PointF f20087j;
    public final DisplayMetrics k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f20088l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f20089m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f20090n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f20091o;

    public k0(Context context) {
        f3.e eVar = new f3.e();
        eVar.f18929d = -1;
        eVar.f18930e = false;
        eVar.f18926a = 0;
        eVar.f18927b = 0;
        eVar.f18928c = IntCompanionObject.MIN_VALUE;
        eVar.f18931f = null;
        this.f20084g = eVar;
        this.f20085h = new LinearInterpolator();
        this.f20086i = new DecelerateInterpolator();
        this.f20088l = false;
        this.f20090n = 0;
        this.f20091o = 0;
        this.k = context.getResources().getDisplayMetrics();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static int a(int i11, int i12, int i13, int i14, int i15) {
        if (i15 == -1) {
            return i13 - i11;
        }
        if (i15 != 0) {
            if (i15 == 1) {
                return i14 - i12;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i16 = i13 - i11;
        if (i16 > 0) {
            return i16;
        }
        int i17 = i14 - i12;
        if (i17 < 0) {
            return i17;
        }
        return 0;
    }

    public int b(View view, int i11) {
        androidx.recyclerview.widget.a aVar = this.f20080c;
        if (aVar == null || !aVar.e()) {
            return 0;
        }
        d1 d1Var = (d1) view.getLayoutParams();
        return a(androidx.recyclerview.widget.a.B(view) - ((ViewGroup.MarginLayoutParams) d1Var).leftMargin, androidx.recyclerview.widget.a.E(view) + ((ViewGroup.MarginLayoutParams) d1Var).rightMargin, aVar.I(), aVar.f1278n - aVar.J(), i11);
    }

    public int c(View view, int i11) {
        androidx.recyclerview.widget.a aVar = this.f20080c;
        if (aVar == null || !aVar.f()) {
            return 0;
        }
        d1 d1Var = (d1) view.getLayoutParams();
        return a(androidx.recyclerview.widget.a.F(view) - ((ViewGroup.MarginLayoutParams) d1Var).topMargin, androidx.recyclerview.widget.a.z(view) + ((ViewGroup.MarginLayoutParams) d1Var).bottomMargin, aVar.K(), aVar.f1279o - aVar.H(), i11);
    }

    public float d(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int e(int i11) {
        float fAbs = Math.abs(i11);
        if (!this.f20088l) {
            this.f20089m = d(this.k);
            this.f20088l = true;
        }
        return (int) Math.ceil(fAbs * this.f20089m);
    }

    public PointF f(int i11) {
        Object obj = this.f20080c;
        if (obj instanceof n1) {
            return ((n1) obj).a(i11);
        }
        return null;
    }

    public final void g(int i11, int i12) {
        PointF pointFF;
        RecyclerView recyclerView = this.f20079b;
        int iD = -1;
        if (this.f20078a == -1 || recyclerView == null) {
            i();
        }
        if (this.f20081d && this.f20083f == null && this.f20080c != null && (pointFF = f(this.f20078a)) != null) {
            float f10 = pointFF.x;
            if (f10 != 0.0f || pointFF.y != 0.0f) {
                recyclerView.i0(null, (int) Math.signum(f10), (int) Math.signum(pointFF.y));
            }
        }
        boolean z5 = false;
        this.f20081d = false;
        View view = this.f20083f;
        f3.e eVar = this.f20084g;
        if (view != null) {
            this.f20079b.getClass();
            s1 s1VarO = RecyclerView.O(view);
            if (s1VarO != null) {
                iD = s1VarO.d();
            }
            if (iD == this.f20078a) {
                View view2 = this.f20083f;
                o1 o1Var = recyclerView.G0;
                h(view2, eVar);
                eVar.c(recyclerView);
                i();
            } else {
                this.f20083f = null;
            }
        }
        if (this.f20082e) {
            o1 o1Var2 = recyclerView.G0;
            if (this.f20079b.f1232o.w() == 0) {
                i();
            } else {
                int i13 = this.f20090n;
                int i14 = i13 - i11;
                if (i13 * i14 <= 0) {
                    i14 = 0;
                }
                this.f20090n = i14;
                int i15 = this.f20091o;
                int i16 = i15 - i12;
                if (i15 * i16 <= 0) {
                    i16 = 0;
                }
                this.f20091o = i16;
                if (i14 == 0 && i16 == 0) {
                    PointF pointFF2 = f(this.f20078a);
                    if (pointFF2 != null) {
                        float f11 = pointFF2.x;
                        if (f11 != 0.0f || pointFF2.y != 0.0f) {
                            float f12 = pointFF2.y;
                            float fSqrt = (float) Math.sqrt((f12 * f12) + (f11 * f11));
                            float f13 = pointFF2.x / fSqrt;
                            pointFF2.x = f13;
                            float f14 = pointFF2.y / fSqrt;
                            pointFF2.y = f14;
                            this.f20087j = pointFF2;
                            this.f20090n = (int) (f13 * 10000.0f);
                            this.f20091o = (int) (f14 * 10000.0f);
                            int iE = e(10000);
                            int i17 = (int) (this.f20090n * 1.2f);
                            int i18 = (int) (this.f20091o * 1.2f);
                            eVar.f18926a = i17;
                            eVar.f18927b = i18;
                            eVar.f18928c = (int) (iE * 1.2f);
                            eVar.f18931f = this.f20085h;
                            eVar.f18930e = true;
                        }
                    }
                    eVar.f18929d = this.f20078a;
                    i();
                }
            }
            if (eVar.f18929d >= 0) {
                z5 = true;
            }
            eVar.c(recyclerView);
            if (z5 && this.f20082e) {
                this.f20081d = true;
                recyclerView.D0.b();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0037  */
    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0041 A[PHI: r1
      0x0041: PHI (r1v1 int) = (r1v0 int), (r1v12 int) binds: [B:14:0x002c, B:21:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    public void h(View view, f3.e eVar) {
        int i11;
        int iB;
        PointF pointF;
        int iC;
        int iCeil;
        float f10;
        PointF pointF2 = this.f20087j;
        int i12 = 0;
        if (pointF2 != null) {
            float f11 = pointF2.x;
            if (f11 != 0.0f) {
                i11 = f11 > 0.0f ? 1 : -1;
            }
            iB = b(view, i11);
            pointF = this.f20087j;
            if (pointF != null) {
                f10 = pointF.y;
                if (f10 != 0.0f) {
                    if (f10 > 0.0f) {
                        i12 = 1;
                    } else {
                        i12 = -1;
                    }
                }
            }
            iC = c(view, i12);
            iCeil = (int) Math.ceil(((double) e((int) Math.sqrt((iC * iC) + (iB * iB)))) / 0.3356d);
            if (iCeil > 0) {
                eVar.f18926a = -iB;
                eVar.f18927b = -iC;
                eVar.f18928c = iCeil;
                eVar.f18931f = this.f20086i;
                eVar.f18930e = true;
            }
        }
        i11 = 0;
        iB = b(view, i11);
        pointF = this.f20087j;
        if (pointF != null) {
            f10 = pointF.y;
            if (f10 != 0.0f) {
                if (f10 > 0.0f) {
                    i12 = 1;
                } else {
                    i12 = -1;
                }
            }
        }
        iC = c(view, i12);
        iCeil = (int) Math.ceil(((double) e((int) Math.sqrt((iC * iC) + (iB * iB)))) / 0.3356d);
        if (iCeil > 0) {
            eVar.f18926a = -iB;
            eVar.f18927b = -iC;
            eVar.f18928c = iCeil;
            eVar.f18931f = this.f20086i;
            eVar.f18930e = true;
        }
    }

    public final void i() {
        if (this.f20082e) {
            this.f20082e = false;
            this.f20091o = 0;
            this.f20090n = 0;
            this.f20087j = null;
            this.f20079b.G0.f20130a = -1;
            this.f20083f = null;
            this.f20078a = -1;
            this.f20081d = false;
            androidx.recyclerview.widget.a aVar = this.f20080c;
            if (aVar.f1270e == this) {
                aVar.f1270e = null;
            }
            this.f20080c = null;
            this.f20079b = null;
        }
    }
}
