package b10;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class m implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2086a;

    public m(long j11) {
        this.f2086a = j11;
    }

    @Override // b10.i
    public final String a() {
        return String.valueOf(this.f2086a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && Long.valueOf(this.f2086a).equals(((i) obj).getValue());
    }

    @Override // b10.i
    public final int getType() {
        return 3;
    }

    @Override // b10.i
    public final Object getValue() {
        return Long.valueOf(this.f2086a);
    }

    public final int hashCode() {
        return Long.hashCode(this.f2086a);
    }

    public final String toString() {
        return "ValueLong{" + String.valueOf(this.f2086a) + "}";
    }
}
