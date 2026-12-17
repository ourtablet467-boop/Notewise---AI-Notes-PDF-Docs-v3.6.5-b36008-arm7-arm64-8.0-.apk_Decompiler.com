package c0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class o implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b0.d f3872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f3873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3874d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g f3875e = new g(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3876f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3877g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final f f3878h = new f(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f f3879i = new f(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3880j = 1;

    public o(b0.d dVar) {
        this.f3872b = dVar;
    }

    public static void b(f fVar, f fVar2, int i11) {
        fVar.f3859l.add(fVar2);
        fVar.f3854f = i11;
        fVar2.k.add(fVar);
    }

    public static f h(b0.c cVar) {
        b0.c cVar2 = cVar.f1962f;
        if (cVar2 != null) {
            b0.d dVar = cVar2.f1960d;
            int iE = z.d.e(cVar2.f1961e);
            if (iE == 1) {
                return dVar.f1972d.f3878h;
            }
            if (iE == 2) {
                return dVar.f1974e.f3878h;
            }
            if (iE == 3) {
                return dVar.f1972d.f3879i;
            }
            if (iE == 4) {
                return dVar.f1974e.f3879i;
            }
            if (iE == 5) {
                return dVar.f1974e.k;
            }
        }
        return null;
    }

    public static f i(b0.c cVar, int i11) {
        b0.c cVar2 = cVar.f1962f;
        if (cVar2 != null) {
            b0.d dVar = cVar2.f1960d;
            o oVar = i11 == 0 ? dVar.f1972d : dVar.f1974e;
            int iE = z.d.e(cVar2.f1961e);
            if (iE == 1 || iE == 2) {
                return oVar.f3878h;
            }
            if (iE == 3 || iE == 4) {
                return oVar.f3879i;
            }
        }
        return null;
    }

    public final void c(f fVar, f fVar2, int i11, g gVar) {
        fVar.f3859l.add(fVar2);
        fVar.f3859l.add(this.f3875e);
        fVar.f3856h = i11;
        fVar.f3857i = gVar;
        fVar2.k.add(fVar);
        gVar.k.add(fVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i11, int i12) {
        if (i12 == 0) {
            b0.d dVar = this.f3872b;
            int i13 = dVar.f2001v;
            int iMax = Math.max(dVar.f2000u, i11);
            if (i13 > 0) {
                iMax = Math.min(i13, i11);
            }
            if (iMax != i11) {
                return iMax;
            }
        } else {
            b0.d dVar2 = this.f3872b;
            int i14 = dVar2.f2004y;
            int iMax2 = Math.max(dVar2.f2003x, i11);
            if (i14 > 0) {
                iMax2 = Math.min(i14, i11);
            }
            if (iMax2 != i11) {
                return iMax2;
            }
        }
        return i11;
    }

    public long j() {
        g gVar = this.f3875e;
        if (gVar.f3858j) {
            return gVar.f3855g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Code duplicated, block: B:29:0x007d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0080  */
    /* JADX WARN: Code duplicated, block: B:34:0x008d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0093  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a0  */
    public final void l(b0.c cVar, b0.c cVar2, int i11) {
        g gVar;
        float f10;
        int i12;
        f fVarH = h(cVar);
        f fVarH2 = h(cVar2);
        if (fVarH.f3858j) {
            if (!fVarH2.f3858j) {
                return;
            }
            int iE = cVar.e() + fVarH.f3855g;
            int iE2 = fVarH2.f3855g - cVar2.e();
            int i13 = iE2 - iE;
            g gVar2 = this.f3875e;
            if (!gVar2.f3858j && this.f3874d == 3) {
                int i14 = this.f3871a;
                if (i14 == 0) {
                    gVar2.d(g(i13, i11));
                } else if (i14 == 1) {
                    gVar2.d(Math.min(g(gVar2.f3860m, i11), i13));
                } else if (i14 == 2) {
                    b0.d dVar = this.f3872b;
                    b0.d dVar2 = dVar.T;
                    if (dVar2 != null) {
                        g gVar3 = (i11 == 0 ? dVar2.f1972d : dVar2.f1974e).f3875e;
                        if (gVar3.f3858j) {
                            gVar2.d(g((int) ((gVar3.f3855g * (i11 == 0 ? dVar.f2002w : dVar.f2005z)) + 0.5f), i11));
                        }
                    }
                } else if (i14 == 3) {
                    b0.d dVar3 = this.f3872b;
                    o oVar = dVar3.f1972d;
                    if (oVar.f3874d == 3 && oVar.f3871a == 3) {
                        m mVar = dVar3.f1974e;
                        if (mVar.f3874d != 3 || mVar.f3871a != 3) {
                            if (i11 == 0) {
                                oVar = dVar3.f1974e;
                            }
                            gVar = oVar.f3875e;
                            if (gVar.f3858j) {
                                f10 = dVar3.W;
                                if (i11 == 1) {
                                    i12 = (int) ((gVar.f3855g / f10) + 0.5f);
                                } else {
                                    i12 = (int) ((f10 * gVar.f3855g) + 0.5f);
                                }
                                gVar2.d(i12);
                            }
                        }
                    } else {
                        if (i11 == 0) {
                            oVar = dVar3.f1974e;
                        }
                        gVar = oVar.f3875e;
                        if (gVar.f3858j) {
                            f10 = dVar3.W;
                            if (i11 == 1) {
                                i12 = (int) ((gVar.f3855g / f10) + 0.5f);
                            } else {
                                i12 = (int) ((f10 * gVar.f3855g) + 0.5f);
                            }
                            gVar2.d(i12);
                        }
                    }
                }
            }
            if (!gVar2.f3858j) {
                return;
            }
            int i15 = gVar2.f3855g;
            f fVar = this.f3879i;
            f fVar2 = this.f3878h;
            if (i15 == i13) {
                fVar2.d(iE);
                fVar.d(iE2);
                return;
            }
            float f11 = i11 == 0 ? this.f3872b.f1973d0 : this.f3872b.f1975e0;
            if (fVarH == fVarH2) {
                iE = fVarH.f3855g;
                iE2 = fVarH2.f3855g;
                f11 = 0.5f;
            }
            fVar2.d((int) ((((iE2 - iE) - i15) * f11) + iE + 0.5f));
            fVar.d(fVar2.f3855g + gVar2.f3855g);
        }
    }
}
