package ka;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f26195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f26196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f26197c;

    public e(Object obj, Object obj2, Object obj3) {
        this.f26195a = obj;
        this.f26196b = obj2;
        this.f26197c = obj3;
    }

    public final IllegalArgumentException a() {
        Object obj = this.f26195a;
        String strValueOf = String.valueOf(obj);
        String strValueOf2 = String.valueOf(this.f26196b);
        return new IllegalArgumentException(df.f.m(k2.a.Y("Multiple entries with same key: ", strValueOf, "=", strValueOf2, " and "), String.valueOf(obj), "=", String.valueOf(this.f26197c)));
    }
}
