package c0;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class g extends f {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3860m;

    public g(o oVar) {
        super(oVar);
        if (oVar instanceof k) {
            this.f3853e = 2;
        } else {
            this.f3853e = 3;
        }
    }

    @Override // c0.f
    public final void d(int i11) {
        if (this.f3858j) {
            return;
        }
        this.f3858j = true;
        this.f3855g = i11;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList.get(i12);
            i12++;
            d dVar = (d) obj;
            dVar.a(dVar);
        }
    }
}
