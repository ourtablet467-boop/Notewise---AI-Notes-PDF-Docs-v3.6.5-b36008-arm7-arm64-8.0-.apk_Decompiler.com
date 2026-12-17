package i30;

import a2.b;
import java.util.concurrent.atomic.AtomicInteger;
import k30.i;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicInteger f22995c = new AtomicInteger(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22996a = f22995c.incrementAndGet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f22997b;

    public a(i iVar) {
        this.f22997b = iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.f22996a == ((a) obj).f22996a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f22996a;
    }

    public final String toString() {
        return b.g(this.f22996a, "}", new StringBuilder("RegisteredReader{"));
    }
}
