package k2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f25654a;

    static {
        new v(new j3.q());
        n2.d0.F(0);
        n2.d0.F(1);
        n2.d0.F(2);
        n2.d0.F(3);
        n2.d0.F(4);
        n2.d0.F(5);
        n2.d0.F(6);
        n2.d0.F(7);
    }

    public v(j3.q qVar) {
        String str = n2.d0.f29648a;
        this.f25654a = qVar.f24637a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v) && this.f25654a == ((v) obj).f25654a;
    }

    public final int hashCode() {
        long j11 = this.f25654a;
        return ((((int) 0) * 31) + ((int) (j11 ^ (j11 >>> 32)))) * 923521;
    }
}
