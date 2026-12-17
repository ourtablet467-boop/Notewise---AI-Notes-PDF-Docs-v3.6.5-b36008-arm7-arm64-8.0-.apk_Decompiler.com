package re;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l0 f38125b = new l0(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f38126a;

    public l0(boolean z5) {
        this.f38126a = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && l0.class == obj.getClass() && this.f38126a == ((l0) obj).f38126a;
    }

    public final int hashCode() {
        return (this.f38126a ? 1 : 0) * 31;
    }
}
