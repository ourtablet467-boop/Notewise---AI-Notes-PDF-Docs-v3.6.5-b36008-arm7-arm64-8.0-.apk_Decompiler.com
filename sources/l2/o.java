package l2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f26986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f26987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f26988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f26989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f26990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f26991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final m f26992i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f26993j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f26994l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f26995m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f26996n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f26997o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f26998p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public double f26999q;

    public o(int i11, int i12, float f10, float f11, int i13, boolean z5) {
        this.f26984a = i11;
        this.f26985b = i12;
        this.f26986c = f10;
        this.f26987d = f11;
        this.f26988e = i11 / i13;
        this.f26989f = i11 / 400;
        int i14 = i11 / 65;
        this.f26990g = i14;
        this.f26991h = i14 * 2;
        this.f26992i = z5 ? new l(this) : new n(this);
    }

    public final void a(int i11, int i12) {
        m mVar = this.f26992i;
        mVar.j(i12);
        Object objG = mVar.g();
        int i13 = this.f26985b;
        System.arraycopy(objG, i11 * i13, mVar.h(), this.k * i13, i13 * i12);
        this.k += i12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        float f10;
        int iQ;
        double d11;
        int i11;
        int i12;
        int i13;
        int iRound;
        int i14;
        int i15;
        long j11;
        long j12;
        int i16 = this.k;
        float f11 = this.f26986c;
        float f12 = this.f26987d;
        double d12 = f11 / f12;
        float f13 = this.f26988e * f12;
        int i17 = this.f26984a;
        int i18 = 1;
        m mVar = this.f26992i;
        int i19 = this.f26985b;
        if (d12 > 1.0000100135803223d || d12 < 0.9999899864196777d) {
            int i21 = this.f26993j;
            int i22 = this.f26991h;
            if (i21 >= i22) {
                int i23 = 0;
                while (true) {
                    int i24 = this.f26997o;
                    if (i24 > 0) {
                        int iMin = Math.min(i22, i24);
                        a(i23, iMin);
                        this.f26997o -= iMin;
                        i23 += iMin;
                        f10 = f13;
                        d11 = d12;
                        i13 = i18;
                        i11 = i22;
                    } else {
                        int i25 = i17 > 4000 ? i17 / 4000 : i18;
                        int i26 = this.f26990g;
                        int i27 = this.f26989f;
                        if (i19 == i18 && i25 == i18) {
                            iQ = mVar.e(i23, i27, i26);
                            f10 = f13;
                        } else {
                            mVar.d(i23, i25);
                            f10 = f13;
                            int iQ2 = mVar.q(i27 / i25, i26 / i25);
                            if (i25 != i18) {
                                int i28 = iQ2 * i25;
                                int i29 = i25 * 4;
                                int i31 = i28 - i29;
                                int i32 = i28 + i29;
                                if (i31 >= i27) {
                                    i27 = i31;
                                }
                                if (i32 <= i26) {
                                    i26 = i32;
                                }
                                if (i19 == i18) {
                                    iQ = mVar.e(i23, i27, i26);
                                } else {
                                    mVar.d(i23, i18);
                                    iQ = mVar.q(i27, i26);
                                }
                            } else {
                                iQ = iQ2;
                            }
                        }
                        int i33 = mVar.k() ? this.f26998p : iQ;
                        mVar.f();
                        this.f26998p = iQ;
                        if (d12 > 1.0d) {
                            if (d12 >= 2.0d) {
                                double d13 = (((double) i33) / (d12 - 1.0d)) + this.f26999q;
                                iRound = (int) Math.round(d13);
                                d11 = d12;
                                this.f26999q = d13 - ((double) iRound);
                                mVar = mVar;
                            } else {
                                d11 = d12;
                                double d14 = (((2.0d - d11) * ((double) i33)) / (d11 - 1.0d)) + this.f26999q;
                                int iRound2 = (int) Math.round(d14);
                                this.f26997o = iRound2;
                                this.f26999q = d14 - ((double) iRound2);
                                iRound = i33;
                            }
                            mVar.j(iRound);
                            int i34 = i22;
                            int i35 = iRound;
                            mVar.m(i35, this.f26985b, this.k, i23, i23 + i33);
                            this.k += i35;
                            i23 = i33 + i35 + i23;
                            i11 = i34;
                            i13 = i18;
                        } else {
                            d11 = d12;
                            int i36 = i18;
                            i11 = i22;
                            if (d11 < 0.5d) {
                                double d15 = ((((double) i33) * d11) / (1.0d - d11)) + this.f26999q;
                                int iRound3 = (int) Math.round(d15);
                                this.f26999q = d15 - ((double) iRound3);
                                i12 = iRound3;
                            } else {
                                double d16 = ((((d11 * 2.0d) - 1.0d) * ((double) i33)) / (1.0d - d11)) + this.f26999q;
                                int iRound4 = (int) Math.round(d16);
                                this.f26997o = iRound4;
                                this.f26999q = d16 - ((double) iRound4);
                                i12 = i33;
                            }
                            int i37 = i33 + i12;
                            mVar.j(i37);
                            i13 = i36;
                            System.arraycopy(mVar.g(), i23 * i19, mVar.h(), this.k * i19, i33 * i19);
                            int i38 = i23;
                            mVar.m(i12, this.f26985b, this.k + i33, i33 + i23, i38);
                            this.k += i37;
                            i23 = i38 + i12;
                        }
                    }
                    if (i23 + i11 > i21) {
                        break;
                    }
                    i22 = i11;
                    f13 = f10;
                    i18 = i13;
                    d12 = d11;
                }
                int i39 = this.f26993j - i23;
                System.arraycopy(mVar.g(), i23 * i19, mVar.g(), 0, i39 * i19);
                this.f26993j = i39;
            }
            if (f10 != 1.0f || this.k == i16) {
            }
            long j13 = (long) (i17 / f10);
            long j14 = i17;
            while (j13 != 0 && j14 != 0 && j13 % 2 == 0 && j14 % 2 == 0) {
                j13 /= 2;
                j14 /= 2;
            }
            int i41 = this.k - i16;
            mVar.n(i41);
            System.arraycopy(mVar.h(), i16 * i19, mVar.l(), this.f26994l * i19, i41 * i19);
            this.k = i16;
            this.f26994l += i41;
            int i42 = 0;
            while (true) {
                i14 = this.f26994l - 1;
                if (i42 >= i14) {
                    break;
                }
                while (true) {
                    i15 = this.f26995m + 1;
                    j11 = i15;
                    long j15 = j11 * j13;
                    j12 = this.f26996n;
                    if (j15 <= j12 * j14) {
                        break;
                    }
                    int i43 = i13;
                    mVar.j(i43);
                    mVar.i(j14, j13, i42);
                    this.f26996n += i43;
                    this.k += i43;
                }
                int i44 = i13;
                this.f26995m = i15;
                if (j11 == j14) {
                    this.f26995m = 0;
                    tc.b.q(j12 == j13 ? i44 : 0);
                    this.f26996n = 0;
                }
                i42++;
                i13 = i44;
            }
            if (i14 == 0) {
                return;
            }
            System.arraycopy(mVar.l(), i14 * i19, mVar.l(), 0, (this.f26994l - i14) * i19);
            this.f26994l -= i14;
            return;
        }
        a(0, this.f26993j);
        this.f26993j = 0;
        f10 = f13;
        i13 = 1;
        if (f10 != 1.0f) {
        }
    }
}
