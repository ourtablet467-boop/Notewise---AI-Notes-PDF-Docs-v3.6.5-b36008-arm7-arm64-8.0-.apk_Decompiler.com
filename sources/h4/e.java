package h4;

import android.graphics.Color;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final boolean[] A;
    public static final int[] B;
    public static final int[] C;
    public static final int[] D;
    public static final int[] E;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f21754v = c(2, 2, 2, 0);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f21755w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f21756x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f21757y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f21758z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f21759a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SpannableStringBuilder f21760b = new SpannableStringBuilder();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f21762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f21763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f21764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f21765g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f21766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f21767i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f21768j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f21769l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f21770m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f21771n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f21772o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f21773p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f21774q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f21775r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f21776s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f21777t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f21778u;

    static {
        int iC = c(0, 0, 0, 0);
        f21755w = iC;
        int iC2 = c(0, 0, 0, 3);
        f21756x = new int[]{0, 0, 0, 0, 0, 2, 0};
        f21757y = new int[]{0, 0, 0, 0, 0, 0, 2};
        f21758z = new int[]{3, 3, 3, 3, 3, 3, 1};
        A = new boolean[]{false, false, false, true, true, true, false};
        B = new int[]{iC, iC2, iC, iC, iC2, iC, iC};
        C = new int[]{0, 1, 2, 3, 4, 3, 4};
        D = new int[]{0, 0, 0, 0, 0, 3, 3};
        E = new int[]{iC, iC, iC, iC, iC, iC2, iC2};
    }

    public e() {
        d();
    }

    public static int c(int i11, int i12, int i13, int i14) {
        int i15;
        tc.b.h(i11, 4);
        tc.b.h(i12, 4);
        tc.b.h(i13, 4);
        tc.b.h(i14, 4);
        int i16 = 0;
        if (i14 != 0 && i14 != 1) {
            if (i14 != 2) {
                i15 = i14 != 3 ? 255 : 0;
            } else {
                i15 = 127;
            }
        }
        int i17 = i11 > 1 ? 255 : 0;
        int i18 = i12 > 1 ? 255 : 0;
        if (i13 > 1) {
            i16 = 255;
        }
        return Color.argb(i15, i17, i18, i16);
    }

    public final void a(char c8) {
        SpannableStringBuilder spannableStringBuilder = this.f21760b;
        if (c8 != '\n') {
            spannableStringBuilder.append(c8);
            return;
        }
        SpannableString spannableStringB = b();
        ArrayList arrayList = this.f21759a;
        arrayList.add(spannableStringB);
        spannableStringBuilder.clear();
        if (this.f21772o != -1) {
            this.f21772o = 0;
        }
        if (this.f21773p != -1) {
            this.f21773p = 0;
        }
        if (this.f21774q != -1) {
            this.f21774q = 0;
        }
        if (this.f21776s != -1) {
            this.f21776s = 0;
        }
        while (true) {
            if (arrayList.size() < this.f21768j && arrayList.size() < 15) {
                this.f21778u = arrayList.size();
                return;
            }
            arrayList.remove(0);
        }
    }

    public final SpannableString b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f21760b);
        int length = spannableStringBuilder.length();
        if (length > 0) {
            if (this.f21772o != -1) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.f21772o, length, 33);
            }
            if (this.f21773p != -1) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), this.f21773p, length, 33);
            }
            if (this.f21774q != -1) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f21775r), this.f21774q, length, 33);
            }
            if (this.f21776s != -1) {
                spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f21777t), this.f21776s, length, 33);
            }
        }
        return new SpannableString(spannableStringBuilder);
    }

    public final void d() {
        this.f21759a.clear();
        this.f21760b.clear();
        this.f21772o = -1;
        this.f21773p = -1;
        this.f21774q = -1;
        this.f21776s = -1;
        this.f21778u = 0;
        this.f21761c = false;
        this.f21762d = false;
        this.f21763e = 4;
        this.f21764f = false;
        this.f21765g = 0;
        this.f21766h = 0;
        this.f21767i = 0;
        this.f21768j = 15;
        this.k = 0;
        this.f21769l = 0;
        this.f21770m = 0;
        int i11 = f21755w;
        this.f21771n = i11;
        this.f21775r = f21754v;
        this.f21777t = i11;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0040  */
    /* JADX WARN: Code duplicated, block: B:17:0x0058  */
    /* JADX WARN: Code duplicated, block: B:19:0x005b  */
    public final void e(boolean z5, boolean z11) {
        int i11 = this.f21772o;
        SpannableStringBuilder spannableStringBuilder = this.f21760b;
        if (i11 != -1) {
            if (!z5) {
                spannableStringBuilder.setSpan(new StyleSpan(2), this.f21772o, spannableStringBuilder.length(), 33);
                this.f21772o = -1;
            }
            if (this.f21773p != -1) {
                if (!z11) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f21773p, spannableStringBuilder.length(), 33);
                    this.f21773p = -1;
                }
            } else if (z11) {
                this.f21773p = spannableStringBuilder.length();
            }
        }
        if (z5) {
            this.f21772o = spannableStringBuilder.length();
        }
        if (this.f21773p != -1) {
            if (!z11) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), this.f21773p, spannableStringBuilder.length(), 33);
                this.f21773p = -1;
            }
        } else if (z11) {
            this.f21773p = spannableStringBuilder.length();
        }
    }

    public final void f(int i11, int i12) {
        int i13 = this.f21774q;
        SpannableStringBuilder spannableStringBuilder = this.f21760b;
        if (i13 != -1 && this.f21775r != i11) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f21775r), this.f21774q, spannableStringBuilder.length(), 33);
        }
        if (i11 != f21754v) {
            this.f21774q = spannableStringBuilder.length();
            this.f21775r = i11;
        }
        if (this.f21776s != -1 && this.f21777t != i12) {
            spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f21777t), this.f21776s, spannableStringBuilder.length(), 33);
        }
        if (i12 != f21755w) {
            this.f21776s = spannableStringBuilder.length();
            this.f21777t = i12;
        }
    }
}
