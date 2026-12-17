package x1;

import oa.sb;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f44813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f44814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f44815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f44816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f44817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f44818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f44819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f44820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f44821i;

    public f(long j11, long j12, long j13, a aVar) {
        this.f44813a = j11;
        this.f44814b = j12;
        this.f44815c = j13;
        long jF = sb.f(j11, j12);
        long jF2 = sb.f(j13, j12);
        float fC = sb.c(jF);
        float fC2 = sb.c(jF2);
        if (fC <= 0.0f || fC2 <= 0.0f) {
            this.f44816d = w.g.a(0.0f, 0.0f);
            this.f44817e = w.g.a(0.0f, 0.0f);
            this.f44818f = 0.0f;
            this.f44819g = 0.0f;
            this.f44820h = 0.0f;
        } else {
            long jA = sb.a(jF, fC);
            this.f44816d = jA;
            long jA2 = sb.a(jF2, fC2);
            this.f44817e = jA2;
            float f10 = aVar.f44808a;
            this.f44818f = f10;
            this.f44819g = aVar.f44809b;
            float fB = sb.b(jA, jA2);
            float f11 = 1;
            int i11 = h.f44825a;
            float fSqrt = (float) Math.sqrt(f11 - (fB * fB));
            this.f44820h = ((double) fSqrt) > 0.001d ? ((fB + f11) * f10) / fSqrt : 0.0f;
        }
        this.f44821i = w.g.a(0.0f, 0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x009f  */
    public static b b(float f10, float f11, long j11, long j12, long j13, long j14, long j15, float f12) {
        w.g gVar;
        long jF = sb.f(j12, j11);
        float fC = sb.c(jF);
        if (fC <= 0.0f) {
            throw new IllegalArgumentException("Can't get the direction of a 0-length vector");
        }
        long jA = sb.a(jF, fC);
        long jG = sb.g(j11, sb.h(sb.h(jA, f10), 1 + f11));
        long jA2 = sb.a(sb.g(j13, j14), 2.0f);
        long jA3 = w.g.a(h.b(sb.d(j13), sb.d(jA2), f11), h.b(sb.e(j13), sb.e(jA2), f11));
        long jG2 = sb.g(j15, sb.h(h.a(sb.d(jA3) - sb.d(j15), sb.e(jA3) - sb.e(j15)), f12));
        long jF2 = sb.f(jG2, j15);
        long jA4 = w.g.a(-sb.e(jF2), sb.d(jF2));
        long jA5 = w.g.a(-sb.e(jA4), sb.d(jA4));
        float fB = sb.b(jA, jA5);
        if (Math.abs(fB) < 1.0E-4f) {
            gVar = null;
        } else {
            float fB2 = sb.b(sb.f(jG2, j12), jA5);
            if (Math.abs(fB) < Math.abs(fB2) * 1.0E-4f) {
                gVar = null;
            } else {
                gVar = new w.g(sb.g(j12, sb.h(jA, fB2 / fB)));
            }
        }
        long j16 = gVar != null ? gVar.f43691a : j13;
        long jA6 = sb.a(sb.g(jG, sb.h(j16, 2.0f)), 3.0f);
        return new b(new float[]{sb.d(jG), sb.e(jG), sb.d(jA6), sb.e(jA6), sb.d(j16), sb.e(j16), sb.d(jG2), sb.e(jG2)});
    }

    public final float a(float f10) {
        float fC = c();
        float f11 = this.f44819g;
        if (f10 > fC) {
            return f11;
        }
        float f12 = this.f44820h;
        if (f10 > f12) {
            return ((f10 - f12) * f11) / (c() - f12);
        }
        return 0.0f;
    }

    public final float c() {
        return (1 + this.f44819g) * this.f44820h;
    }
}
