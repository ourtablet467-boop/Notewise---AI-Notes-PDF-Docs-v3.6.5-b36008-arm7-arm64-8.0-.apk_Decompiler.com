package z60;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public class w0 extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f47725e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f47726f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f47727g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f47728h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f47729i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f47730j;
    public int k;

    public w0(int i11, String str, d dVar) {
        this.f47725e = i11 < 1 ? 1 : i11;
        this.f47728h = dVar;
        int length = str.length();
        int i12 = 0;
        boolean z5 = true;
        int i13 = 2;
        while (i12 < length) {
            char cCharAt = str.charAt(i12);
            if (cCharAt == 'c') {
                z5 = false;
                i13 = 2;
            } else if (cCharAt == 'l') {
                i13 = 0;
                z5 = false;
            } else if (cCharAt == 'r') {
                z5 = false;
                i13 = 1;
            } else if (cCharAt == '|') {
                if (!z5) {
                    this.f47729i = 1;
                }
                while (true) {
                    int i14 = i12 + 1;
                    if (i14 >= length) {
                        i12 = i14;
                        break;
                    } else {
                        if (str.charAt(i14) != '|') {
                            break;
                        }
                        if (!z5) {
                            this.f47729i++;
                        }
                        i12 = i14;
                    }
                }
            }
            i12++;
        }
        this.f47726f = i13;
    }

    @Override // z60.d
    public h d(a2 a2Var) {
        float f10 = this.f47727g;
        d dVar = this.f47728h;
        h hVarD = f10 == 0.0f ? dVar.d(a2Var) : new j0(dVar.d(a2Var), this.f47727g, this.f47726f);
        hVarD.f47550h = 12;
        return hVarD;
    }
}
