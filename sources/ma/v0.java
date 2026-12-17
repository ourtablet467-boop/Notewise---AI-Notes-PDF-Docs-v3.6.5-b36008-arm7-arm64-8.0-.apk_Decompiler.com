package ma;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class v0 extends Number {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29083b;

    public v0(String str) {
        this.f29083b = str;
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.f29083b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof v0) {
            return this.f29083b.equals(((v0) obj).f29083b);
        }
        return false;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.f29083b);
    }

    public final int hashCode() {
        return this.f29083b.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        String str = this.f29083b;
        try {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return t0.g(str).intValue();
            }
        } catch (NumberFormatException unused2) {
            return (int) Long.parseLong(str);
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        String str = this.f29083b;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return t0.g(str).longValue();
        }
    }

    public final String toString() {
        return this.f29083b;
    }
}
