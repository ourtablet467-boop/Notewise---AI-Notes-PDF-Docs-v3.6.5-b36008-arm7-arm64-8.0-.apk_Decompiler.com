package b0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends i {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f1937s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f1938t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f1939u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f1940v0;

    @Override // b0.d
    public final boolean A() {
        return this.f1940v0;
    }

    @Override // b0.d
    public final boolean B() {
        return this.f1940v0;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    public final boolean T() {
        int i11;
        int i12;
        boolean z5 = true;
        int i13 = 0;
        while (true) {
            i11 = this.f2047r0;
            if (i13 >= i11) {
                break;
            }
            d dVar = this.q0[i13];
            if (this.f1938t0 || dVar.c()) {
                int i14 = this.f1937s0;
                if (i14 == 0 || i14 == 1) {
                    if (dVar.A()) {
                        i12 = this.f1937s0;
                        if (i12 != 2 || i12 == 3) {
                            if (!dVar.B()) {
                            }
                        }
                    }
                    z5 = false;
                } else {
                    i12 = this.f1937s0;
                    if (i12 != 2) {
                        if (!dVar.B()) {
                            z5 = false;
                        }
                    } else if (!dVar.B()) {
                        z5 = false;
                    }
                }
            }
            i13++;
        }
        if (!z5 || i11 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z11 = false;
        for (int i15 = 0; i15 < this.f2047r0; i15++) {
            d dVar2 = this.q0[i15];
            if (this.f1938t0 || dVar2.c()) {
                if (!z11) {
                    int i16 = this.f1937s0;
                    if (i16 == 0) {
                        iMax = dVar2.i(2).d();
                    } else if (i16 == 1) {
                        iMax = dVar2.i(4).d();
                    } else if (i16 == 2) {
                        iMax = dVar2.i(3).d();
                    } else if (i16 == 3) {
                        iMax = dVar2.i(5).d();
                    }
                    z11 = true;
                }
                int i17 = this.f1937s0;
                if (i17 == 0) {
                    iMax = Math.min(iMax, dVar2.i(2).d());
                } else if (i17 == 1) {
                    iMax = Math.max(iMax, dVar2.i(4).d());
                } else if (i17 == 2) {
                    iMax = Math.min(iMax, dVar2.i(3).d());
                } else if (i17 == 3) {
                    iMax = Math.max(iMax, dVar2.i(5).d());
                }
            }
        }
        int i18 = iMax + this.f1939u0;
        int i19 = this.f1937s0;
        if (i19 == 0 || i19 == 1) {
            J(i18, i18);
        } else {
            K(i18, i18);
        }
        this.f1940v0 = true;
        return true;
    }

    public final int U() {
        int i11 = this.f1937s0;
        if (i11 == 0 || i11 == 1) {
            return 0;
        }
        return (i11 == 2 || i11 == 3) ? 1 : -1;
    }

    @Override // b0.d
    public final void b(z.b bVar, boolean z5) {
        boolean z11;
        int i11;
        int i12;
        c[] cVarArr = this.Q;
        c cVar = this.I;
        cVarArr[0] = cVar;
        int i13 = 2;
        c cVar2 = this.J;
        cVarArr[2] = cVar2;
        c cVar3 = this.K;
        cVarArr[1] = cVar3;
        c cVar4 = this.L;
        cVarArr[3] = cVar4;
        for (c cVar5 : cVarArr) {
            cVar5.f1965i = bVar.k(cVar5);
        }
        int i14 = this.f1937s0;
        if (i14 < 0 || i14 >= 4) {
            return;
        }
        c cVar6 = cVarArr[i14];
        if (!this.f1940v0) {
            T();
        }
        if (this.f1940v0) {
            this.f1940v0 = false;
            int i15 = this.f1937s0;
            if (i15 == 0 || i15 == 1) {
                bVar.d(cVar.f1965i, this.Y);
                bVar.d(cVar3.f1965i, this.Y);
                return;
            } else {
                if (i15 == 2 || i15 == 3) {
                    bVar.d(cVar2.f1965i, this.Z);
                    bVar.d(cVar4.f1965i, this.Z);
                    return;
                }
                return;
            }
        }
        int i16 = 0;
        while (true) {
            if (i16 >= this.f2047r0) {
                z11 = false;
                break;
            }
            d dVar = this.q0[i16];
            if ((this.f1938t0 || dVar.c()) && ((((i12 = this.f1937s0) == 0 || i12 == 1) && dVar.f1995p0[0] == 3 && dVar.I.f1962f != null && dVar.K.f1962f != null) || ((i12 == 2 || i12 == 3) && dVar.f1995p0[1] == 3 && dVar.J.f1962f != null && dVar.L.f1962f != null))) {
                z11 = true;
                break;
            }
            i16++;
        }
        boolean z12 = cVar.g() || cVar3.g();
        boolean z13 = cVar2.g() || cVar4.g();
        int i17 = !(!z11 && (((i11 = this.f1937s0) == 0 && z12) || ((i11 == 2 && z13) || ((i11 == 1 && z12) || (i11 == 3 && z13))))) ? 4 : 5;
        int i18 = 0;
        while (i18 < this.f2047r0) {
            d dVar2 = this.q0[i18];
            if (this.f1938t0 || dVar2.c()) {
                z.e eVarK = bVar.k(dVar2.Q[this.f1937s0]);
                c[] cVarArr2 = dVar2.Q;
                int i19 = this.f1937s0;
                c cVar7 = cVarArr2[i19];
                cVar7.f1965i = eVarK;
                c cVar8 = cVar7.f1962f;
                int i21 = (cVar8 == null || cVar8.f1960d != this) ? 0 : cVar7.f1963g;
                if (i19 == 0 || i19 == i13) {
                    z.e eVar = cVar6.f1965i;
                    int i22 = this.f1939u0 - i21;
                    z.a aVarL = bVar.l();
                    z.e eVarM = bVar.m();
                    eVarM.f47320e = 0;
                    aVarL.c(eVar, eVarK, eVarM, i22);
                    bVar.c(aVarL);
                } else {
                    z.e eVar2 = cVar6.f1965i;
                    int i23 = this.f1939u0 + i21;
                    z.a aVarL2 = bVar.l();
                    z.e eVarM2 = bVar.m();
                    eVarM2.f47320e = 0;
                    aVarL2.b(eVar2, eVarK, eVarM2, i23);
                    bVar.c(aVarL2);
                }
                bVar.e(cVar6.f1965i, eVarK, this.f1939u0 + i21, i17);
            }
            i18++;
            i13 = 2;
        }
        int i24 = this.f1937s0;
        if (i24 == 0) {
            bVar.e(cVar3.f1965i, cVar.f1965i, 0, 8);
            bVar.e(cVar.f1965i, this.T.K.f1965i, 0, 4);
            bVar.e(cVar.f1965i, this.T.I.f1965i, 0, 0);
            return;
        }
        if (i24 == 1) {
            bVar.e(cVar.f1965i, cVar3.f1965i, 0, 8);
            bVar.e(cVar.f1965i, this.T.I.f1965i, 0, 4);
            bVar.e(cVar.f1965i, this.T.K.f1965i, 0, 0);
        } else if (i24 == 2) {
            bVar.e(cVar4.f1965i, cVar2.f1965i, 0, 8);
            bVar.e(cVar2.f1965i, this.T.L.f1965i, 0, 4);
            bVar.e(cVar2.f1965i, this.T.J.f1965i, 0, 0);
        } else if (i24 == 3) {
            bVar.e(cVar2.f1965i, cVar4.f1965i, 0, 8);
            bVar.e(cVar2.f1965i, this.T.J.f1965i, 0, 4);
            bVar.e(cVar2.f1965i, this.T.L.f1965i, 0, 0);
        }
    }

    @Override // b0.d
    public final boolean c() {
        return true;
    }

    @Override // b0.d
    public final String toString() {
        String strK = a2.b.k(new StringBuilder("[Barrier] "), this.f1981h0, " {");
        for (int i11 = 0; i11 < this.f2047r0; i11++) {
            d dVar = this.q0[i11];
            if (i11 > 0) {
                strK = xt.c.c(strK, ", ");
            }
            StringBuilder sbC = z.d.c(strK);
            sbC.append(dVar.f1981h0);
            strK = sbC.toString();
        }
        return xt.c.c(strK, "}");
    }
}
