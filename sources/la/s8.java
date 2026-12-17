package la;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class s8 {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void a(g4.d dVar, int i11, n2.f fVar) {
        long jC = dVar.c(i11);
        List listH = dVar.h(jC);
        if (listH.isEmpty()) {
            return;
        }
        if (i11 == dVar.i() - 1) {
            throw new IllegalStateException();
        }
        long jC2 = dVar.c(i11 + 1) - dVar.c(i11);
        if (jC2 > 0) {
            fVar.accept(new g4.a(jC, jC2, listH));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    public static void b(g4.d dVar, g4.j jVar, n2.f fVar) {
        int iA;
        boolean z5;
        long j11 = jVar.f19899a;
        if (j11 == -9223372036854775807L) {
            iA = 0;
        } else {
            iA = dVar.a(j11);
            if (iA == -1) {
                iA = dVar.i();
            }
            if (iA > 0 && dVar.c(iA - 1) == j11) {
                iA--;
            }
        }
        if (j11 == -9223372036854775807L || iA >= dVar.i()) {
            z5 = false;
        } else {
            List listH = dVar.h(j11);
            long jC = dVar.c(iA);
            if (listH.isEmpty()) {
                z5 = false;
            } else {
                long j12 = jVar.f19899a;
                if (j12 < jC) {
                    fVar.accept(new g4.a(j12, jC - j12, listH));
                    z5 = true;
                } else {
                    z5 = false;
                }
            }
        }
        for (int i11 = iA; i11 < dVar.i(); i11++) {
            a(dVar, i11, fVar);
        }
        if (jVar.f19900b) {
            if (z5) {
                iA--;
            }
            for (int i12 = 0; i12 < iA; i12++) {
                a(dVar, i12, fVar);
            }
            if (z5) {
                fVar.accept(new g4.a(dVar.c(iA), j11 - dVar.c(iA), dVar.h(j11)));
            }
        }
    }
}
