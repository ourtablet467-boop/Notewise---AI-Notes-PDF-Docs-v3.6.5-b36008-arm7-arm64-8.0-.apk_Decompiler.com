package be;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u0 extends z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f2988c;

    public u0(String str, int i11, List list) {
        this.f2986a = str;
        this.f2987b = i11;
        this.f2988c = list;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof z1) {
            u0 u0Var = (u0) ((z1) obj);
            if (this.f2986a.equals(u0Var.f2986a) && this.f2987b == u0Var.f2987b && this.f2988c.equals(u0Var.f2988c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f2986a.hashCode() ^ 1000003) * 1000003) ^ this.f2987b) * 1000003) ^ this.f2988c.hashCode();
    }

    public final String toString() {
        return "Thread{name=" + this.f2986a + ", importance=" + this.f2987b + ", frames=" + this.f2988c + "}";
    }
}
