package ma;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f28761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f28762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f28763c;

    public j(Object obj, Object obj2, Object obj3) {
        this.f28761a = obj;
        this.f28762b = obj2;
        this.f28763c = obj3;
    }

    public final IllegalArgumentException a() {
        Object obj = this.f28761a;
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(this.f28762b);
        return new IllegalArgumentException(df.f.m(k2.a.Y("Multiple entries with same key: ", strValueOf, "=", strValueOf2, " and "), String.valueOf(obj), "=", String.valueOf(this.f28763c)));
    }
}
