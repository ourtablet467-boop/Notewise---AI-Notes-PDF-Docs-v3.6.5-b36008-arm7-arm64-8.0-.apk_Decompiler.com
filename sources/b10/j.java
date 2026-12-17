package b10;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2083a;

    public j(boolean z5) {
        this.f2083a = z5;
    }

    @Override // b10.i
    public final String a() {
        return String.valueOf(this.f2083a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && Boolean.valueOf(this.f2083a).equals(((i) obj).getValue());
    }

    @Override // b10.i
    public final int getType() {
        return 2;
    }

    @Override // b10.i
    public final Object getValue() {
        return Boolean.valueOf(this.f2083a);
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2083a);
    }

    public final String toString() {
        return "ValueBoolean{" + String.valueOf(this.f2083a) + "}";
    }
}
