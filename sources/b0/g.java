package b0;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g extends i {
    public int A0;
    public c0.b B0;
    public e0.e C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public int H0;
    public int I0;
    public float J0;
    public float K0;
    public float L0;
    public float M0;
    public float N0;
    public float O0;
    public int P0;
    public int Q0;
    public int R0;
    public int S0;
    public int T0;
    public int U0;
    public int V0;
    public ArrayList W0;
    public d[] X0;
    public d[] Y0;
    public int[] Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public d[] f2032a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public int f2033b1;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f2034s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f2035t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f2036u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f2037v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public int f2038w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f2039x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f2040y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f2041z0;

    @Override // b0.i
    public final void S() {
        for (int i11 = 0; i11 < this.f2047r0; i11++) {
            d dVar = this.q0[i11];
            if (dVar != null) {
                dVar.F = true;
            }
        }
    }

    public final int T(d dVar, int i11) {
        d dVar2;
        if (dVar != null) {
            int[] iArr = dVar.f1995p0;
            if (iArr[1] == 3) {
                int i12 = dVar.f1998s;
                if (i12 != 0) {
                    if (i12 == 2) {
                        int i13 = (int) (dVar.f2005z * i11);
                        if (i13 != dVar.k()) {
                            dVar.f1978g = true;
                            V(iArr[0], dVar.q(), 1, i13, dVar);
                        }
                        return i13;
                    }
                    dVar2 = dVar;
                    if (i12 == 1) {
                        return dVar2.k();
                    }
                    if (i12 == 3) {
                        return (int) ((dVar2.q() * dVar2.W) + 0.5f);
                    }
                }
            } else {
                dVar2 = dVar;
            }
            return dVar2.k();
        }
        return 0;
    }

    public final int U(d dVar, int i11) {
        d dVar2;
        if (dVar != null) {
            int[] iArr = dVar.f1995p0;
            if (iArr[0] == 3) {
                int i12 = dVar.f1997r;
                if (i12 != 0) {
                    if (i12 == 2) {
                        int i13 = (int) (dVar.f2002w * i11);
                        if (i13 != dVar.q()) {
                            dVar.f1978g = true;
                            V(1, i13, iArr[1], dVar.k(), dVar);
                        }
                        return i13;
                    }
                    dVar2 = dVar;
                    if (i12 == 1) {
                        return dVar2.q();
                    }
                    if (i12 == 3) {
                        return (int) ((dVar2.k() * dVar2.W) + 0.5f);
                    }
                }
            } else {
                dVar2 = dVar;
            }
            return dVar2.q();
        }
        return 0;
    }

    public final void V(int i11, int i12, int i13, int i14, d dVar) {
        e0.e eVar;
        d dVar2;
        c0.b bVar = this.B0;
        while (true) {
            eVar = this.C0;
            if (eVar != null || (dVar2 = this.T) == null) {
                break;
            } else {
                this.C0 = ((e) dVar2).f2009u0;
            }
        }
        bVar.f3830a = i11;
        bVar.f3831b = i13;
        bVar.f3832c = i12;
        bVar.f3833d = i14;
        eVar.b(dVar, bVar);
        dVar.O(bVar.f3834e);
        dVar.L(bVar.f3835f);
        dVar.E = bVar.f3837h;
        dVar.I(bVar.f3836g);
    }

    @Override // b0.d
    public final void b(z.b bVar, boolean z5) {
        float f10;
        int i11;
        ArrayList arrayList = this.W0;
        super.b(bVar, z5);
        d dVar = this.T;
        boolean z11 = dVar != null && ((e) dVar).f2010v0;
        int i12 = this.T0;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 == 3) {
                        int size = arrayList.size();
                        int i13 = 0;
                        while (i13 < size) {
                            ((f) arrayList.get(i13)).b(i13, z11, i13 == size + (-1));
                            i13++;
                        }
                    }
                } else if (this.Z0 != null && this.Y0 != null && this.X0 != null) {
                    for (int i14 = 0; i14 < this.f2033b1; i14++) {
                        this.f2032a1[i14].D();
                    }
                    int[] iArr = this.Z0;
                    int i15 = iArr[0];
                    int i16 = iArr[1];
                    float f11 = this.J0;
                    d dVar2 = null;
                    int i17 = 0;
                    while (i17 < i15) {
                        if (z11) {
                            i11 = (i15 - i17) - 1;
                            f10 = 1.0f - this.J0;
                        } else {
                            f10 = f11;
                            i11 = i17;
                        }
                        d dVar3 = this.Y0[i11];
                        if (dVar3 != null) {
                            c cVar = dVar3.I;
                            if (dVar3.f1979g0 != 8) {
                                if (i17 == 0) {
                                    dVar3.f(cVar, this.I, this.f2038w0);
                                    dVar3.f1983i0 = this.D0;
                                    dVar3.f1973d0 = f10;
                                }
                                if (i17 == i15 - 1) {
                                    dVar3.f(dVar3.K, this.K, this.f2039x0);
                                }
                                if (i17 > 0 && dVar2 != null) {
                                    c cVar2 = dVar2.K;
                                    dVar3.f(cVar, cVar2, this.P0);
                                    dVar2.f(cVar2, cVar, 0);
                                }
                                dVar2 = dVar3;
                            }
                        }
                        i17++;
                        f11 = f10;
                    }
                    for (int i18 = 0; i18 < i16; i18++) {
                        d dVar4 = this.X0[i18];
                        if (dVar4 != null) {
                            c cVar3 = dVar4.J;
                            if (dVar4.f1979g0 != 8) {
                                if (i18 == 0) {
                                    dVar4.f(cVar3, this.J, this.f2034s0);
                                    dVar4.f1985j0 = this.E0;
                                    dVar4.f1975e0 = this.K0;
                                }
                                if (i18 == i16 - 1) {
                                    dVar4.f(dVar4.L, this.L, this.f2035t0);
                                }
                                if (i18 > 0 && dVar2 != null) {
                                    c cVar4 = dVar2.L;
                                    dVar4.f(cVar3, cVar4, this.Q0);
                                    dVar2.f(cVar4, cVar3, 0);
                                }
                                dVar2 = dVar4;
                            }
                        }
                    }
                    for (int i19 = 0; i19 < i15; i19++) {
                        for (int i21 = 0; i21 < i16; i21++) {
                            int i22 = (i21 * i15) + i19;
                            if (this.V0 == 1) {
                                i22 = (i19 * i16) + i21;
                            }
                            d[] dVarArr = this.f2032a1;
                            if (i22 < dVarArr.length) {
                                d dVar5 = dVarArr[i22];
                                if (dVar5 != null) {
                                    if (dVar5.f1979g0 != 8) {
                                        d dVar6 = this.Y0[i19];
                                        d dVar7 = this.X0[i21];
                                        if (dVar5 != dVar6) {
                                            dVar5.f(dVar5.I, dVar6.I, 0);
                                            dVar5.f(dVar5.K, dVar6.K, 0);
                                        }
                                        if (dVar5 != dVar7) {
                                            dVar5.f(dVar5.J, dVar7.J, 0);
                                            dVar5.f(dVar5.L, dVar7.L, 0);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                this.f2040y0 = false;
            }
            int size2 = arrayList.size();
            int i23 = 0;
            while (i23 < size2) {
                ((f) arrayList.get(i23)).b(i23, z11, i23 == size2 + (-1));
                i23++;
            }
        } else if (arrayList.size() > 0) {
            ((f) arrayList.get(0)).b(0, z11, true);
        }
        this.f2040y0 = false;
    }
}
