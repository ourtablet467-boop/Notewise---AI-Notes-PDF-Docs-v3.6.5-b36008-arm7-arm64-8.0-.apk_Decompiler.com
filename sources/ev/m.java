package ev;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f18559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f18560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f18561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f18562e;

    public float a() {
        return this.f18559b + this.f18561d;
    }

    public float b() {
        return this.f18560c + this.f18562e;
    }

    public String toString() {
        switch (this.f18558a) {
            case 1:
                return "[" + this.f18559b + " " + this.f18560c + " " + this.f18561d + " " + this.f18562e + "]";
            case 2:
                return "Float{x=" + this.f18559b + ", y=" + this.f18560c + ", w=" + this.f18561d + ", h=" + this.f18562e + '}';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ m(float f10, float f11, float f12, float f13, int i11) {
        this.f18558a = i11;
        this.f18559b = f10;
        this.f18560c = f11;
        this.f18561d = f12;
        this.f18562e = f13;
    }

    public m(m mVar) {
        this.f18558a = 1;
        this.f18559b = mVar.f18559b;
        this.f18560c = mVar.f18560c;
        this.f18561d = mVar.f18561d;
        this.f18562e = mVar.f18562e;
    }
}
