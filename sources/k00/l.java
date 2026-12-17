package k00;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f25429b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25430c;

    public l(int[] iArr) {
        this.f25428a = 1;
        this.f25429b = iArr;
        this.f25430c = iArr.length;
    }

    public static void h(int[] iArr, int i11, int i12) {
        int i13 = ((i11 + i12) / 2) & (-2);
        int i14 = iArr[i13];
        int i15 = iArr[i13 + 1];
        int i16 = i11;
        int i17 = i12;
        while (i16 <= i17) {
            while (i16 < i12) {
                int i18 = iArr[i16] - i14;
                if (i18 == 0) {
                    i18 = i15 - iArr[i16 + 1];
                }
                if (i18 >= 0) {
                    break;
                } else {
                    i16 += 2;
                }
            }
            while (i17 > i11) {
                int i19 = iArr[i17] - i14;
                if (i19 == 0) {
                    i19 = i15 - iArr[i17 + 1];
                }
                if (i19 <= 0) {
                    break;
                } else {
                    i17 -= 2;
                }
            }
            if (i16 <= i17) {
                if (i16 != i17) {
                    int i21 = iArr[i16];
                    iArr[i16] = iArr[i17];
                    iArr[i17] = i21;
                    int i22 = i16 + 1;
                    int i23 = iArr[i22];
                    int i24 = i17 + 1;
                    iArr[i22] = iArr[i24];
                    iArr[i24] = i23;
                }
                i16 += 2;
                i17 -= 2;
            }
        }
        if (i11 < i17) {
            h(iArr, i11, i17);
        }
        if (i16 < i12) {
            h(iArr, i16, i12);
        }
    }

    public void a(int i11, int[] iArr) {
        int i12 = 0;
        if (i11 >= 0) {
            while (i12 < iArr.length) {
                d(iArr[i12], iArr[i12 + 1]);
                i12 += 2;
            }
            return;
        }
        int i13 = 0;
        while (i12 < iArr.length) {
            int i14 = iArr[i12];
            int i15 = iArr[i12 + 1];
            int i16 = i14 - 1;
            if (i13 <= i16) {
                d(i13, i16);
            }
            i13 = i15 + 1;
            i12 += 2;
        }
        if (i13 <= 1114111) {
            d(i13, 1114111);
        }
    }

    public void b(int i11, int i12) {
        if (i11 <= 65 && i12 >= 66639) {
            d(i11, i12);
            return;
        }
        if (i12 < 65 || i11 > 66639) {
            d(i11, i12);
            return;
        }
        if (i11 < 65) {
            d(i11, 64);
            i11 = 65;
        }
        if (i12 > 66639) {
            d(66640, i12);
            i12 = 66639;
        }
        while (i11 <= i12) {
            d(i11, i11);
            for (int iF = rh.l.f(i11); iF != i11; iF = rh.l.f(iF)) {
                d(iF, iF);
            }
            i11++;
        }
    }

    public void c(rh.a aVar, boolean z5) {
        int[] iArrJ = aVar.f38177b;
        if (z5) {
            l lVar = new l(1);
            for (int i11 = 0; i11 < iArrJ.length; i11 += 2) {
                lVar.b(iArrJ[i11], iArrJ[i11 + 1]);
            }
            lVar.f();
            iArrJ = lVar.j();
        }
        a(aVar.f38176a, iArrJ);
    }

    public void d(int i11, int i12) {
        if (this.f25430c > 0) {
            for (int i13 = 2; i13 <= 4; i13 += 2) {
                int i14 = this.f25430c;
                if (i14 >= i13) {
                    int[] iArr = this.f25429b;
                    int i15 = i14 - i13;
                    int i16 = iArr[i15];
                    int i17 = i15 + 1;
                    int i18 = iArr[i17];
                    if (i11 <= i18 + 1 && i16 <= i12 + 1) {
                        if (i11 < i16) {
                            iArr[i15] = i11;
                        }
                        if (i12 > i18) {
                            iArr[i17] = i12;
                            return;
                        }
                        return;
                    }
                }
            }
        }
        int i19 = this.f25430c;
        int i21 = i19 + 2;
        int[] iArr2 = this.f25429b;
        if (iArr2.length < i21) {
            int i22 = i19 * 2;
            if (i21 < i22) {
                i21 = i22;
            }
            int[] iArr3 = new int[i21];
            System.arraycopy(iArr2, 0, iArr3, 0, i19);
            this.f25429b = iArr3;
        }
        int[] iArr4 = this.f25429b;
        int i23 = this.f25430c;
        int i24 = i23 + 1;
        this.f25430c = i24;
        iArr4[i23] = i11;
        this.f25430c = i23 + 2;
        iArr4[i24] = i12;
    }

    public void e(int[][] iArr) {
        for (int[] iArr2 : iArr) {
            int i11 = iArr2[0];
            int i12 = iArr2[1];
            int i13 = iArr2[2];
            if (i13 == 1) {
                d(i11, i12);
            } else {
                while (i11 <= i12) {
                    d(i11, i11);
                    i11 += i13;
                }
            }
        }
    }

    public void f() {
        int i11 = this.f25430c;
        if (i11 < 4) {
            return;
        }
        h(this.f25429b, 0, i11 - 2);
        int i12 = 2;
        for (int i13 = 2; i13 < this.f25430c; i13 += 2) {
            int[] iArr = this.f25429b;
            int i14 = iArr[i13];
            int i15 = iArr[i13 + 1];
            int i16 = i12 - 1;
            int i17 = iArr[i16];
            if (i14 > i17 + 1) {
                iArr[i12] = i14;
                iArr[i12 + 1] = i15;
                i12 += 2;
            } else if (i15 > i17) {
                iArr[i16] = i15;
            }
        }
        this.f25430c = i12;
    }

    public boolean g(int i11) {
        return ((1 << i11) & this.f25430c) != 0;
    }

    public void i(int i11, int i12) {
        int[] iArr = this.f25429b;
        if (i11 >= iArr.length) {
            return;
        }
        this.f25430c = (1 << i11) | this.f25430c;
        iArr[i11] = i12;
    }

    public int[] j() {
        int i11 = this.f25430c;
        int[] iArr = this.f25429b;
        if (i11 == iArr.length) {
            return iArr;
        }
        int[] iArr2 = new int[i11];
        System.arraycopy(iArr, 0, iArr2, 0, i11);
        return iArr2;
    }

    public String toString() {
        switch (this.f25428a) {
            case 1:
                int[] iArr = this.f25429b;
                int i11 = this.f25430c;
                StringBuilder sb2 = new StringBuilder("[");
                for (int i12 = 0; i12 < i11; i12 += 2) {
                    if (i12 > 0) {
                        sb2.append(' ');
                    }
                    int i13 = iArr[i12];
                    int i14 = iArr[i12 + 1];
                    if (i13 == i14) {
                        sb2.append("0x");
                        sb2.append(Integer.toHexString(i13));
                    } else {
                        sb2.append("0x");
                        sb2.append(Integer.toHexString(i13));
                        sb2.append("-0x");
                        sb2.append(Integer.toHexString(i14));
                    }
                }
                sb2.append(']');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public l(int i11) {
        this.f25428a = i11;
        switch (i11) {
            case 1:
                this.f25429b = rh.l.f38295a;
                this.f25430c = 0;
                break;
            default:
                this.f25429b = new int[10];
                break;
        }
    }
}
