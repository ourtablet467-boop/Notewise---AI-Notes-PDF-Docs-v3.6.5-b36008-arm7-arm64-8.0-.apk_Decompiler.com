package na;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class mf {
    public static int a(h4.f fVar, int i11, int i12, int i13) {
        tc.b.e(Math.max(Math.max(i11, i12), i13) <= 31);
        int i14 = (1 << i11) - 1;
        int i15 = (1 << i12) - 1;
        oa.yb.a(oa.yb.a(i14, i15), 1 << i13);
        if (fVar.b() >= i11) {
            int iG = fVar.g(i11);
            if (iG == i14) {
                if (fVar.b() >= i12) {
                    int iG2 = fVar.g(i12);
                    iG += iG2;
                    if (iG2 == i15) {
                        if (fVar.b() >= i13) {
                            return fVar.g(i13) + iG;
                        }
                    }
                }
            }
            return iG;
        }
        return -1;
    }

    public static void b(h4.f fVar) {
        fVar.p(3);
        fVar.p(8);
        boolean zF = fVar.f();
        boolean zF2 = fVar.f();
        if (zF) {
            fVar.p(5);
        }
        if (zF2) {
            fVar.p(6);
        }
    }

    public static void c(h4.f fVar) {
        int iG;
        int iG2 = fVar.g(2);
        int i11 = 6;
        if (iG2 == 0) {
            fVar.p(6);
            return;
        }
        int i12 = 5;
        int iA = a(fVar, 5, 8, 16) + 1;
        if (iG2 == 1) {
            fVar.p(iA * 7);
            return;
        }
        if (iG2 == 2) {
            boolean zF = fVar.f();
            int i13 = zF ? 1 : 5;
            if (zF) {
                i12 = 7;
            }
            if (zF) {
                i11 = 8;
            }
            int i14 = 0;
            while (i14 < iA) {
                if (fVar.f()) {
                    fVar.p(7);
                    iG = 0;
                } else {
                    if (fVar.g(2) == 3 && fVar.g(i12) * i13 != 0) {
                        fVar.o();
                    }
                    iG = fVar.g(i11) * i13;
                    if (iG != 0 && iG != 180) {
                        fVar.o();
                    }
                    fVar.o();
                }
                if (iG != 0 && iG != 180 && fVar.f()) {
                    i14++;
                }
                i14++;
            }
        }
    }
}
