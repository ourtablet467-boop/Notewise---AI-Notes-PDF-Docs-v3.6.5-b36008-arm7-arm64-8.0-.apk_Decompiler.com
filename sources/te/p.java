package te;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f40316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final we.j f40317b;

    public p(int i11, we.j jVar) {
        this.f40316a = i11;
        this.f40317b = jVar;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof p)) {
            p pVar = (p) obj;
            if (this.f40316a == pVar.f40316a && this.f40317b.equals(pVar.f40317b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f40317b.hashCode() + ((z.d.e(this.f40316a) + 899) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f40316a == 1 ? "" : com.huawei.hms.network.ai.a0.f11194n);
        sb2.append(this.f40317b.c());
        return sb2.toString();
    }
}
