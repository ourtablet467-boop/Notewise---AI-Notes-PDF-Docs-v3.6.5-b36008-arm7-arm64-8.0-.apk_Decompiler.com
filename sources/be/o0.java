package be;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o0 extends i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c2 f2927c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d2 f2928d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e2 f2929e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h2 f2930f;

    public o0(long j11, String str, c2 c2Var, d2 d2Var, e2 e2Var, h2 h2Var) {
        this.f2925a = j11;
        this.f2926b = str;
        this.f2927c = c2Var;
        this.f2928d = d2Var;
        this.f2929e = e2Var;
        this.f2930f = h2Var;
    }

    public final zy.a a() {
        zy.a aVar = new zy.a();
        aVar.f48171c = this.f2925a;
        aVar.f48169a = this.f2926b;
        aVar.f48170b = this.f2927c;
        aVar.f48172d = this.f2928d;
        aVar.f48173e = this.f2929e;
        aVar.f48174f = this.f2930f;
        aVar.f48175g = (byte) 1;
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006a  */
    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:29:0x006f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0077  */
    public final boolean equals(Object obj) {
        h2 h2Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof i2) {
            o0 o0Var = (o0) ((i2) obj);
            h2 h2Var2 = o0Var.f2930f;
            e2 e2Var = o0Var.f2929e;
            if (this.f2925a == o0Var.f2925a && this.f2926b.equals(o0Var.f2926b) && this.f2927c.equals(o0Var.f2927c) && this.f2928d.equals(o0Var.f2928d)) {
                e2 e2Var2 = this.f2929e;
                if (e2Var2 == null) {
                    if (e2Var == null) {
                        h2Var = this.f2930f;
                        if (h2Var == null) {
                            if (h2Var2 == null) {
                                return true;
                            }
                        } else if (h2Var.equals(h2Var2)) {
                            return true;
                        }
                    }
                } else if (e2Var2.equals(e2Var)) {
                    h2Var = this.f2930f;
                    if (h2Var == null) {
                        if (h2Var2 == null) {
                            return true;
                        }
                    } else if (h2Var.equals(h2Var2)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.f2925a;
        int iHashCode = (((((((((int) ((j11 >>> 32) ^ j11)) ^ 1000003) * 1000003) ^ this.f2926b.hashCode()) * 1000003) ^ this.f2927c.hashCode()) * 1000003) ^ this.f2928d.hashCode()) * 1000003;
        int iHashCode2 = 0;
        e2 e2Var = this.f2929e;
        int iHashCode3 = (iHashCode ^ (e2Var == null ? 0 : e2Var.hashCode())) * 1000003;
        h2 h2Var = this.f2930f;
        if (h2Var != null) {
            iHashCode2 = h2Var.hashCode();
        }
        return iHashCode3 ^ iHashCode2;
    }

    public final String toString() {
        return "Event{timestamp=" + this.f2925a + ", type=" + this.f2926b + ", app=" + this.f2927c + ", device=" + this.f2928d + ", log=" + this.f2929e + ", rollouts=" + this.f2930f + "}";
    }
}
