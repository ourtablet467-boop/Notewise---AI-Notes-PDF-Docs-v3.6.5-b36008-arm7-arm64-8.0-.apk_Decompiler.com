package mi;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static b f29214g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public li.b f29215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f29216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f29217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f29219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f29220f;

    public static float a(ArrayList arrayList, int i11, int i12) {
        if (i11 >= i12) {
            return 1.0f;
        }
        float f10 = 0.0f;
        float f11 = 0.0f;
        for (int i13 = i11; i13 < i12; i13++) {
            float f12 = i12 - i11;
            f10 += ((ki.c) arrayList.get(i13)).f26511a / f12;
            f11 += ((ki.c) arrayList.get(i13)).f26512b / f12;
        }
        float f13 = 0.0f;
        float f14 = 0.0f;
        float f15 = 0.0f;
        while (i11 < i12) {
            ki.c cVar = (ki.c) arrayList.get(i11);
            float f16 = cVar.f26511a - f10;
            float f17 = cVar.f26512b - f11;
            f15 += f17 * f16;
            f14 += f16 * f16;
            f13 += f17 * f17;
            i11 += 2;
        }
        double d11 = f14;
        double d12 = f13;
        if (Math.sqrt(d12) * Math.sqrt(d11) < 1.0E-4d) {
            return 0.0f;
        }
        return (float) Math.abs(((double) f15) / (Math.sqrt(d12) * Math.sqrt(d11)));
    }
}
