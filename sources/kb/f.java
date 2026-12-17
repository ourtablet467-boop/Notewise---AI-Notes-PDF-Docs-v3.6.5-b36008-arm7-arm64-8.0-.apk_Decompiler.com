package kb;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f26239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f26240c;

    public /* synthetic */ f(float f10, float f11, int i11) {
        this.f26238a = i11;
        this.f26239b = f10;
        this.f26240c = f11;
    }

    public String toString() {
        switch (this.f26238a) {
            case 3:
                return "BasicStroke{width=" + this.f26239b + ", miterLimit=" + this.f26240c + '}';
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(float f10) {
        this(f10, 10.0f, 3);
        this.f26238a = 3;
    }
}
