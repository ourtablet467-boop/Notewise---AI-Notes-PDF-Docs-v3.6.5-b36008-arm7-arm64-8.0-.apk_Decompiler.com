package h2;

import androidx.lifecycle.g1;
import w.l;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class d extends g1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c f21544d = new c(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f21545b = new l(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21546c = false;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // androidx.lifecycle.g1
    public final void onCleared() {
        l lVar = this.f21545b;
        int iF = lVar.f();
        for (int i11 = 0; i11 < iF; i11++) {
            a aVar = (a) lVar.g(i11);
            k9.d dVar = aVar.f21538l;
            dVar.a();
            dVar.f26172c = true;
            b bVar = aVar.f21540n;
            if (bVar != null) {
                aVar.j(bVar);
            }
            a aVar2 = dVar.f26170a;
            if (aVar2 == null) {
                throw new IllegalStateException("No listener register");
            }
            if (aVar2 != aVar) {
                throw new IllegalArgumentException("Attempting to unregister the wrong listener");
            }
            dVar.f26170a = null;
            if (bVar != null) {
                boolean z5 = bVar.f21542c;
            }
            dVar.f26173d = true;
            dVar.f26171b = false;
            dVar.f26172c = false;
            dVar.f26174e = false;
        }
        int i12 = lVar.f43710e;
        Object[] objArr = lVar.f43709d;
        for (int i13 = 0; i13 < i12; i13++) {
            objArr[i13] = null;
        }
        lVar.f43710e = 0;
        lVar.f43707b = false;
    }
}
