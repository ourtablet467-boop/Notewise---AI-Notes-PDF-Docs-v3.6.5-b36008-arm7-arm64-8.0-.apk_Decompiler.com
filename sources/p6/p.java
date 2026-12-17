package p6;

import androidx.work.OverwritingInputMerger;
import com.huawei.hms.feature.dynamic.ModuleCopy;
import com.huawei.hms.network.embedded.l9;
import com.huawei.hms.network.embedded.p9;
import h6.f0;
import h6.i0;
import h6.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i0 f34376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34377c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f34378d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h6.j f34379e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h6.j f34380f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f34381g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f34382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f34383i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public h6.f f34384j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final h6.a f34385l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f34386m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f34387n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f34388o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final long f34389p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f34390q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final f0 f34391r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f34392s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f34393t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f34394u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f34395v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f34396w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f34397x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Boolean f34398y;

    static {
        Intrinsics.checkNotNullExpressionValue(z.b("WorkSpec"), "tagWithPrefix(...)");
    }

    public p(String id2, i0 state, String workerClassName, String inputMergerClassName, h6.j input, h6.j output, long j11, long j12, long j13, h6.f constraints, int i11, h6.a backoffPolicy, long j14, long j15, long j16, long j17, boolean z5, f0 outOfQuotaPolicy, int i12, int i13, long j18, int i14, int i15, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(inputMergerClassName, "inputMergerClassName");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
        Intrinsics.checkNotNullParameter(outOfQuotaPolicy, "outOfQuotaPolicy");
        this.f34375a = id2;
        this.f34376b = state;
        this.f34377c = workerClassName;
        this.f34378d = inputMergerClassName;
        this.f34379e = input;
        this.f34380f = output;
        this.f34381g = j11;
        this.f34382h = j12;
        this.f34383i = j13;
        this.f34384j = constraints;
        this.k = i11;
        this.f34385l = backoffPolicy;
        this.f34386m = j14;
        this.f34387n = j15;
        this.f34388o = j16;
        this.f34389p = j17;
        this.f34390q = z5;
        this.f34391r = outOfQuotaPolicy;
        this.f34392s = i12;
        this.f34393t = i13;
        this.f34394u = j18;
        this.f34395v = i14;
        this.f34396w = i15;
        this.f34397x = str;
        this.f34398y = bool;
    }

    public static p b(p pVar, String str, i0 i0Var, String str2, h6.j jVar, int i11, long j11, int i12, int i13, long j12, int i14, int i15) {
        String id2 = (i15 & 1) != 0 ? pVar.f34375a : str;
        i0 state = (i15 & 2) != 0 ? pVar.f34376b : i0Var;
        String workerClassName = (i15 & 4) != 0 ? pVar.f34377c : str2;
        String inputMergerClassName = pVar.f34378d;
        h6.j input = (i15 & 16) != 0 ? pVar.f34379e : jVar;
        h6.j output = pVar.f34380f;
        long j13 = pVar.f34381g;
        long j14 = pVar.f34382h;
        long j15 = pVar.f34383i;
        h6.f constraints = pVar.f34384j;
        int i16 = (i15 & 1024) != 0 ? pVar.k : i11;
        h6.a backoffPolicy = pVar.f34385l;
        long j16 = pVar.f34386m;
        long j17 = (i15 & 8192) != 0 ? pVar.f34387n : j11;
        long j18 = pVar.f34388o;
        long j19 = pVar.f34389p;
        boolean z5 = pVar.f34390q;
        f0 outOfQuotaPolicy = pVar.f34391r;
        int i17 = (i15 & l9.f12755p) != 0 ? pVar.f34392s : i12;
        int i18 = (i15 & 524288) != 0 ? pVar.f34393t : i13;
        long j21 = (i15 & 1048576) != 0 ? pVar.f34394u : j12;
        int i19 = (i15 & com.huawei.hms.network.embedded.k.e.f12587b) != 0 ? pVar.f34395v : i14;
        int i21 = pVar.f34396w;
        String str3 = pVar.f34397x;
        Boolean bool = pVar.f34398y;
        pVar.getClass();
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(inputMergerClassName, "inputMergerClassName");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
        Intrinsics.checkNotNullParameter(outOfQuotaPolicy, "outOfQuotaPolicy");
        return new p(id2, state, workerClassName, inputMergerClassName, input, output, j13, j14, j15, constraints, i16, backoffPolicy, j16, j17, j18, j19, z5, outOfQuotaPolicy, i17, i18, j21, i19, i21, str3, bool);
    }

    public final long a() {
        boolean z5 = this.f34376b == i0.f22095b && this.k > 0;
        long j11 = this.f34387n;
        boolean zC = c();
        long jScalb = this.f34381g;
        long j12 = this.f34383i;
        long j13 = this.f34382h;
        long j14 = this.f34394u;
        h6.a backoffPolicy = this.f34385l;
        Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
        int i11 = this.f34392s;
        if (j14 != LongCompanionObject.MAX_VALUE && zC) {
            if (i11 == 0) {
                return j14;
            }
            long j15 = j11 + 900000;
            return j14 < j15 ? j15 : j14;
        }
        if (z5) {
            h6.a aVar = h6.a.f22050c;
            int i12 = this.k;
            long j16 = this.f34386m;
            jScalb = backoffPolicy == aVar ? j16 * ((long) i12) : (long) Math.scalb(j16, i12 - 1);
            if (jScalb > 18000000) {
                jScalb = 18000000;
            }
        } else {
            if (zC) {
                long j17 = i11 == 0 ? j11 + jScalb : j11 + j13;
                return (j12 == j13 || i11 != 0) ? j17 : j17 + (j13 - j12);
            }
            if (j11 == -1) {
                return LongCompanionObject.MAX_VALUE;
            }
        }
        return j11 + jScalb;
    }

    public final boolean c() {
        return this.f34382h != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (Intrinsics.areEqual(this.f34375a, pVar.f34375a) && this.f34376b == pVar.f34376b && Intrinsics.areEqual(this.f34377c, pVar.f34377c) && Intrinsics.areEqual(this.f34378d, pVar.f34378d) && Intrinsics.areEqual(this.f34379e, pVar.f34379e) && Intrinsics.areEqual(this.f34380f, pVar.f34380f) && this.f34381g == pVar.f34381g && this.f34382h == pVar.f34382h && this.f34383i == pVar.f34383i && Intrinsics.areEqual(this.f34384j, pVar.f34384j) && this.k == pVar.k && this.f34385l == pVar.f34385l && this.f34386m == pVar.f34386m && this.f34387n == pVar.f34387n && this.f34388o == pVar.f34388o && this.f34389p == pVar.f34389p && this.f34390q == pVar.f34390q && this.f34391r == pVar.f34391r && this.f34392s == pVar.f34392s && this.f34393t == pVar.f34393t && this.f34394u == pVar.f34394u && this.f34395v == pVar.f34395v && this.f34396w == pVar.f34396w && Intrinsics.areEqual(this.f34397x, pVar.f34397x) && Intrinsics.areEqual(this.f34398y, pVar.f34398y)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int iB = n2.q.b(this.f34396w, n2.q.b(this.f34395v, df.f.c(n2.q.b(this.f34393t, n2.q.b(this.f34392s, (this.f34391r.hashCode() + k2.a.U(df.f.c(df.f.c(df.f.c(df.f.c((this.f34385l.hashCode() + n2.q.b(this.k, (this.f34384j.hashCode() + df.f.c(df.f.c(df.f.c((this.f34380f.hashCode() + ((this.f34379e.hashCode() + k2.a.T(k2.a.T((this.f34376b.hashCode() + (this.f34375a.hashCode() * 31)) * 31, 31, this.f34377c), 31, this.f34378d)) * 31)) * 31, 31, this.f34381g), 31, this.f34382h), 31, this.f34383i)) * 31, 31)) * 31, 31, this.f34386m), 31, this.f34387n), 31, this.f34388o), 31, this.f34389p), 31, this.f34390q)) * 31, 31), 31), 31, this.f34394u), 31), 31);
        String str = this.f34397x;
        int iHashCode = 0;
        int iHashCode2 = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.f34398y;
        if (bool != null) {
            iHashCode = bool.hashCode();
        }
        return iHashCode2 + iHashCode;
    }

    public final String toString() {
        return n2.q.k(new StringBuilder("{WorkSpec: "), this.f34375a, '}');
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ p(String str, i0 i0Var, String str2, String str3, h6.j jVar, h6.j jVar2, long j11, long j12, long j13, h6.f fVar, int i11, h6.a aVar, long j14, long j15, long j16, long j17, boolean z5, f0 f0Var, int i12, long j18, int i13, int i14, String str4, Boolean bool, int i15) {
        String str5;
        i0 i0Var2 = (i15 & 2) != 0 ? i0.f22095b : i0Var;
        if ((i15 & 8) != 0) {
            String name = OverwritingInputMerger.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            str5 = name;
        } else {
            str5 = str3;
        }
        this(str, i0Var2, str2, str5, (i15 & 16) != 0 ? h6.j.f22102b : jVar, (i15 & 32) != 0 ? h6.j.f22102b : jVar2, (i15 & 64) != 0 ? 0L : j11, (i15 & 128) != 0 ? 0L : j12, (i15 & 256) != 0 ? 0L : j13, (i15 & 512) != 0 ? h6.f.f22076j : fVar, (i15 & 1024) != 0 ? 0 : i11, (i15 & ModuleCopy.f10510b) != 0 ? h6.a.f22049b : aVar, (i15 & p9.b.k) != 0 ? 30000L : j14, (i15 & 8192) != 0 ? -1L : j15, (i15 & 16384) == 0 ? j16 : 0L, (32768 & i15) != 0 ? -1L : j17, (65536 & i15) != 0 ? false : z5, (131072 & i15) != 0 ? f0.f22086b : f0Var, (262144 & i15) != 0 ? 0 : i12, 0, (1048576 & i15) != 0 ? Long.MAX_VALUE : j18, (2097152 & i15) != 0 ? 0 : i13, (4194304 & i15) != 0 ? -256 : i14, (8388608 & i15) != 0 ? null : str4, (i15 & 16777216) != 0 ? Boolean.FALSE : bool);
    }
}
