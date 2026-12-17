package k2;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f25647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25648b;

    static {
        n2.d0.F(0);
        n2.d0.F(1);
    }

    public u(String str, String str2) {
        this.f25647a = n2.d0.L(str);
        this.f25648b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && u.class == obj.getClass()) {
            u uVar = (u) obj;
            if (Objects.equals(this.f25647a, uVar.f25647a) && Objects.equals(this.f25648b, uVar.f25648b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f25648b.hashCode() * 31;
        String str = this.f25647a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
