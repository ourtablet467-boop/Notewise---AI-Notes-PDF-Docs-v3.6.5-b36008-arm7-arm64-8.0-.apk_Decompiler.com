package g4;

import dw.r2;
import uc.c1;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public interface k {
    default d a(byte[] bArr, int i11, int i12) {
        c1 c1VarK = f1.k();
        i(bArr, 0, i12, j.f19898c, new r2(c1VarK, 9));
        return new b(c1VarK.g());
    }

    int g();

    void i(byte[] bArr, int i11, int i12, j jVar, n2.f fVar);

    default void reset() {
    }
}
