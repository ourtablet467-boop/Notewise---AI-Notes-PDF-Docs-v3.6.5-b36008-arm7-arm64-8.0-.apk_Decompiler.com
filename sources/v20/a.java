package v20;

import g10.c;
import java.time.Duration;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f42130c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Duration f42131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Duration f42132b;

    static {
        byte b11 = (byte) 1;
        Duration durationOfSeconds = Duration.ofSeconds(1L);
        if (durationOfSeconds == null) {
            throw new NullPointerException("Null initialBackoff");
        }
        Duration durationOfSeconds2 = Duration.ofSeconds(5L);
        if (durationOfSeconds2 == null) {
            throw new NullPointerException("Null maxBackoff");
        }
        byte b12 = (byte) (b11 | 2);
        if (b12 == 3) {
            a aVar = new a(durationOfSeconds, durationOfSeconds2);
            c.a("initialBackoff must be greater than 0", durationOfSeconds.toNanos() > 0);
            c.a("maxBackoff must be greater than 0", durationOfSeconds2.toNanos() > 0);
            f42130c = aVar;
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        if ((b12 & 1) == 0) {
            sb2.append(" maxAttempts");
        }
        if ((b12 & 2) == 0) {
            sb2.append(" backoffMultiplier");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }

    public a(Duration duration, Duration duration2) {
        this.f42131a = duration;
        this.f42132b = duration2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f42131a.equals(aVar.f42131a) && this.f42132b.equals(aVar.f42132b) && Double.doubleToLongBits(1.5d) == Double.doubleToLongBits(1.5d);
    }

    public final int hashCode() {
        return (((((this.f42131a.hashCode() ^ (-718379950)) * 1000003) ^ this.f42132b.hashCode()) * 1000003) ^ ((int) (Double.doubleToLongBits(1.5d) ^ (Double.doubleToLongBits(1.5d) >>> 32)))) * 1000003;
    }

    public final String toString() {
        return "RetryPolicy{maxAttempts=5, initialBackoff=" + this.f42131a + ", maxBackoff=" + this.f42132b + ", backoffMultiplier=1.5, retryExceptionPredicate=null}";
    }
}
