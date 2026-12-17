package e0;

import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends ViewGroup.MarginLayoutParams {
    public int A;
    public int B;
    public int C;
    public int D;
    public float E;
    public float F;
    public String G;
    public float H;
    public float I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public float R;
    public float S;
    public int T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public String Y;
    public int Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17388a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f17389a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17390b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f17391b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f17392c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f17393c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f17394d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f17395d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17396e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f17397e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17398f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f17399f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17400g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public int f17401g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17402h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f17403h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17404i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public int f17405i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f17406j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f17407j0;
    public int k;
    public int k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f17408l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public float f17409l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f17410m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f17411m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f17412n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f17413n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f17414o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public float f17415o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f17416p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public b0.d f17417p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f17418q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f17419r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f17420s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f17421t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f17422u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f17423v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f17424w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f17425x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f17426y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f17427z;

    public final void a() {
        this.f17395d0 = false;
        this.f17389a0 = true;
        this.f17391b0 = true;
        int i11 = ((ViewGroup.MarginLayoutParams) this).width;
        if (i11 == -2 && this.W) {
            this.f17389a0 = false;
            if (this.L == 0) {
                this.L = 1;
            }
        }
        int i12 = ((ViewGroup.MarginLayoutParams) this).height;
        if (i12 == -2 && this.X) {
            this.f17391b0 = false;
            if (this.M == 0) {
                this.M = 1;
            }
        }
        if (i11 == 0 || i11 == -1) {
            this.f17389a0 = false;
            if (i11 == 0 && this.L == 1) {
                ((ViewGroup.MarginLayoutParams) this).width = -2;
                this.W = true;
            }
        }
        if (i12 == 0 || i12 == -1) {
            this.f17391b0 = false;
            if (i12 == 0 && this.M == 1) {
                ((ViewGroup.MarginLayoutParams) this).height = -2;
                this.X = true;
            }
        }
        if (this.f17392c == -1.0f && this.f17388a == -1 && this.f17390b == -1) {
            return;
        }
        this.f17395d0 = true;
        this.f17389a0 = true;
        this.f17391b0 = true;
        if (!(this.f17417p0 instanceof b0.h)) {
            this.f17417p0 = new b0.h();
        }
        ((b0.h) this.f17417p0).S(this.V);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x018b  */
    /* JADX WARN: Code duplicated, block: B:18:0x006f  */
    /* JADX WARN: Code duplicated, block: B:21:0x007a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0085  */
    /* JADX WARN: Code duplicated, block: B:27:0x008f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0099  */
    /* JADX WARN: Code duplicated, block: B:67:0x0126  */
    /* JADX WARN: Code duplicated, block: B:75:0x013e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0147  */
    /* JADX WARN: Code duplicated, block: B:80:0x014f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0155  */
    /* JADX WARN: Code duplicated, block: B:84:0x015e  */
    /* JADX WARN: Code duplicated, block: B:90:0x016b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0174  */
    /* JADX WARN: Code duplicated, block: B:96:0x017c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0182  */
    @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
    public final void resolveLayoutDirection(int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i21 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
        int i22 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
        super.resolveLayoutDirection(i11);
        boolean z5 = false;
        boolean z11 = 1 == getLayoutDirection();
        this.f17403h0 = -1;
        this.f17405i0 = -1;
        this.f17399f0 = -1;
        this.f17401g0 = -1;
        this.f17407j0 = this.f17424w;
        this.k0 = this.f17426y;
        float f10 = this.E;
        this.f17409l0 = f10;
        int i23 = this.f17388a;
        this.f17411m0 = i23;
        int i24 = this.f17390b;
        this.f17413n0 = i24;
        float f11 = this.f17392c;
        this.f17415o0 = f11;
        if (z11) {
            int i25 = this.f17420s;
            if (i25 == -1) {
                int i26 = this.f17421t;
                if (i26 != -1) {
                    this.f17405i0 = i26;
                }
                i16 = this.f17422u;
                if (i16 != -1) {
                    this.f17401g0 = i16;
                    z5 = true;
                }
                i17 = this.f17423v;
                if (i17 != -1) {
                    this.f17399f0 = i17;
                    z5 = true;
                }
                i18 = this.A;
                if (i18 != Integer.MIN_VALUE) {
                    this.k0 = i18;
                }
                i19 = this.B;
                if (i19 != Integer.MIN_VALUE) {
                    this.f17407j0 = i19;
                }
                if (z5) {
                    this.f17409l0 = 1.0f - f10;
                }
                if (!this.f17395d0 && this.V == 1 && this.f17394d) {
                    if (f11 != -1.0f) {
                        this.f17415o0 = 1.0f - f11;
                        this.f17411m0 = -1;
                        this.f17413n0 = -1;
                    } else if (i23 != -1) {
                        this.f17413n0 = i23;
                        this.f17411m0 = -1;
                        this.f17415o0 = -1.0f;
                    } else if (i24 != -1) {
                        this.f17411m0 = i24;
                        this.f17413n0 = -1;
                        this.f17415o0 = -1.0f;
                    }
                }
                if (this.f17422u == -1 && this.f17423v == -1 && this.f17421t == -1 && this.f17420s == -1) {
                    i12 = this.f17400g;
                    if (i12 != -1) {
                        this.f17403h0 = i12;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin > 0 && i22 > 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i22;
                        }
                        i14 = this.f17396e;
                        if (i14 != -1) {
                            this.f17399f0 = i14;
                            if (((ViewGroup.MarginLayoutParams) this).leftMargin <= 0 && i21 > 0) {
                                ((ViewGroup.MarginLayoutParams) this).leftMargin = i21;
                            }
                        } else {
                            i15 = this.f17398f;
                            if (i15 != -1) {
                                this.f17401g0 = i15;
                                if (((ViewGroup.MarginLayoutParams) this).leftMargin <= 0 && i21 > 0) {
                                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i21;
                                }
                            }
                        }
                    } else {
                        i13 = this.f17402h;
                        if (i13 != -1) {
                            this.f17405i0 = i13;
                            if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0 && i22 > 0) {
                                ((ViewGroup.MarginLayoutParams) this).rightMargin = i22;
                            }
                        }
                    }
                    i14 = this.f17396e;
                    if (i14 != -1) {
                        this.f17399f0 = i14;
                        if (((ViewGroup.MarginLayoutParams) this).leftMargin <= 0) {
                            ((ViewGroup.MarginLayoutParams) this).leftMargin = i21;
                        }
                    } else {
                        i15 = this.f17398f;
                        if (i15 != -1) {
                            this.f17401g0 = i15;
                            if (((ViewGroup.MarginLayoutParams) this).leftMargin <= 0) {
                                ((ViewGroup.MarginLayoutParams) this).leftMargin = i21;
                            }
                        }
                    }
                }
            }
            this.f17403h0 = i25;
            z5 = true;
            i16 = this.f17422u;
            if (i16 != -1) {
                this.f17401g0 = i16;
                z5 = true;
            }
            i17 = this.f17423v;
            if (i17 != -1) {
                this.f17399f0 = i17;
                z5 = true;
            }
            i18 = this.A;
            if (i18 != Integer.MIN_VALUE) {
                this.k0 = i18;
            }
            i19 = this.B;
            if (i19 != Integer.MIN_VALUE) {
                this.f17407j0 = i19;
            }
            if (z5) {
                this.f17409l0 = 1.0f - f10;
            }
            if (!this.f17395d0) {
            }
            if (this.f17422u == -1) {
                i12 = this.f17400g;
                if (i12 != -1) {
                    this.f17403h0 = i12;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin > 0) {
                    }
                    i14 = this.f17396e;
                    if (i14 != -1) {
                        this.f17399f0 = i14;
                        if (((ViewGroup.MarginLayoutParams) this).leftMargin <= 0) {
                            ((ViewGroup.MarginLayoutParams) this).leftMargin = i21;
                        }
                    } else {
                        i15 = this.f17398f;
                        if (i15 != -1) {
                            this.f17401g0 = i15;
                            if (((ViewGroup.MarginLayoutParams) this).leftMargin <= 0) {
                                ((ViewGroup.MarginLayoutParams) this).leftMargin = i21;
                            }
                        }
                    }
                } else {
                    i13 = this.f17402h;
                    if (i13 != -1) {
                        this.f17405i0 = i13;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0) {
                            ((ViewGroup.MarginLayoutParams) this).rightMargin = i22;
                        }
                    }
                }
                i14 = this.f17396e;
                if (i14 != -1) {
                    this.f17399f0 = i14;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin <= 0) {
                        ((ViewGroup.MarginLayoutParams) this).leftMargin = i21;
                    }
                } else {
                    i15 = this.f17398f;
                    if (i15 != -1) {
                        this.f17401g0 = i15;
                        if (((ViewGroup.MarginLayoutParams) this).leftMargin <= 0) {
                            ((ViewGroup.MarginLayoutParams) this).leftMargin = i21;
                        }
                    }
                }
            }
        }
        int i27 = this.f17420s;
        if (i27 != -1) {
            this.f17401g0 = i27;
        }
        int i28 = this.f17421t;
        if (i28 != -1) {
            this.f17399f0 = i28;
        }
        int i29 = this.f17422u;
        if (i29 != -1) {
            this.f17403h0 = i29;
        }
        int i31 = this.f17423v;
        if (i31 != -1) {
            this.f17405i0 = i31;
        }
        int i32 = this.A;
        if (i32 != Integer.MIN_VALUE) {
            this.f17407j0 = i32;
        }
        int i33 = this.B;
        if (i33 != Integer.MIN_VALUE) {
            this.k0 = i33;
        }
        if (this.f17422u == -1) {
            i12 = this.f17400g;
            if (i12 != -1) {
                this.f17403h0 = i12;
                if (((ViewGroup.MarginLayoutParams) this).rightMargin > 0) {
                }
                i14 = this.f17396e;
                if (i14 != -1) {
                    this.f17399f0 = i14;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin <= 0) {
                        ((ViewGroup.MarginLayoutParams) this).leftMargin = i21;
                    }
                } else {
                    i15 = this.f17398f;
                    if (i15 != -1) {
                        this.f17401g0 = i15;
                        if (((ViewGroup.MarginLayoutParams) this).leftMargin <= 0) {
                            ((ViewGroup.MarginLayoutParams) this).leftMargin = i21;
                        }
                    }
                }
            } else {
                i13 = this.f17402h;
                if (i13 != -1) {
                    this.f17405i0 = i13;
                    if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0) {
                        ((ViewGroup.MarginLayoutParams) this).rightMargin = i22;
                    }
                }
            }
            i14 = this.f17396e;
            if (i14 != -1) {
                this.f17399f0 = i14;
                if (((ViewGroup.MarginLayoutParams) this).leftMargin <= 0) {
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i21;
                }
            } else {
                i15 = this.f17398f;
                if (i15 != -1) {
                    this.f17401g0 = i15;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin <= 0) {
                        ((ViewGroup.MarginLayoutParams) this).leftMargin = i21;
                    }
                }
            }
        }
    }
}
