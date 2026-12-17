package m2;

import android.graphics.Bitmap;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.util.Objects;
import kotlin.jvm.internal.IntCompanionObject;
import n2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static final String A;
    public static final String B;
    public static final String C;
    public static final String D;
    public static final String E;
    public static final String F;
    public static final String G;
    public static final String H;
    public static final String I;
    public static final String J;
    public static final String K;
    public static final String L;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f28286s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f28287t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f28288u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f28289v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f28290w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f28291x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f28292y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f28293z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f28294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Layout.Alignment f28295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Layout.Alignment f28296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bitmap f28297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f28298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f28299f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28300g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f28301h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f28302i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f28303j;
    public final float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f28304l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f28305m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f28306n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f28307o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f28308p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final float f28309q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f28310r;

    static {
        new b("", null, null, null, -3.4028235E38f, IntCompanionObject.MIN_VALUE, IntCompanionObject.MIN_VALUE, -3.4028235E38f, IntCompanionObject.MIN_VALUE, IntCompanionObject.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, IntCompanionObject.MIN_VALUE, 0.0f, 0);
        String str = d0.f29648a;
        f28286s = Integer.toString(0, 36);
        f28287t = Integer.toString(17, 36);
        f28288u = Integer.toString(1, 36);
        f28289v = Integer.toString(2, 36);
        f28290w = Integer.toString(3, 36);
        f28291x = Integer.toString(18, 36);
        f28292y = Integer.toString(4, 36);
        f28293z = Integer.toString(5, 36);
        A = Integer.toString(6, 36);
        B = Integer.toString(7, 36);
        C = Integer.toString(8, 36);
        D = Integer.toString(9, 36);
        E = Integer.toString(10, 36);
        F = Integer.toString(11, 36);
        G = Integer.toString(12, 36);
        H = Integer.toString(13, 36);
        I = Integer.toString(14, 36);
        J = Integer.toString(15, 36);
        K = Integer.toString(16, 36);
        L = Integer.toString(19, 36);
    }

    public b(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f10, int i11, int i12, float f11, int i13, int i14, float f12, float f13, float f14, boolean z5, int i15, int i16, float f15, int i17) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            tc.b.e(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.f28294a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.f28294a = charSequence.toString();
        } else {
            this.f28294a = null;
        }
        this.f28295b = alignment;
        this.f28296c = alignment2;
        this.f28297d = bitmap;
        this.f28298e = f10;
        this.f28299f = i11;
        this.f28300g = i12;
        this.f28301h = f11;
        this.f28302i = i13;
        this.f28303j = f13;
        this.k = f14;
        this.f28304l = z5;
        this.f28305m = i15;
        this.f28306n = i14;
        this.f28307o = f12;
        this.f28308p = i16;
        this.f28309q = f15;
        this.f28310r = i17;
    }

    public final a a() {
        a aVar = new a();
        aVar.f28269a = this.f28294a;
        aVar.f28270b = this.f28297d;
        aVar.f28271c = this.f28295b;
        aVar.f28272d = this.f28296c;
        aVar.f28273e = this.f28298e;
        aVar.f28274f = this.f28299f;
        aVar.f28275g = this.f28300g;
        aVar.f28276h = this.f28301h;
        aVar.f28277i = this.f28302i;
        aVar.f28278j = this.f28306n;
        aVar.k = this.f28307o;
        aVar.f28279l = this.f28303j;
        aVar.f28280m = this.k;
        aVar.f28281n = this.f28304l;
        aVar.f28282o = this.f28305m;
        aVar.f28283p = this.f28308p;
        aVar.f28284q = this.f28309q;
        aVar.f28285r = this.f28310r;
        return aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            Bitmap bitmap = bVar.f28297d;
            if (TextUtils.equals(this.f28294a, bVar.f28294a) && this.f28295b == bVar.f28295b && this.f28296c == bVar.f28296c) {
                Bitmap bitmap2 = this.f28297d;
                if (bitmap2 == null) {
                    if (bitmap == null) {
                        if (this.f28298e == bVar.f28298e && this.f28299f == bVar.f28299f && this.f28300g == bVar.f28300g && this.f28301h == bVar.f28301h && this.f28302i == bVar.f28302i && this.f28303j == bVar.f28303j && this.k == bVar.k && this.f28304l == bVar.f28304l && this.f28305m == bVar.f28305m && this.f28306n == bVar.f28306n && this.f28307o == bVar.f28307o && this.f28308p == bVar.f28308p && this.f28309q == bVar.f28309q && this.f28310r == bVar.f28310r) {
                            return true;
                        }
                    }
                } else if (bitmap != null && bitmap2.sameAs(bitmap)) {
                    if (this.f28298e == bVar.f28298e) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f28294a, this.f28295b, this.f28296c, this.f28297d, Float.valueOf(this.f28298e), Integer.valueOf(this.f28299f), Integer.valueOf(this.f28300g), Float.valueOf(this.f28301h), Integer.valueOf(this.f28302i), Float.valueOf(this.f28303j), Float.valueOf(this.k), Boolean.valueOf(this.f28304l), Integer.valueOf(this.f28305m), Integer.valueOf(this.f28306n), Float.valueOf(this.f28307o), Integer.valueOf(this.f28308p), Float.valueOf(this.f28309q), Integer.valueOf(this.f28310r));
    }
}
