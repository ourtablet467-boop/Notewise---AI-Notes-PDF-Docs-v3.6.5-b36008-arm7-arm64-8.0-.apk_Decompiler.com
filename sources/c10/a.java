package c10;

import b10.c;
import b10.e;
import bt.d0;
import g10.d;
import java.util.ArrayList;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends g10.b implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Comparator f3883e = Comparator.comparing(new d0(9));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f3884f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b10.a f3885d;

    static {
        a aVar;
        ArrayList arrayList = new ArrayList();
        if (arrayList.size() != 2 || arrayList.get(0) == null) {
            Object[] array = arrayList.toArray();
            for (int i11 = 0; i11 < array.length; i11 += 2) {
                d10.a aVar2 = (d10.a) array[i11];
                if (aVar2 != null && aVar2.f16357b.isEmpty()) {
                    array[i11] = null;
                }
            }
            aVar = new a(array, f3883e);
        } else {
            aVar = new a(arrayList.toArray());
        }
        f3884f = aVar;
    }

    @Override // c10.b
    public final e d() {
        if (this.f3885d == null) {
            int i11 = 0;
            c cVar = new c(0);
            while (true) {
                Object[] objArr = this.f19834b;
                if (i11 >= objArr.length) {
                    break;
                }
                Object obj = objArr[i11];
                Object obj2 = objArr[i11 + 1];
                d dVarA = ((d10.a) obj).a();
                if (dVarA != null) {
                    cVar.d(dVarA, obj2);
                }
                i11 += 2;
            }
            this.f3885d = cVar.b();
        }
        return this.f3885d;
    }
}
