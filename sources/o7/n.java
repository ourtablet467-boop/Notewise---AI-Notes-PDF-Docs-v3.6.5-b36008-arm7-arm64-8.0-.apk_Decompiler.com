package o7;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e8.h f31725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f31726b;

    public n(e8.h hVar, Executor executor) {
        this.f31725a = hVar;
        this.f31726b = executor;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            return this.f31725a.equals(((n) obj).f31725a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f31725a.hashCode();
    }
}
