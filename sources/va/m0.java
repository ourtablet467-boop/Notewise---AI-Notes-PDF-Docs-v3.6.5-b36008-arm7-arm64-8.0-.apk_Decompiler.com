package va;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f42713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f42714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f42715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f42716d;

    public m0(o0 o0Var, int i11, boolean z5, boolean z11) {
        this.f42716d = o0Var;
        this.f42713a = i11;
        this.f42714b = z5;
        this.f42715c = z11;
    }

    public final void a(String str) {
        this.f42716d.O(this.f42713a, this.f42714b, this.f42715c, str, null, null, null);
    }

    public final void b(Object obj, String str) {
        this.f42716d.O(this.f42713a, this.f42714b, this.f42715c, str, obj, null, null);
    }

    public final void c(Object obj, Object obj2, String str) {
        this.f42716d.O(this.f42713a, this.f42714b, this.f42715c, str, obj, obj2, null);
    }

    public final void d(String str, Object obj, Object obj2, Object obj3) {
        this.f42716d.O(this.f42713a, this.f42714b, this.f42715c, str, obj, obj2, obj3);
    }
}
