package c0;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f3862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ArrayList f3863b;

    public static long a(f fVar, long j11) {
        o oVar = fVar.f3852d;
        ArrayList arrayList = fVar.k;
        if (oVar instanceof j) {
            return j11;
        }
        int size = arrayList.size();
        long jMin = j11;
        for (int i11 = 0; i11 < size; i11++) {
            d dVar = (d) arrayList.get(i11);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f3852d != oVar) {
                    jMin = Math.min(jMin, a(fVar2, ((long) fVar2.f3854f) + j11));
                }
            }
        }
        f fVar3 = oVar.f3879i;
        f fVar4 = oVar.f3878h;
        if (fVar != fVar3) {
            return jMin;
        }
        long j12 = j11 - oVar.j();
        return Math.min(Math.min(jMin, a(fVar4, j12)), j12 - ((long) fVar4.f3854f));
    }

    public static long b(f fVar, long j11) {
        o oVar = fVar.f3852d;
        ArrayList arrayList = fVar.k;
        if (oVar instanceof j) {
            return j11;
        }
        int size = arrayList.size();
        long jMax = j11;
        for (int i11 = 0; i11 < size; i11++) {
            d dVar = (d) arrayList.get(i11);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f3852d != oVar) {
                    jMax = Math.max(jMax, b(fVar2, ((long) fVar2.f3854f) + j11));
                }
            }
        }
        f fVar3 = oVar.f3878h;
        f fVar4 = oVar.f3879i;
        if (fVar != fVar3) {
            return jMax;
        }
        long j12 = oVar.j() + j11;
        return Math.max(Math.max(jMax, b(fVar4, j12)), j12 - ((long) fVar4.f3854f));
    }
}
