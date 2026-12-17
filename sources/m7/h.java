package m7;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p30.c f28562e = new p30.c(20);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f28563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f28564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f28565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile byte[] f28566d;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public h(String str, Object obj, g gVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Must not be null or empty");
        }
        this.f28565c = str;
        this.f28563a = obj;
        this.f28564b = gVar;
    }

    public static h a(Object obj, String str) {
        return new h(str, obj, f28562e);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f28565c.equals(((h) obj).f28565c);
        }
        return false;
    }

    public final int hashCode() {
        return this.f28565c.hashCode();
    }

    public final String toString() {
        return a2.b.k(new StringBuilder("Option{key='"), this.f28565c, "'}");
    }
}
