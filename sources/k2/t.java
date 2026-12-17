package k2;

import android.text.TextUtils;
import com.huawei.hms.feature.dynamic.ModuleCopy;
import com.huawei.hms.network.embedded.b2;
import com.huawei.hms.network.embedded.p9;
import com.huawei.hms.network.inner.api.PolicyNetworkService;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t {
    public final int A;
    public final float B;
    public final byte[] C;
    public final int D;
    public final j E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public int Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final uc.f1 f25623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f25624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f25625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f25626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f25627g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f25628h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f25629i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f25630j;
    public final String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h0 f25631l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f25632m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f25633n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f25634o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f25635p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f25636q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List f25637r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final o f25638s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f25639t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f25640u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f25641v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f25642w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f25643x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f25644y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final float f25645z;

    static {
        new s().a();
        n2.d0.F(0);
        n2.d0.F(1);
        n2.d0.F(2);
        n2.d0.F(3);
        n2.d0.F(4);
        a.b0(5, 6, 7, 8, 9);
        a.b0(10, 11, 12, 13, 14);
        a.b0(15, 16, 17, 18, 19);
        a.b0(20, 21, 22, 23, 24);
        a.b0(25, 26, 27, 28, 29);
        a.b0(30, 31, 32, 33, 34);
        n2.d0.F(35);
        n2.d0.F(36);
        n2.d0.F(37);
    }

    public t(s sVar) {
        boolean z5;
        String str;
        this.f25621a = sVar.f25579a;
        String strL = n2.d0.L(sVar.f25582d);
        this.f25624d = strL;
        int i11 = 0;
        if (sVar.f25581c.isEmpty() && sVar.f25580b != null) {
            u uVar = new u(strL, sVar.f25580b);
            int i12 = uc.f1.f41183c;
            this.f25623c = new uc.d1(uVar);
            this.f25622b = sVar.f25580b;
        } else if (sVar.f25581c.isEmpty() || sVar.f25580b != null) {
            if (!sVar.f25581c.isEmpty() || sVar.f25580b != null) {
                int i13 = 0;
                while (true) {
                    if (i13 >= sVar.f25581c.size()) {
                        z5 = false;
                        break;
                    } else if (!((u) sVar.f25581c.get(i13)).f25648b.equals(sVar.f25580b)) {
                        i13++;
                    }
                }
                tc.b.q(z5);
                this.f25623c = sVar.f25581c;
                this.f25622b = sVar.f25580b;
            }
            z5 = true;
            tc.b.q(z5);
            this.f25623c = sVar.f25581c;
            this.f25622b = sVar.f25580b;
        } else {
            uc.f1 f1Var = sVar.f25581c;
            this.f25623c = f1Var;
            int size = f1Var.size();
            int i14 = 0;
            while (true) {
                if (i14 >= size) {
                    str = ((u) f1Var.get(0)).f25648b;
                    break;
                }
                Object obj = f1Var.get(i14);
                i14++;
                u uVar2 = (u) obj;
                if (TextUtils.equals(uVar2.f25647a, strL)) {
                    str = uVar2.f25648b;
                    break;
                }
            }
            this.f25622b = str;
        }
        this.f25625e = sVar.f25583e;
        tc.b.p("Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set", sVar.f25585g == 0 || (sVar.f25584f & b2.f11821e) != 0);
        this.f25626f = sVar.f25584f;
        this.f25627g = sVar.f25585g;
        int i15 = sVar.f25586h;
        this.f25628h = i15;
        int i16 = sVar.f25587i;
        this.f25629i = i16;
        this.f25630j = i16 != -1 ? i16 : i15;
        this.k = sVar.f25588j;
        this.f25631l = sVar.k;
        this.f25632m = sVar.f25589l;
        this.f25633n = sVar.f25590m;
        this.f25634o = sVar.f25591n;
        this.f25635p = sVar.f25592o;
        this.f25636q = sVar.f25593p;
        List list = sVar.f25594q;
        this.f25637r = list == null ? Collections.EMPTY_LIST : list;
        o oVar = sVar.f25595r;
        this.f25638s = oVar;
        this.f25639t = sVar.f25596s;
        this.f25640u = sVar.f25597t;
        this.f25641v = sVar.f25598u;
        this.f25642w = sVar.f25599v;
        this.f25643x = sVar.f25600w;
        this.f25644y = sVar.f25601x;
        this.f25645z = sVar.f25602y;
        int i17 = sVar.f25603z;
        this.A = i17 == -1 ? 0 : i17;
        float f10 = sVar.A;
        this.B = f10 == -1.0f ? 1.0f : f10;
        this.C = sVar.B;
        this.D = sVar.C;
        this.E = sVar.D;
        this.F = sVar.E;
        this.G = sVar.F;
        this.H = sVar.G;
        this.I = sVar.H;
        int i18 = sVar.I;
        this.J = i18 == -1 ? 0 : i18;
        int i19 = sVar.J;
        if (i19 != -1) {
            i11 = i19;
        }
        this.K = i11;
        this.L = sVar.K;
        this.M = sVar.L;
        this.N = sVar.M;
        this.O = sVar.N;
        int i21 = sVar.O;
        if (i21 != 0 || oVar == null) {
            this.P = i21;
        } else {
            this.P = 1;
        }
    }

    public static String c(t tVar) {
        int i11;
        String str;
        String str2;
        if (tVar == null) {
            return "null";
        }
        int i12 = tVar.f25625e;
        uc.f1 f1Var = tVar.f25623c;
        String str3 = tVar.f25624d;
        int i13 = tVar.H;
        int i14 = tVar.G;
        int i15 = tVar.F;
        float f10 = tVar.f25645z;
        j jVar = tVar.E;
        float f11 = tVar.B;
        int i16 = tVar.f25644y;
        int i17 = tVar.f25643x;
        int i18 = tVar.f25642w;
        int i19 = tVar.f25641v;
        o oVar = tVar.f25638s;
        String str4 = tVar.k;
        int i21 = tVar.f25630j;
        String str5 = tVar.f25632m;
        String str6 = tVar.f25633n;
        int i22 = tVar.f25626f;
        g60.u uVar = new g60.u(String.valueOf(','), 4);
        StringBuilder sbC = z.d.c("id=");
        sbC.append(tVar.f25621a);
        sbC.append(", mimeType=");
        sbC.append(tVar.f25634o);
        if (str6 != null) {
            sbC.append(", container=");
            sbC.append(str6);
        }
        if (str5 != null) {
            sbC.append(", primaryGroupId=");
            sbC.append(str5);
        }
        if (i21 != -1) {
            sbC.append(", bitrate=");
            sbC.append(i21);
        }
        if (str4 != null) {
            sbC.append(", codecs=");
            sbC.append(str4);
        }
        if (oVar != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (int i23 = 0; i23 < oVar.f25566e; i23++) {
                UUID uuid = oVar.f25563b[i23].f25550c;
                if (uuid.equals(i.f25525b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(i.f25526c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(i.f25528e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(i.f25527d)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(i.f25524a)) {
                    linkedHashSet.add("universal");
                } else {
                    linkedHashSet.add("unknown (" + uuid + ")");
                }
            }
            sbC.append(", drm=[");
            uVar.b(sbC, linkedHashSet.iterator());
            sbC.append(']');
        }
        if (i19 != -1 && i18 != -1) {
            sbC.append(", res=");
            sbC.append(i19);
            sbC.append("x");
            sbC.append(i18);
        }
        if (i17 != -1 && i16 != -1) {
            sbC.append(", decRes=");
            sbC.append(i17);
            sbC.append("x");
            sbC.append(i16);
        }
        double d11 = f11;
        int i24 = xc.c.f45216a;
        if (Math.copySign(d11 - 1.0d, 1.0d) > 0.001d && d11 != 1.0d && (!Double.isNaN(d11) || !Double.isNaN(1.0d))) {
            sbC.append(", par=");
            Object[] objArr = {Float.valueOf(f11)};
            String str7 = n2.d0.f29648a;
            sbC.append(String.format(Locale.US, "%.3f", objArr));
        }
        if (jVar != null) {
            int i25 = jVar.f25537f;
            int i26 = jVar.f25536e;
            if ((i26 != -1 && i25 != -1) || jVar.d()) {
                sbC.append(", color=");
                if (jVar.d()) {
                    String strB = j.b(jVar.f25532a);
                    String strA = j.a(jVar.f25533b);
                    String strC = j.c(jVar.f25534c);
                    Locale locale = Locale.US;
                    str2 = strB + AgentHeaderCreator.AGENT_DIVIDER + strA + AgentHeaderCreator.AGENT_DIVIDER + strC;
                } else {
                    str2 = "NA/NA/NA";
                }
                sbC.append(str2 + AgentHeaderCreator.AGENT_DIVIDER + ((i26 == -1 || i25 == -1) ? "NA/NA" : i26 + AgentHeaderCreator.AGENT_DIVIDER + i25));
            }
        }
        if (f10 != -1.0f) {
            sbC.append(", fps=");
            sbC.append(f10);
        }
        if (i15 != -1) {
            sbC.append(", maxSubLayers=");
            sbC.append(i15);
        }
        if (i14 != -1) {
            sbC.append(", channels=");
            sbC.append(i14);
        }
        if (i13 != -1) {
            sbC.append(", sample_rate=");
            sbC.append(i13);
        }
        if (str3 != null) {
            sbC.append(", language=");
            sbC.append(str3);
        }
        if (!f1Var.isEmpty()) {
            sbC.append(", labels=[");
            uVar.b(sbC, uc.c0.K(f1Var, new r(0)).iterator());
            sbC.append("]");
        }
        if (i12 != 0) {
            sbC.append(", selectionFlags=[");
            String str8 = n2.d0.f29648a;
            ArrayList arrayList = new ArrayList();
            if ((i12 & 4) != 0) {
                arrayList.add("auto");
            }
            if ((i12 & 1) != 0) {
                arrayList.add(PolicyNetworkService.ProfileConstants.DEFAULT);
            }
            if ((i12 & 2) != 0) {
                arrayList.add("forced");
            }
            uVar.b(sbC, arrayList.iterator());
            sbC.append("]");
        }
        if (i22 != 0) {
            sbC.append(", roleFlags=[");
            String str9 = n2.d0.f29648a;
            ArrayList arrayList2 = new ArrayList();
            if ((i22 & 1) != 0) {
                arrayList2.add("main");
            }
            if ((i22 & 2) != 0) {
                arrayList2.add("alt");
            }
            if ((i22 & 4) != 0) {
                arrayList2.add("supplementary");
            }
            if ((i22 & 8) != 0) {
                arrayList2.add("commentary");
            }
            if ((i22 & 16) != 0) {
                arrayList2.add("dub");
            }
            if ((i22 & 32) != 0) {
                arrayList2.add("emergency");
            }
            if ((i22 & 64) != 0) {
                arrayList2.add("caption");
            }
            i11 = i22;
            if ((i11 & 128) != 0) {
                arrayList2.add("subtitle");
            }
            if ((i11 & 256) != 0) {
                arrayList2.add("sign");
            }
            if ((i11 & 512) != 0) {
                arrayList2.add("describes-video");
            }
            if ((i11 & 1024) != 0) {
                arrayList2.add("describes-music");
            }
            if ((i11 & ModuleCopy.f10510b) != 0) {
                arrayList2.add("enhanced-intelligibility");
            }
            if ((i11 & p9.b.k) != 0) {
                arrayList2.add("transcribes-dialog");
            }
            if ((i11 & 8192) != 0) {
                arrayList2.add("easy-read");
            }
            if ((i11 & 16384) != 0) {
                arrayList2.add("trick-play");
            }
            if ((i11 & b2.f11821e) != 0) {
                arrayList2.add("auxiliary");
            }
            uVar.b(sbC, arrayList2.iterator());
            sbC.append("]");
        } else {
            i11 = i22;
        }
        if ((i11 & b2.f11821e) != 0) {
            sbC.append(", auxiliaryTrackType=");
            int i27 = tVar.f25627g;
            String str10 = n2.d0.f29648a;
            if (i27 == 0) {
                str = "undefined";
            } else if (i27 == 1) {
                str = "original";
            } else if (i27 == 2) {
                str = "depth-linear";
            } else if (i27 == 3) {
                str = "depth-inverse";
            } else {
                if (i27 != 4) {
                    throw new IllegalStateException("Unsupported auxiliary track type");
                }
                str = "depth metadata";
            }
            sbC.append(str);
        }
        return sbC.toString();
    }

    public final s a() {
        s sVar = new s();
        sVar.f25579a = this.f25621a;
        sVar.f25580b = this.f25622b;
        sVar.f25581c = this.f25623c;
        sVar.f25582d = this.f25624d;
        sVar.f25583e = this.f25625e;
        sVar.f25584f = this.f25626f;
        sVar.f25586h = this.f25628h;
        sVar.f25587i = this.f25629i;
        sVar.f25588j = this.k;
        sVar.k = this.f25631l;
        sVar.f25589l = this.f25632m;
        sVar.f25590m = this.f25633n;
        sVar.f25591n = this.f25634o;
        sVar.f25592o = this.f25635p;
        sVar.f25593p = this.f25636q;
        sVar.f25594q = this.f25637r;
        sVar.f25595r = this.f25638s;
        sVar.f25596s = this.f25639t;
        sVar.f25597t = this.f25640u;
        sVar.f25598u = this.f25641v;
        sVar.f25599v = this.f25642w;
        sVar.f25600w = this.f25643x;
        sVar.f25601x = this.f25644y;
        sVar.f25602y = this.f25645z;
        sVar.f25603z = this.A;
        sVar.A = this.B;
        sVar.B = this.C;
        sVar.C = this.D;
        sVar.D = this.E;
        sVar.E = this.F;
        sVar.F = this.G;
        sVar.G = this.H;
        sVar.H = this.I;
        sVar.I = this.J;
        sVar.J = this.K;
        sVar.K = this.L;
        sVar.L = this.M;
        sVar.M = this.N;
        sVar.N = this.O;
        sVar.O = this.P;
        return sVar;
    }

    public final boolean b(t tVar) {
        List list = this.f25637r;
        if (list.size() != tVar.f25637r.size()) {
            return false;
        }
        for (int i11 = 0; i11 < list.size(); i11++) {
            if (!Arrays.equals((byte[]) list.get(i11), (byte[]) tVar.f25637r.get(i11))) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        int i11;
        if (this == obj) {
            return true;
        }
        if (obj != null && t.class == obj.getClass()) {
            t tVar = (t) obj;
            int i12 = this.Q;
            if ((i12 == 0 || (i11 = tVar.Q) == 0 || i12 == i11) && this.f25625e == tVar.f25625e && this.f25626f == tVar.f25626f && this.f25627g == tVar.f25627g && this.f25628h == tVar.f25628h && this.f25629i == tVar.f25629i && this.f25635p == tVar.f25635p && this.f25639t == tVar.f25639t && this.f25641v == tVar.f25641v && this.f25642w == tVar.f25642w && this.f25643x == tVar.f25643x && this.f25644y == tVar.f25644y && this.A == tVar.A && this.D == tVar.D && this.F == tVar.F && this.G == tVar.G && this.H == tVar.H && this.I == tVar.I && this.J == tVar.J && this.K == tVar.K && this.L == tVar.L && this.N == tVar.N && this.O == tVar.O && this.P == tVar.P && Float.compare(this.f25645z, tVar.f25645z) == 0 && Float.compare(this.B, tVar.B) == 0 && Objects.equals(this.f25621a, tVar.f25621a) && Objects.equals(this.f25622b, tVar.f25622b) && this.f25623c.equals(tVar.f25623c) && Objects.equals(this.k, tVar.k) && Objects.equals(this.f25632m, tVar.f25632m) && Objects.equals(this.f25633n, tVar.f25633n) && Objects.equals(this.f25634o, tVar.f25634o) && Objects.equals(this.f25624d, tVar.f25624d) && Arrays.equals(this.C, tVar.C) && Objects.equals(this.f25631l, tVar.f25631l) && Objects.equals(this.E, tVar.E) && Objects.equals(this.f25638s, tVar.f25638s) && b(tVar)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.Q == 0) {
            int iHashCode = 0;
            String str = this.f25621a;
            int iHashCode2 = (527 + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f25622b;
            int iHashCode3 = (this.f25623c.hashCode() + ((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
            String str3 = this.f25624d;
            int iHashCode4 = (((((((((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f25625e) * 31) + this.f25626f) * 31) + this.f25627g) * 31) + this.f25628h) * 31) + this.f25629i) * 31;
            String str4 = this.k;
            int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
            h0 h0Var = this.f25631l;
            int iHashCode6 = (iHashCode5 + (h0Var == null ? 0 : h0Var.hashCode())) * 961;
            String str5 = this.f25632m;
            int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f25633n;
            int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
            String str7 = this.f25634o;
            if (str7 != null) {
                iHashCode = str7.hashCode();
            }
            this.Q = ((((((((((((((((((((((Float.floatToIntBits(this.B) + ((((Float.floatToIntBits(this.f25645z) + ((((((((((((((iHashCode8 + iHashCode) * 31) + this.f25635p) * 31) + ((int) this.f25639t)) * 31) + this.f25641v) * 31) + this.f25642w) * 31) + this.f25643x) * 31) + this.f25644y) * 31)) * 31) + this.A) * 31)) * 31) + this.D) * 31) + this.F) * 31) + this.G) * 31) + this.H) * 31) + this.I) * 31) + this.J) * 31) + this.K) * 31) + this.L) * 31) + this.N) * 31) + this.O) * 31) + this.P;
        }
        return this.Q;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Format(");
        sb2.append(this.f25621a);
        sb2.append(", ");
        sb2.append(this.f25622b);
        sb2.append(", ");
        sb2.append(this.f25633n);
        sb2.append(", ");
        sb2.append(this.f25634o);
        sb2.append(", ");
        sb2.append(this.k);
        sb2.append(", ");
        sb2.append(this.f25630j);
        sb2.append(", ");
        sb2.append(this.f25624d);
        sb2.append(", [");
        sb2.append(this.f25641v);
        sb2.append(", ");
        sb2.append(this.f25642w);
        sb2.append(", ");
        sb2.append(this.f25645z);
        sb2.append(", ");
        sb2.append(this.E);
        sb2.append("], [");
        sb2.append(this.G);
        sb2.append(", ");
        return a2.b.g(this.H, "])", sb2);
    }
}
