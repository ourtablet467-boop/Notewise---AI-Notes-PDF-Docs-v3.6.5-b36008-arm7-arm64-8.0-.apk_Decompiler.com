package k2;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f25572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f25573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25574c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f25575d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f25576e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25577f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d f25578g = d.f25459c;

    static {
        a.b0(0, 1, 2, 3, 4);
    }

    public final long a(int i11, int i12) {
        b bVarA = this.f25578g.a(i11);
        if (bVarA.f25444a != -1) {
            return bVarA.f25449f[i12];
        }
        return -9223372036854775807L;
    }

    public final int b(long j11) {
        d dVar = this.f25578g;
        long j12 = this.f25575d;
        int i11 = dVar.f25461a;
        if (j11 != Long.MIN_VALUE && (j12 == -9223372036854775807L || j11 < j12)) {
            int i12 = 0;
            while (true) {
                if (i12 < i11) {
                    dVar.a(i12).getClass();
                    dVar.a(i12).getClass();
                    if (0 > j11) {
                        b bVarA = dVar.a(i12);
                        int i13 = bVarA.f25444a;
                        if (i13 != -1) {
                            if (bVarA.a(-1) < i13) {
                                break;
                            }
                        }
                    }
                    i12++;
                }
                break;
            }
            if (i12 < i11) {
                if (j12 != -9223372036854775807L) {
                    dVar.a(i12).getClass();
                    if (0 <= j12) {
                    }
                }
                return i12;
            }
        }
        return -1;
    }

    public final int c(long j11) {
        int i11;
        d dVar = this.f25578g;
        int i12 = dVar.f25461a;
        int i13 = i12 - 1;
        if (i13 == i12 - 1) {
            dVar.a(i13).getClass();
        }
        while (true) {
            if (i13 >= 0) {
                if (j11 == Long.MIN_VALUE) {
                    break;
                }
                dVar.a(i13).getClass();
                if (j11 < 0) {
                    i13--;
                }
            }
            break;
        }
        if (i13 >= 0) {
            b bVarA = dVar.a(i13);
            int i14 = bVarA.f25444a;
            if (i14 != -1) {
                for (0; i11 < i14; i11 + 1) {
                    int i15 = bVarA.f25448e[i11];
                    i11 = (i15 == 0 || i15 == 1) ? 0 : i11 + 1;
                }
            }
            return i13;
        }
        return -1;
    }

    public final long d(int i11) {
        this.f25578g.a(i11).getClass();
        return 0L;
    }

    public final int e(int i11) {
        return this.f25578g.a(i11).a(-1);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && r0.class.equals(obj.getClass())) {
                r0 r0Var = (r0) obj;
                if (Objects.equals(this.f25572a, r0Var.f25572a) && Objects.equals(this.f25573b, r0Var.f25573b) && this.f25574c == r0Var.f25574c && this.f25575d == r0Var.f25575d && this.f25576e == r0Var.f25576e && this.f25577f == r0Var.f25577f && Objects.equals(this.f25578g, r0Var.f25578g)) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean f(int i11) {
        d dVar = this.f25578g;
        int i12 = dVar.f25461a;
        if (i11 == i12 - 1 && i11 == i12 - 1) {
            dVar.a(i11).getClass();
        }
        return false;
    }

    public final boolean g(int i11) {
        this.f25578g.a(i11).getClass();
        return false;
    }

    public final void h(Object obj, Object obj2, int i11, long j11, long j12, d dVar, boolean z5) {
        this.f25572a = obj;
        this.f25573b = obj2;
        this.f25574c = i11;
        this.f25575d = j11;
        this.f25576e = j12;
        this.f25578g = dVar;
        this.f25577f = z5;
    }

    public final int hashCode() {
        Object obj = this.f25572a;
        int iHashCode = 0;
        int iHashCode2 = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.f25573b;
        if (obj2 != null) {
            iHashCode = obj2.hashCode();
        }
        int i11 = (((iHashCode2 + iHashCode) * 31) + this.f25574c) * 31;
        long j11 = this.f25575d;
        int i12 = (i11 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
        long j12 = this.f25576e;
        return this.f25578g.hashCode() + ((((i12 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f25577f ? 1 : 0)) * 31);
    }
}
