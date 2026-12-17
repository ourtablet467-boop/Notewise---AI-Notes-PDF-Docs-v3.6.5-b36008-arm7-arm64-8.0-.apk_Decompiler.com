package b0;

import c0.n;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class i extends d {
    public d[] q0 = new d[4];

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f2047r0 = 0;

    public final void R(int i11, n nVar, ArrayList arrayList) {
        for (int i12 = 0; i12 < this.f2047r0; i12++) {
            d dVar = this.q0[i12];
            ArrayList arrayList2 = nVar.f3866a;
            if (!arrayList2.contains(dVar)) {
                arrayList2.add(dVar);
            }
        }
        for (int i13 = 0; i13 < this.f2047r0; i13++) {
            c0.h.b(this.q0[i13], i11, arrayList, nVar);
        }
    }

    public void S() {
    }
}
