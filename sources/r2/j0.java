package r2;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f37423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f37424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f37425c;

    public j0(i0 i0Var) {
        this.f37423a = i0Var.f37395a;
        this.f37424b = i0Var.f37396b;
        this.f37425c = i0Var.f37397c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return this.f37423a == j0Var.f37423a && this.f37424b == j0Var.f37424b && this.f37425c == j0Var.f37425c;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f37423a), Float.valueOf(this.f37424b), Long.valueOf(this.f37425c));
    }
}
