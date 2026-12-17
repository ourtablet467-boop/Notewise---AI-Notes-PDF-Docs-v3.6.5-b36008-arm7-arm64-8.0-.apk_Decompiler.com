package x20;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f44863b = new b(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f44864a;

    public b(int i11) {
        this.f44864a = i11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof b) && this.f44864a == ((b) obj).f44864a;
    }

    public final int hashCode() {
        return (-593379575) ^ this.f44864a;
    }

    public final String toString() {
        return a2.b.g(this.f44864a, "}", new StringBuilder("LogLimits{maxNumberOfAttributes=128, maxAttributeValueLength="));
    }
}
