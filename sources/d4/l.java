package d4;

import j3.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l implements d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f16465c = new l(true);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f16466d = new l(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f16467b;

    public l(boolean z5) {
        this.f16467b = z5;
    }

    public final String toString() {
        return df.f.n(new StringBuilder("IncorrectFragmentation{expected="), !this.f16467b, "}");
    }
}
