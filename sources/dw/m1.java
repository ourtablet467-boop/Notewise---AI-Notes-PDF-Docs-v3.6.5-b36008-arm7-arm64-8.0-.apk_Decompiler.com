package dw;

import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class m1 extends g5.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f17177d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f17178e;

    public m1(ArrayList arrayList, ArrayList arrayList2) {
        this.f17177d = arrayList;
        this.f17178e = arrayList2;
    }

    @Override // g5.c
    public final boolean a(int i11, int i12) {
        return Objects.equals(this.f17177d.get(i11), this.f17178e.get(i12));
    }

    @Override // g5.c
    public final boolean c(int i11, int i12) {
        return Objects.equals(((vy.f) this.f17177d.get(i11)).f43661b, ((vy.f) this.f17178e.get(i12)).f43661b);
    }

    @Override // g5.c
    public final int k() {
        return this.f17178e.size();
    }

    @Override // g5.c
    public final int l() {
        return this.f17177d.size();
    }
}
