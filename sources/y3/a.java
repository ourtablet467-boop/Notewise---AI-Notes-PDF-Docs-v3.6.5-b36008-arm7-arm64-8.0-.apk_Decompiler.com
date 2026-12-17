package y3;

import java.util.Locale;
import java.util.Objects;
import n2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f45925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f45926b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f45927c;

    public a(long j11, long j12, int i11) {
        tc.b.e(j11 < j12);
        this.f45925a = j11;
        this.f45926b = j12;
        this.f45927c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f45925a == aVar.f45925a && this.f45926b == aVar.f45926b && this.f45927c == aVar.f45927c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f45925a), Long.valueOf(this.f45926b), Integer.valueOf(this.f45927c));
    }

    public final String toString() {
        String str = d0.f29648a;
        Locale locale = Locale.US;
        StringBuilder sbG = xt.c.g(this.f45925a, "Segment: startTimeMs=", ", endTimeMs=");
        sbG.append(this.f45926b);
        sbG.append(", speedDivisor=");
        sbG.append(this.f45927c);
        return sbG.toString();
    }
}
