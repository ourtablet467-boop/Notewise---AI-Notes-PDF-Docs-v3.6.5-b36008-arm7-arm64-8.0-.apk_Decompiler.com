package l2;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f26968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f26969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f26970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f26971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f26972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f26973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f26974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o f26975h;

    public l(o oVar) {
        this.f26975h = oVar;
        int i11 = oVar.f26991h;
        this.f26968a = new float[i11];
        int i12 = i11 * oVar.f26985b;
        this.f26969b = new float[i12];
        this.f26970c = new float[i12];
        this.f26971d = new float[i12];
    }

    @Override // l2.m
    public final void a(int i11, ByteBuffer byteBuffer) {
        FloatBuffer floatBufferAsFloatBuffer = byteBuffer.asFloatBuffer();
        float[] fArr = this.f26969b;
        o oVar = this.f26975h;
        floatBufferAsFloatBuffer.get(fArr, oVar.f26993j * oVar.f26985b, i11 / 4);
        byteBuffer.position(byteBuffer.position() + i11);
    }

    @Override // l2.m
    public final void b(int i11, ByteBuffer byteBuffer) {
        FloatBuffer floatBufferAsFloatBuffer = byteBuffer.asFloatBuffer();
        float[] fArr = this.f26970c;
        o oVar = this.f26975h;
        floatBufferAsFloatBuffer.put(fArr, 0, oVar.f26985b * i11);
        byteBuffer.position((i11 * 4 * oVar.f26985b) + byteBuffer.position());
    }

    @Override // l2.m
    public final void c(int i11, int i12) {
        for (int i13 = 0; i13 < this.f26975h.f26985b * i12; i13++) {
            this.f26969b[i11 + i13] = 0.0f;
        }
    }

    @Override // l2.m
    public final void d(int i11, int i12) {
        o oVar = this.f26975h;
        int i13 = oVar.f26991h / i12;
        int i14 = oVar.f26985b;
        int i15 = i12 * i14;
        int i16 = i11 * i14;
        for (int i17 = 0; i17 < i13; i17++) {
            double d11 = 0.0d;
            for (int i18 = 0; i18 < i15; i18++) {
                d11 += (double) this.f26969b[(i17 * i15) + i16 + i18];
            }
            this.f26968a[i17] = (float) (d11 / ((double) i15));
        }
    }

    @Override // l2.m
    public final int e(int i11, int i12, int i13) {
        return s(this.f26969b, i11, i12, i13);
    }

    @Override // l2.m
    public final void f() {
        this.f26974g = this.f26972e;
    }

    @Override // l2.m
    public final void flush() {
        this.f26974g = 0.0d;
        this.f26972e = 0.0d;
        this.f26973f = 0.0d;
    }

    @Override // l2.m
    public final Object g() {
        return this.f26969b;
    }

    @Override // l2.m
    public final Object h() {
        return this.f26970c;
    }

    @Override // l2.m
    public final void i(long j11, long j12, int i11) {
        int i12 = 0;
        while (true) {
            o oVar = this.f26975h;
            int i13 = oVar.f26985b;
            if (i12 >= i13) {
                return;
            }
            float[] fArr = this.f26970c;
            int i14 = (oVar.k * i13) + i12;
            float[] fArr2 = this.f26971d;
            int i15 = (i11 * i13) + i12;
            float f10 = fArr2[i15];
            float f11 = fArr2[i15 + i13];
            long j13 = ((long) oVar.f26996n) * j11;
            int i16 = oVar.f26995m;
            long j14 = ((long) (i16 + 1)) * j12;
            long j15 = j14 - j13;
            long j16 = j14 - (((long) i16) * j12);
            fArr[i14] = (((j16 - j15) * f11) + (j15 * f10)) / j16;
            i12++;
        }
    }

    @Override // l2.m
    public final void j(int i11) {
        this.f26970c = r(this.f26970c, this.f26975h.k, i11);
    }

    @Override // l2.m
    public final boolean k() {
        double d11 = this.f26972e;
        if (d11 != 0.0d && this.f26975h.f26998p != 0 && this.f26973f <= d11 * 3.0d && d11 * 2.0d > this.f26974g * 3.0d) {
            return true;
        }
        return false;
    }

    @Override // l2.m
    public final Object l() {
        return this.f26971d;
    }

    @Override // l2.m
    public final void m(int i11, int i12, int i13, int i14, int i15) {
        float[] fArr = this.f26970c;
        float[] fArr2 = this.f26969b;
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = (i13 * i12) + i16;
            int i18 = (i15 * i12) + i16;
            int i19 = (i14 * i12) + i16;
            for (int i21 = 0; i21 < i11; i21++) {
                fArr[i17] = ((fArr2[i18] * i21) + (fArr2[i19] * (i11 - i21))) / i11;
                i17 += i12;
                i19 += i12;
                i18 += i12;
            }
        }
    }

    @Override // l2.m
    public final void n(int i11) {
        this.f26971d = r(this.f26971d, this.f26975h.f26994l, i11);
    }

    @Override // l2.m
    public final int o() {
        return 4;
    }

    @Override // l2.m
    public final void p(int i11) {
        this.f26969b = r(this.f26969b, this.f26975h.f26993j, i11);
    }

    @Override // l2.m
    public final int q(int i11, int i12) {
        return s(this.f26968a, 0, i11, i12);
    }

    public final float[] r(float[] fArr, int i11, int i12) {
        int length = fArr.length;
        int i13 = this.f26975h.f26985b;
        int i14 = length / i13;
        return i11 + i12 <= i14 ? fArr : Arrays.copyOf(fArr, (((i14 * 3) / 2) + i12) * i13);
    }

    public final int s(float[] fArr, int i11, int i12, int i13) {
        int i14 = this.f26975h.f26985b * i11;
        double d11 = 1.0d;
        int i15 = 0;
        double d12 = 0.0d;
        int i16 = 255;
        int i17 = i12;
        while (i17 <= i13) {
            double dAbs = 0.0d;
            for (int i18 = 0; i18 < i17; i18++) {
                dAbs += (double) Math.abs(fArr[i14 + i18] - fArr[(i14 + i17) + i18]);
            }
            int i19 = i14;
            double d13 = i17;
            if (((double) i15) * dAbs < d11 * d13) {
                i15 = i17;
                d11 = dAbs;
            }
            if (((double) i16) * dAbs > d13 * d12) {
                i16 = i17;
                d12 = dAbs;
            }
            i17++;
            i14 = i19;
        }
        this.f26972e = d11 / ((double) i15);
        this.f26973f = d12 / ((double) i16);
        return i15;
    }
}
