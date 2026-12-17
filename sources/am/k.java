package am;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.util.TypedValue;
import android.view.View;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import la.d7;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class k {
    public final int A;
    public final y B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final float G;
    public float H;
    public View I;
    public boolean J;
    public final boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public final long O;
    public androidx.lifecycle.w P;
    public final int Q;
    public final int R;
    public r S;
    public final em.a T;
    public final long U;
    public final t V;
    public final int W;
    public final boolean X;
    public final int Y;
    public final boolean Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f429a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final boolean f430a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f431b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final boolean f432b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f433c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final boolean f434c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f437f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f438g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f439h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f440i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f441j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f442l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f443m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f444n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f445o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public d f446p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final c f447q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b f448r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f449s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f450t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f451u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f452v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f453w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f454x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float f455y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final float f456z;

    public k(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f429a = IntCompanionObject.MIN_VALUE;
        this.f431b = new Point(Resources.getSystem().getDisplayMetrics().widthPixels, Resources.getSystem().getDisplayMetrics().heightPixels).x;
        this.f433c = IntCompanionObject.MIN_VALUE;
        this.f441j = true;
        this.k = IntCompanionObject.MIN_VALUE;
        this.f442l = d7.a(TypedValue.applyDimension(1, 12, Resources.getSystem().getDisplayMetrics()));
        this.f443m = IntCompanionObject.MIN_VALUE;
        this.f444n = IntCompanionObject.MIN_VALUE;
        this.f445o = 0.5f;
        this.f446p = d.f416b;
        this.f447q = c.f405b;
        this.f448r = b.f399c;
        this.f449s = 2.5f;
        this.f450t = -16777216;
        this.f451u = TypedValue.applyDimension(1, 5.0f, Resources.getSystem().getDisplayMetrics());
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        this.f452v = "";
        int i11 = -1;
        this.f453w = -1;
        this.f454x = 12.0f;
        this.f455y = 12.0f;
        this.f456z = 12.0f + 1;
        this.A = 17;
        this.B = y.f496b;
        float f10 = 28;
        this.C = d7.a(TypedValue.applyDimension(1, f10, Resources.getSystem().getDisplayMetrics()));
        this.D = d7.a(TypedValue.applyDimension(1, f10, Resources.getSystem().getDisplayMetrics()));
        this.E = d7.a(TypedValue.applyDimension(1, 8, Resources.getSystem().getDisplayMetrics()));
        this.F = IntCompanionObject.MIN_VALUE;
        this.G = 1.0f;
        this.H = TypedValue.applyDimension(1, 2.0f, Resources.getSystem().getDisplayMetrics());
        this.J = true;
        this.K = true;
        this.M = true;
        this.O = -1L;
        this.Q = IntCompanionObject.MIN_VALUE;
        this.R = IntCompanionObject.MIN_VALUE;
        this.S = r.f478b;
        this.T = em.a.f18146b;
        this.U = 500L;
        this.V = t.f482b;
        this.W = IntCompanionObject.MIN_VALUE;
        boolean z5 = context.getResources().getConfiguration().getLayoutDirection() == 1;
        this.X = z5;
        if (!z5) {
            i11 = 1;
        }
        this.Y = i11;
        this.Z = true;
        this.f430a0 = true;
        this.f432b0 = true;
        this.f434c0 = true;
    }

    public final /* synthetic */ int a() {
        int i11 = this.f444n;
        return i11 != Integer.MIN_VALUE ? i11 : this.f442l;
    }

    public final /* synthetic */ int b() {
        int i11 = this.f443m;
        return i11 != Integer.MIN_VALUE ? i11 : this.f442l;
    }

    public final void c() {
        this.f433c = d7.a(TypedValue.applyDimension(1, IntCompanionObject.MIN_VALUE, Resources.getSystem().getDisplayMetrics()));
    }

    public final void d() {
        this.f429a = d7.a(TypedValue.applyDimension(1, IntCompanionObject.MIN_VALUE, Resources.getSystem().getDisplayMetrics()));
    }
}
