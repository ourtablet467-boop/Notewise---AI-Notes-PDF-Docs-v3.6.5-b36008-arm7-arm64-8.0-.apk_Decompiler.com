package na;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class lf {
    public static boolean a(j3.j jVar, boolean z5) throws EOFException, InterruptedIOException {
        int i11;
        n2.r rVar = new n2.r(16);
        boolean z11 = true;
        loop0: while (true) {
            while (true) {
                rVar.J(8);
                if (!jVar.h(rVar.f29710a, 0, 8, true)) {
                    break loop0;
                }
                long jB = rVar.B();
                int iM = rVar.m();
                if (jB != 1) {
                    i11 = 8;
                } else {
                    if (!jVar.h(rVar.f29710a, 8, 8, true)) {
                        break loop0;
                    }
                    jB = rVar.F();
                    i11 = 16;
                }
                long j11 = i11;
                if (jB < j11) {
                    break loop0;
                }
                int i12 = (int) (jB - j11);
                if (z11) {
                    if (iM != 1718909296 || i12 < 8) {
                        break loop0;
                        break loop0;
                    }
                    rVar.J(4);
                    jVar.h(rVar.f29710a, 0, 4, false);
                    if (rVar.m() != 1751476579) {
                        break loop0;
                    }
                    if (!z5) {
                        return true;
                    }
                    jVar.a(i12 - 4, false);
                    z11 = false;
                } else {
                    if (iM == 1836086884) {
                        return true;
                    }
                    if (i12 != 0) {
                        jVar.a(i12, false);
                    }
                }
            }
        }
        return false;
    }
}
