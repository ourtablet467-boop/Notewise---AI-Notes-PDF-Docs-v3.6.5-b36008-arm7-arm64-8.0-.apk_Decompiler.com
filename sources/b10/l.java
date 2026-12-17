package b10;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f2085a;

    public l(double d11) {
        this.f2085a = d11;
    }

    @Override // b10.i
    public final String a() {
        return String.valueOf(this.f2085a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && Double.valueOf(this.f2085a).equals(((i) obj).getValue());
    }

    @Override // b10.i
    public final int getType() {
        return 4;
    }

    @Override // b10.i
    public final Object getValue() {
        return Double.valueOf(this.f2085a);
    }

    public final int hashCode() {
        return Double.hashCode(this.f2085a);
    }

    public final String toString() {
        return "ValueDouble{" + String.valueOf(this.f2085a) + "}";
    }
}
