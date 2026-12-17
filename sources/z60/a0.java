package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f47430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f47431b;

    public a0(char c8, char c11) {
        this.f47430a = c8;
        this.f47431b = c11;
    }

    public final boolean equals(Object obj) {
        a0 a0Var = (a0) obj;
        return this.f47430a == a0Var.f47430a && this.f47431b == a0Var.f47431b;
    }

    public final int hashCode() {
        return (this.f47430a + this.f47431b) % 128;
    }
}
