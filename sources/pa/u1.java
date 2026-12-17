package pa;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final wb f35019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Boolean f35020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ze f35021c;

    public /* synthetic */ u1(i0 i0Var) {
        this.f35019a = (wb) i0Var.f34756b;
        this.f35020b = (Boolean) i0Var.f34757c;
        this.f35021c = (ze) i0Var.f34758d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u1)) {
            return false;
        }
        u1 u1Var = (u1) obj;
        return p9.e0.k(this.f35019a, u1Var.f35019a) && p9.e0.k(null, null) && p9.e0.k(this.f35020b, u1Var.f35020b) && p9.e0.k(null, null) && p9.e0.k(this.f35021c, u1Var.f35021c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f35019a, null, this.f35020b, null, this.f35021c});
    }
}
