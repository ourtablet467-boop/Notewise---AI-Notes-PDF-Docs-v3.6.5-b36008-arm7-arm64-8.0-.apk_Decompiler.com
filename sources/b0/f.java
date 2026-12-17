package b0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2015a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f2018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f2019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f2020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f2021g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2022h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2023i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2024j;
    public int k;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f2030q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ g f2031r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f2016b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2017c = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2025l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f2026m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2027n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2028o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2029p = 0;

    public f(g gVar, int i11, c cVar, c cVar2, c cVar3, c cVar4, int i12) {
        this.f2031r = gVar;
        this.f2015a = i11;
        this.f2018d = cVar;
        this.f2019e = cVar2;
        this.f2020f = cVar3;
        this.f2021g = cVar4;
        this.f2022h = gVar.f2038w0;
        this.f2023i = gVar.f2034s0;
        this.f2024j = gVar.f2039x0;
        this.k = gVar.f2035t0;
        this.f2030q = i12;
    }

    public final void a(d dVar) {
        int i11 = this.f2015a;
        int i12 = 0;
        g gVar = this.f2031r;
        if (i11 == 0) {
            int iU = gVar.U(dVar, this.f2030q);
            if (dVar.f1995p0[0] == 3) {
                this.f2029p++;
                iU = 0;
            }
            int i13 = gVar.P0;
            if (dVar.f1979g0 != 8) {
                i12 = i13;
            }
            this.f2025l = iU + i12 + this.f2025l;
            int iT = gVar.T(dVar, this.f2030q);
            if (this.f2016b == null || this.f2017c < iT) {
                this.f2016b = dVar;
                this.f2017c = iT;
                this.f2026m = iT;
            }
            this.f2028o++;
        }
        int iU2 = gVar.U(dVar, this.f2030q);
        int iT2 = gVar.T(dVar, this.f2030q);
        if (dVar.f1995p0[1] == 3) {
            this.f2029p++;
            iT2 = 0;
        }
        int i14 = gVar.Q0;
        if (dVar.f1979g0 != 8) {
            i12 = i14;
        }
        this.f2026m = iT2 + i12 + this.f2026m;
        if (this.f2016b == null || this.f2017c < iU2) {
            this.f2016b = dVar;
            this.f2017c = iU2;
            this.f2025l = iU2;
        }
        this.f2028o++;
    }

    public final void b(int i11, boolean z5, boolean z11) {
        g gVar;
        int i12;
        int i13;
        d dVar;
        boolean z12;
        char c8;
        float f10;
        float f11;
        int i14;
        float f12;
        float f13;
        int i15;
        int i16 = this.f2028o;
        int i17 = 0;
        while (true) {
            gVar = this.f2031r;
            if (i17 >= i16 || (i15 = this.f2027n + i17) >= gVar.f2033b1) {
                break;
            }
            d dVar2 = gVar.f2032a1[i15];
            if (dVar2 != null) {
                dVar2.D();
            }
            i17++;
        }
        if (i16 == 0 || this.f2016b == null) {
            return;
        }
        boolean z13 = z11 && i11 == 0;
        int i18 = -1;
        int i19 = -1;
        for (int i21 = 0; i21 < i16; i21++) {
            int i22 = this.f2027n + (z5 ? (i16 - 1) - i21 : i21);
            if (i22 >= gVar.f2033b1) {
                break;
            }
            d dVar3 = gVar.f2032a1[i22];
            if (dVar3 != null && dVar3.f1979g0 == 0) {
                if (i18 == -1) {
                    i18 = i21;
                }
                i19 = i21;
            }
        }
        if (this.f2015a == 0) {
            d dVar4 = this.f2016b;
            dVar4.f1985j0 = gVar.E0;
            c cVar = dVar4.L;
            c cVar2 = dVar4.J;
            int i23 = this.f2023i;
            if (i11 > 0) {
                i23 += gVar.Q0;
            }
            cVar2.a(this.f2019e, i23);
            if (z11) {
                cVar.a(this.f2021g, this.k);
            }
            if (i11 > 0) {
                this.f2019e.f1960d.L.a(cVar2, 0);
            }
            if (gVar.S0 != 3 || dVar4.E) {
                dVar = dVar4;
                break;
            }
            int i24 = 0;
            while (true) {
                if (i24 < i16) {
                    int i25 = this.f2027n + (z5 ? (i16 - 1) - i24 : i24);
                    if (i25 < gVar.f2033b1) {
                        dVar = gVar.f2032a1[i25];
                        if (dVar.E) {
                            break;
                        } else {
                            i24++;
                        }
                    }
                }
                dVar = dVar4;
                break;
            }
            int i26 = 0;
            d dVar5 = null;
            while (i26 < i16) {
                int i27 = z5 ? (i16 - 1) - i26 : i26;
                int i28 = this.f2027n + i27;
                if (i28 >= gVar.f2033b1) {
                    return;
                }
                d dVar6 = gVar.f2032a1[i28];
                if (dVar6 == null) {
                    i16 = i16;
                    z12 = z13;
                    i19 = i19;
                    c8 = 3;
                } else {
                    c cVar3 = dVar6.L;
                    c cVar4 = dVar6.J;
                    c cVar5 = dVar6.I;
                    z12 = z13;
                    if (i26 == 0) {
                        dVar6.f(cVar5, this.f2018d, this.f2022h);
                    }
                    if (i27 == 0) {
                        int i29 = gVar.D0;
                        if (z5) {
                            f10 = 1.0f;
                            f11 = 1.0f - gVar.J0;
                        } else {
                            f10 = 1.0f;
                            f11 = gVar.J0;
                        }
                        if (this.f2027n != 0 || (i14 = gVar.F0) == -1) {
                            if (!z11 || (i14 = gVar.H0) == -1) {
                                i14 = i29;
                                f12 = f11;
                            } else if (z5) {
                                f13 = gVar.N0;
                                f12 = f10 - f13;
                            } else {
                                f12 = gVar.N0;
                            }
                        } else if (z5) {
                            f13 = gVar.L0;
                            f12 = f10 - f13;
                        } else {
                            f12 = gVar.L0;
                        }
                        dVar6.f1983i0 = i14;
                        dVar6.f1973d0 = f12;
                    }
                    if (i26 == i16 - 1) {
                        dVar6.f(dVar6.K, this.f2020f, this.f2024j);
                    }
                    if (dVar5 != null) {
                        c cVar6 = dVar5.K;
                        cVar5.a(cVar6, gVar.P0);
                        if (i26 == i18) {
                            int i31 = this.f2022h;
                            if (cVar5.h()) {
                                cVar5.f1964h = i31;
                            }
                        }
                        cVar6.a(cVar5, 0);
                        if (i26 == i19 + 1) {
                            int i32 = this.f2024j;
                            if (cVar6.h()) {
                                cVar6.f1964h = i32;
                            }
                        }
                    }
                    if (dVar6 != dVar4) {
                        int i33 = gVar.S0;
                        c8 = 3;
                        if (i33 == 3 && dVar.E && dVar6 != dVar && dVar6.E) {
                            dVar6.M.a(dVar.M, 0);
                        } else if (i33 == 0) {
                            cVar4.a(cVar2, 0);
                        } else if (i33 == 1) {
                            cVar3.a(cVar, 0);
                        } else if (z12) {
                            cVar4.a(this.f2019e, this.f2023i);
                            cVar3.a(this.f2021g, this.k);
                        } else {
                            cVar4.a(cVar2, 0);
                            cVar3.a(cVar, 0);
                        }
                    } else {
                        c8 = 3;
                    }
                    dVar5 = dVar6;
                }
                i26++;
                z13 = z12;
                i19 = i19;
                i16 = i16;
            }
            return;
        }
        int i34 = i16;
        boolean z14 = z13;
        int i35 = i19;
        d dVar7 = this.f2016b;
        dVar7.f1983i0 = gVar.D0;
        c cVar7 = dVar7.I;
        c cVar8 = dVar7.K;
        int i36 = this.f2022h;
        if (i11 > 0) {
            i36 += gVar.P0;
        }
        if (z5) {
            cVar8.a(this.f2020f, i36);
            if (z11) {
                cVar7.a(this.f2018d, this.f2024j);
            }
            if (i11 > 0) {
                this.f2020f.f1960d.I.a(cVar8, 0);
            }
        } else {
            cVar7.a(this.f2018d, i36);
            if (z11) {
                cVar8.a(this.f2020f, this.f2024j);
            }
            if (i11 > 0) {
                this.f2018d.f1960d.K.a(cVar7, 0);
            }
        }
        int i37 = 0;
        d dVar8 = null;
        while (true) {
            int i38 = i34;
            if (i37 >= i38 || (i12 = this.f2027n + i37) >= gVar.f2033b1) {
                return;
            }
            d dVar9 = gVar.f2032a1[i12];
            if (dVar9 == null) {
                i34 = i38;
            } else {
                c cVar9 = dVar9.J;
                c cVar10 = dVar9.K;
                c cVar11 = dVar9.I;
                if (i37 == 0) {
                    dVar9.f(cVar9, this.f2019e, this.f2023i);
                    int i39 = gVar.E0;
                    float f14 = gVar.K0;
                    if (this.f2027n == 0) {
                        int i41 = gVar.G0;
                        i34 = i38;
                        i13 = -1;
                        if (i41 != -1) {
                            f14 = gVar.M0;
                        }
                        i39 = i41;
                        dVar9.f1985j0 = i39;
                        dVar9.f1975e0 = f14;
                    } else {
                        i34 = i38;
                        i13 = -1;
                    }
                    if (z11 && (i41 = gVar.I0) != i13) {
                        f14 = gVar.O0;
                        i39 = i41;
                    }
                    dVar9.f1985j0 = i39;
                    dVar9.f1975e0 = f14;
                } else {
                    i34 = i38;
                }
                if (i37 == i34 - 1) {
                    dVar9.f(dVar9.L, this.f2021g, this.k);
                }
                if (dVar8 != null) {
                    c cVar12 = dVar8.L;
                    cVar9.a(cVar12, gVar.Q0);
                    if (i37 == i18) {
                        int i42 = this.f2023i;
                        if (cVar9.h()) {
                            cVar9.f1964h = i42;
                        }
                    }
                    cVar12.a(cVar9, 0);
                    if (i37 == i35 + 1) {
                        int i43 = this.k;
                        if (cVar12.h()) {
                            cVar12.f1964h = i43;
                        }
                    }
                }
                if (dVar9 != dVar7) {
                    if (z5) {
                        int i44 = gVar.R0;
                        if (i44 == 0) {
                            cVar10.a(cVar8, 0);
                        } else if (i44 == 1) {
                            cVar11.a(cVar7, 0);
                        } else if (i44 == 2) {
                            cVar11.a(cVar7, 0);
                            cVar10.a(cVar8, 0);
                        }
                    } else {
                        int i45 = gVar.R0;
                        if (i45 == 0) {
                            cVar11.a(cVar7, 0);
                        } else if (i45 == 1) {
                            cVar10.a(cVar8, 0);
                        } else if (i45 == 2) {
                            if (z14) {
                                cVar11.a(this.f2018d, this.f2022h);
                                cVar10.a(this.f2020f, this.f2024j);
                            } else {
                                cVar11.a(cVar7, 0);
                                cVar10.a(cVar8, 0);
                            }
                        }
                    }
                }
                dVar8 = dVar9;
            }
            i37++;
        }
    }

    public final int c() {
        return this.f2015a == 1 ? this.f2026m - this.f2031r.Q0 : this.f2026m;
    }

    public final int d() {
        return this.f2015a == 0 ? this.f2025l - this.f2031r.P0 : this.f2025l;
    }

    public final void e(int i11) {
        g gVar;
        int i12;
        int i13 = this.f2029p;
        if (i13 == 0) {
            return;
        }
        int i14 = this.f2028o;
        int i15 = i11 / i13;
        int i16 = 0;
        while (true) {
            gVar = this.f2031r;
            if (i16 >= i14 || (i12 = this.f2027n + i16) >= gVar.f2033b1) {
                break;
                break;
            }
            d dVar = gVar.f2032a1[i12];
            if (this.f2015a == 0) {
                if (dVar != null) {
                    int[] iArr = dVar.f1995p0;
                    if (iArr[0] == 3 && dVar.f1997r == 0) {
                        gVar.V(1, i15, iArr[1], dVar.k(), dVar);
                    }
                }
                i16++;
            } else if (dVar != null) {
                int[] iArr2 = dVar.f1995p0;
                if (iArr2[1] == 3 && dVar.f1998s == 0) {
                    int i17 = i15;
                    gVar.V(iArr2[0], dVar.q(), 1, i17, dVar);
                    i15 = i17;
                }
            }
            i16++;
        }
        this.f2025l = 0;
        this.f2026m = 0;
        this.f2016b = null;
        this.f2017c = 0;
        int i18 = this.f2028o;
        for (int i19 = 0; i19 < i18; i19++) {
            int i21 = this.f2027n + i19;
            if (i21 >= gVar.f2033b1) {
                return;
            }
            d dVar2 = gVar.f2032a1[i21];
            if (this.f2015a == 0) {
                int iQ = dVar2.q();
                int i22 = gVar.P0;
                if (dVar2.f1979g0 == 8) {
                    i22 = 0;
                }
                this.f2025l = iQ + i22 + this.f2025l;
                int iT = gVar.T(dVar2, this.f2030q);
                if (this.f2016b == null || this.f2017c < iT) {
                    this.f2016b = dVar2;
                    this.f2017c = iT;
                    this.f2026m = iT;
                }
            } else {
                int iU = gVar.U(dVar2, this.f2030q);
                int iT2 = gVar.T(dVar2, this.f2030q);
                int i23 = gVar.Q0;
                if (dVar2.f1979g0 == 8) {
                    i23 = 0;
                }
                this.f2026m = iT2 + i23 + this.f2026m;
                if (this.f2016b == null || this.f2017c < iU) {
                    this.f2016b = dVar2;
                    this.f2017c = iU;
                    this.f2025l = iU;
                }
            }
        }
    }

    public final void f(int i11, c cVar, c cVar2, c cVar3, c cVar4, int i12, int i13, int i14, int i15, int i16) {
        this.f2015a = i11;
        this.f2018d = cVar;
        this.f2019e = cVar2;
        this.f2020f = cVar3;
        this.f2021g = cVar4;
        this.f2022h = i12;
        this.f2023i = i13;
        this.f2024j = i14;
        this.k = i15;
        this.f2030q = i16;
    }
}
