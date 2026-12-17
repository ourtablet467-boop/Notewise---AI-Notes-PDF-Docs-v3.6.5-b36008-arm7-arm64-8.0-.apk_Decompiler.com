package l2;

import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final short[] f26976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public short[] f26977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public short[] f26978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public short[] f26979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26980e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f26981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f26982g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o f26983h;

    public n(o oVar) {
        this.f26983h = oVar;
        int i11 = oVar.f26991h;
        this.f26976a = new short[i11];
        int i12 = i11 * oVar.f26985b;
        this.f26977b = new short[i12];
        this.f26978c = new short[i12];
        this.f26979d = new short[i12];
    }

    @Override // l2.m
    public final void a(int i11, ByteBuffer byteBuffer) {
        ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
        short[] sArr = this.f26977b;
        o oVar = this.f26983h;
        shortBufferAsShortBuffer.get(sArr, oVar.f26993j * oVar.f26985b, i11 / 2);
        byteBuffer.position(byteBuffer.position() + i11);
    }

    @Override // l2.m
    public final void b(int i11, ByteBuffer byteBuffer) {
        ShortBuffer shortBufferAsShortBuffer = byteBuffer.asShortBuffer();
        short[] sArr = this.f26978c;
        o oVar = this.f26983h;
        shortBufferAsShortBuffer.put(sArr, 0, oVar.f26985b * i11);
        byteBuffer.position((i11 * 2 * oVar.f26985b) + byteBuffer.position());
    }

    @Override // l2.m
    public final void c(int i11, int i12) {
        for (int i13 = 0; i13 < this.f26983h.f26985b * i12; i13++) {
            this.f26977b[i11 + i13] = 0;
        }
    }

    @Override // l2.m
    public final void d(int i11, int i12) {
        short[] sArr = this.f26977b;
        o oVar = this.f26983h;
        int i13 = oVar.f26991h / i12;
        int i14 = oVar.f26985b;
        int i15 = i12 * i14;
        int i16 = i11 * i14;
        for (int i17 = 0; i17 < i13; i17++) {
            int i18 = 0;
            for (int i19 = 0; i19 < i15; i19++) {
                i18 += sArr[(i17 * i15) + i16 + i19];
            }
            this.f26976a[i17] = (short) (i18 / i15);
        }
    }

    @Override // l2.m
    public final int e(int i11, int i12, int i13) {
        return s(this.f26977b, i11, i12, i13);
    }

    @Override // l2.m
    public final void f() {
        this.f26982g = this.f26980e;
    }

    @Override // l2.m
    public final void flush() {
        this.f26982g = 0;
        this.f26980e = 0;
        this.f26981f = 0;
    }

    @Override // l2.m
    public final Object g() {
        return this.f26977b;
    }

    @Override // l2.m
    public final Object h() {
        return this.f26978c;
    }

    @Override // l2.m
    public final void i(long j11, long j12, int i11) {
        int i12 = 0;
        while (true) {
            o oVar = this.f26983h;
            int i13 = oVar.f26985b;
            if (i12 >= i13) {
                return;
            }
            short[] sArr = this.f26978c;
            int i14 = (oVar.k * i13) + i12;
            short[] sArr2 = this.f26979d;
            int i15 = (i11 * i13) + i12;
            short s4 = sArr2[i15];
            short s9 = sArr2[i15 + i13];
            long j13 = ((long) oVar.f26996n) * j11;
            int i16 = oVar.f26995m;
            long j14 = ((long) (i16 + 1)) * j12;
            long j15 = j14 - j13;
            long j16 = j14 - (((long) i16) * j12);
            sArr[i14] = (short) ((((j16 - j15) * ((long) s9)) + (((long) s4) * j15)) / j16);
            i12++;
        }
    }

    @Override // l2.m
    public final void j(int i11) {
        this.f26978c = r(this.f26978c, this.f26983h.k, i11);
    }

    @Override // l2.m
    public final boolean k() {
        int i11 = this.f26980e;
        if (i11 != 0 && this.f26983h.f26998p != 0 && this.f26981f <= i11 * 3 && i11 * 2 > this.f26982g * 3) {
            return true;
        }
        return false;
    }

    @Override // l2.m
    public final Object l() {
        return this.f26979d;
    }

    @Override // l2.m
    public final void m(int i11, int i12, int i13, int i14, int i15) {
        short[] sArr = this.f26978c;
        short[] sArr2 = this.f26977b;
        for (int i16 = 0; i16 < i12; i16++) {
            int i17 = (i13 * i12) + i16;
            int i18 = (i15 * i12) + i16;
            int i19 = (i14 * i12) + i16;
            for (int i21 = 0; i21 < i11; i21++) {
                sArr[i17] = (short) (((sArr2[i18] * i21) + ((i11 - i21) * sArr2[i19])) / i11);
                i17 += i12;
                i19 += i12;
                i18 += i12;
            }
        }
    }

    @Override // l2.m
    public final void n(int i11) {
        this.f26979d = r(this.f26979d, this.f26983h.f26994l, i11);
    }

    @Override // l2.m
    public final int o() {
        return 2;
    }

    @Override // l2.m
    public final void p(int i11) {
        this.f26977b = r(this.f26977b, this.f26983h.f26993j, i11);
    }

    @Override // l2.m
    public final int q(int i11, int i12) {
        return s(this.f26976a, 0, i11, i12);
    }

    public final short[] r(short[] sArr, int i11, int i12) {
        int length = sArr.length;
        int i13 = this.f26983h.f26985b;
        int i14 = length / i13;
        return i11 + i12 <= i14 ? sArr : Arrays.copyOf(sArr, (((i14 * 3) / 2) + i12) * i13);
    }

    public final int s(short[] sArr, int i11, int i12, int i13) {
        int i14 = i11 * this.f26983h.f26985b;
        int i15 = 255;
        int i16 = 1;
        int i17 = 0;
        int i18 = 0;
        while (i12 <= i13) {
            int iAbs = 0;
            for (int i19 = 0; i19 < i12; i19++) {
                iAbs += Math.abs(sArr[i14 + i19] - sArr[(i14 + i12) + i19]);
            }
            if (iAbs * i17 < i16 * i12) {
                i17 = i12;
                i16 = iAbs;
            }
            if (iAbs * i15 > i18 * i12) {
                i15 = i12;
                i18 = iAbs;
            }
            i12++;
        }
        this.f26980e = i16 / i17;
        this.f26981f = i18 / i15;
        return i17;
    }
}
