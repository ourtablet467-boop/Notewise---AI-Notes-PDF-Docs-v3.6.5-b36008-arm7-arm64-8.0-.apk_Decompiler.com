package v7;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final l f42339b = new l(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f42340c = new l(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f42341d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f42342e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l f42343f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m7.h f42344g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f42345h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42346a;

    static {
        l lVar = new l(1);
        f42341d = lVar;
        f42342e = new l(3);
        f42343f = lVar;
        f42344g = m7.h.a(lVar, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy");
        f42345h = true;
    }

    public /* synthetic */ l(int i11) {
        this.f42346a = i11;
    }

    public final int a(int i11, int i12, int i13, int i14) {
        switch (this.f42346a) {
            case 0:
                if (b(i11, i12, i13, i14) == 1.0f) {
                    return 2;
                }
                return f42339b.a(i11, i12, i13, i14);
            case 1:
                return 2;
            case 2:
                return f42345h ? 2 : 1;
            default:
                return 2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final float b(int i11, int i12, int i13, int i14) {
        switch (this.f42346a) {
            case 0:
                return Math.min(1.0f, f42339b.b(i11, i12, i13, i14));
            case 1:
                return Math.max(i13 / i11, i14 / i12);
            case 2:
                if (f42345h) {
                    return Math.min(i13 / i11, i14 / i12);
                }
                int iMax = Math.max(i12 / i14, i11 / i13);
                if (iMax == 0) {
                    return 1.0f;
                }
                return 1.0f / Integer.highestOneBit(iMax);
            default:
                return 1.0f;
        }
    }
}
