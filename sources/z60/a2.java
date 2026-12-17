package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w70.b f47435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w70.b f47436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f47437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b2 f47438d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f47441g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f47442h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f47443i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f47439e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f47440f = Float.POSITIVE_INFINITY;
    public float k = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f47444j = 1;

    public a2(int i11, float f10, b2 b2Var, w70.b bVar, w70.b bVar2, String str, boolean z5) {
        this.f47437c = i11;
        this.f47443i = f10;
        this.f47438d = b2Var;
        this.f47441g = str;
        this.f47442h = z5;
        this.f47435a = bVar;
        this.f47436b = bVar2;
    }

    public final a2 a() {
        return new a2(this.f47437c, this.f47443i, this.f47438d, this.f47435a, this.f47436b, this.f47441g, this.f47442h);
    }

    public final a2 b(r rVar) {
        a2 a2Var = new a2(this.f47437c, this.f47443i, rVar, this.f47435a, this.f47436b, this.f47441g, this.f47442h);
        a2Var.f47440f = this.f47440f;
        a2Var.k = this.k;
        a2Var.f47444j = this.f47444j;
        return a2Var;
    }

    public final a2 c() {
        a2 a2VarA = a();
        int i11 = this.f47437c;
        if (i11 % 2 != 1) {
            i11++;
        }
        a2VarA.f47437c = i11;
        return a2VarA;
    }

    public final float d() {
        return ((r) this.f47438d).f47671f;
    }

    public final a2 e() {
        a2 a2VarA = a();
        a2VarA.f47437c = ((this.f47437c / 4) * 2) + 5;
        return a2VarA;
    }

    public final a2 f() {
        a2 a2VarA = a();
        int i11 = this.f47437c;
        a2VarA.f47437c = (i11 % 2) + ((i11 / 4) * 2) + 4;
        return a2VarA;
    }
}
