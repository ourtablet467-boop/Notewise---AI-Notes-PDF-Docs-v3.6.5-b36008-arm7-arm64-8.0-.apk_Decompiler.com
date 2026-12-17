package s2;

import b3.b0;
import java.util.Objects;
import k2.t0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f38845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t0 f38846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f38847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b0 f38848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f38849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final t0 f38850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f38851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b0 f38852h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f38853i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f38854j;

    public a(long j11, t0 t0Var, int i11, b0 b0Var, long j12, t0 t0Var2, int i12, b0 b0Var2, long j13, long j14) {
        this.f38845a = j11;
        this.f38846b = t0Var;
        this.f38847c = i11;
        this.f38848d = b0Var;
        this.f38849e = j12;
        this.f38850f = t0Var2;
        this.f38851g = i12;
        this.f38852h = b0Var2;
        this.f38853i = j13;
        this.f38854j = j14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f38845a == aVar.f38845a && this.f38847c == aVar.f38847c && this.f38849e == aVar.f38849e && this.f38851g == aVar.f38851g && this.f38853i == aVar.f38853i && this.f38854j == aVar.f38854j && Objects.equals(this.f38846b, aVar.f38846b) && Objects.equals(this.f38848d, aVar.f38848d) && Objects.equals(this.f38850f, aVar.f38850f) && Objects.equals(this.f38852h, aVar.f38852h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f38845a), this.f38846b, Integer.valueOf(this.f38847c), this.f38848d, Long.valueOf(this.f38849e), this.f38850f, Integer.valueOf(this.f38851g), this.f38852h, Long.valueOf(this.f38853i), Long.valueOf(this.f38854j));
    }
}
