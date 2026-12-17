package w70;

import android.graphics.Color;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f44095b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f44096c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b f44097d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f44098e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b f44099f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final b f44100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final b f44101h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f44102i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f44103j;
    public static final b k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f44104a;

    static {
        b bVar = new b(-16777216);
        f44095b = bVar;
        f44096c = new b(-1);
        b bVar2 = new b(-65536);
        f44097d = bVar2;
        f44098e = new b(-16711936);
        f44099f = new b(-16776961);
        f44100g = new b(Color.parseColor("cyan"));
        f44101h = new b(Color.parseColor("magenta"));
        f44102i = new b(Color.parseColor("yellow"));
        f44103j = bVar;
        k = bVar2;
    }

    public b(int i11) {
        this.f44104a = i11;
    }

    public b(int i11, int i12, int i13) {
        this(Color.rgb(i11, i12, i13));
    }

    public b(float f10, float f11, float f12) {
        this((int) ((f10 * 255.0f) + 0.5f), (int) ((f11 * 255.0f) + 0.5f), (int) ((f12 * 255.0f) + 0.5f));
    }
}
