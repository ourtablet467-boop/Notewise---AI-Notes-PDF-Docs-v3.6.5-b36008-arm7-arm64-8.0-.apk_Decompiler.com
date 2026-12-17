package ue;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f41374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f41375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f41376c;

    public c() {
        e eVar = new e();
        eVar.f41380b = 0;
        eVar.f41379a = new byte[1024];
        this.f41374a = eVar;
        this.f41375b = new b(this, 0);
        this.f41376c = new b(this, 1);
    }

    public final b a(int i11) {
        return z.d.b(i11, 2) ? this.f41376c : this.f41375b;
    }
}
