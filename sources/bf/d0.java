package bf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.protobuf.m f3061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ie.d f3063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ie.d f3064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ie.d f3065e;

    public d0(com.google.protobuf.m mVar, boolean z5, ie.d dVar, ie.d dVar2, ie.d dVar3) {
        this.f3061a = mVar;
        this.f3062b = z5;
        this.f3063c = dVar;
        this.f3064d = dVar2;
        this.f3065e = dVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d0.class != obj.getClass()) {
            return false;
        }
        d0 d0Var = (d0) obj;
        if (this.f3062b == d0Var.f3062b && this.f3061a.equals(d0Var.f3061a) && this.f3063c.equals(d0Var.f3063c) && this.f3064d.equals(d0Var.f3064d)) {
            return this.f3065e.equals(d0Var.f3065e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3065e.f23347b.hashCode() + ((this.f3064d.f23347b.hashCode() + ((this.f3063c.f23347b.hashCode() + (((this.f3061a.hashCode() * 31) + (this.f3062b ? 1 : 0)) * 31)) * 31)) * 31);
    }
}
