package k2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f25547a;

    public l0(q qVar) {
        this.f25547a = qVar;
    }

    public final boolean a(int... iArr) {
        for (int i11 : iArr) {
            if (this.f25547a.f25570a.get(i11)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l0) {
            return this.f25547a.equals(((l0) obj).f25547a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f25547a.f25570a.hashCode();
    }
}
