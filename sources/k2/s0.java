package k2;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import uc.w3;
import uc.z3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Object f25604q = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final c0 f25605r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f25607b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f25609d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f25610e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f25611f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f25612g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f25613h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f25614i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public y f25615j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f25616l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f25617m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f25618n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f25619o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f25620p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f25606a = f25604q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c0 f25608c = f25605r;

    static {
        j3.q qVar = new j3.q();
        z3 z3Var = z3.f41363i;
        int i11 = uc.f1.f41183c;
        w3 w3Var = w3.f41348e;
        List list = Collections.EMPTY_LIST;
        w3 w3Var2 = w3.f41348e;
        x xVar = new x();
        a0 a0Var = a0.f25441a;
        Uri uri = Uri.EMPTY;
        f25605r = new c0("androidx.media3.common.Timeline", new w(qVar), uri != null ? new z(uri, null, null, list, w3Var2, -9223372036854775807L) : null, new y(xVar), f0.B, a0Var);
        a.b0(1, 2, 3, 4, 5);
        a.b0(6, 7, 8, 9, 10);
        n2.d0.F(11);
        n2.d0.F(12);
        n2.d0.F(13);
    }

    public final boolean a() {
        return this.f25615j != null;
    }

    public final void b(c0 c0Var, Object obj, long j11, long j12, long j13, boolean z5, boolean z11, y yVar, long j14, long j15, int i11, long j16) {
        this.f25606a = f25604q;
        this.f25608c = c0Var != null ? c0Var : f25605r;
        if (c0Var != null) {
            z zVar = c0Var.f25454b;
        }
        this.f25607b = null;
        this.f25609d = obj;
        this.f25610e = j11;
        this.f25611f = j12;
        this.f25612g = j13;
        this.f25613h = z5;
        this.f25614i = z11;
        this.f25615j = yVar;
        this.f25616l = j14;
        this.f25617m = j15;
        this.f25618n = 0;
        this.f25619o = i11;
        this.f25620p = j16;
        this.k = false;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && s0.class.equals(obj.getClass())) {
                s0 s0Var = (s0) obj;
                if (Objects.equals(this.f25606a, s0Var.f25606a) && Objects.equals(this.f25608c, s0Var.f25608c) && Objects.equals(this.f25609d, s0Var.f25609d) && Objects.equals(this.f25615j, s0Var.f25615j) && this.f25610e == s0Var.f25610e && this.f25611f == s0Var.f25611f && this.f25612g == s0Var.f25612g && this.f25613h == s0Var.f25613h && this.f25614i == s0Var.f25614i && this.k == s0Var.k && this.f25616l == s0Var.f25616l && this.f25617m == s0Var.f25617m && this.f25618n == s0Var.f25618n && this.f25619o == s0Var.f25619o && this.f25620p == s0Var.f25620p) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int iHashCode = (this.f25608c.hashCode() + ((this.f25606a.hashCode() + 217) * 31)) * 31;
        Object obj = this.f25609d;
        int iHashCode2 = 0;
        int iHashCode3 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        y yVar = this.f25615j;
        if (yVar != null) {
            iHashCode2 = yVar.hashCode();
        }
        int i11 = (iHashCode3 + iHashCode2) * 31;
        long j11 = this.f25610e;
        int i12 = (i11 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f25611f;
        int i13 = (i12 + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.f25612g;
        int i14 = (((((((i13 + ((int) (j13 ^ (j13 >>> 32)))) * 31) + (this.f25613h ? 1 : 0)) * 31) + (this.f25614i ? 1 : 0)) * 31) + (this.k ? 1 : 0)) * 31;
        long j14 = this.f25616l;
        int i15 = (i14 + ((int) (j14 ^ (j14 >>> 32)))) * 31;
        long j15 = this.f25617m;
        int i16 = (((((i15 + ((int) (j15 ^ (j15 >>> 32)))) * 31) + this.f25618n) * 31) + this.f25619o) * 31;
        long j16 = this.f25620p;
        return i16 + ((int) (j16 ^ (j16 >>> 32)));
    }
}
