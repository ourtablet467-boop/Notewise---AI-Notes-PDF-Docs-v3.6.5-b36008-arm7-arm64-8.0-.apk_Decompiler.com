package q40;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends o1.c implements Iterator, KMutableIterator {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f36479f;

    public d(f map, int i11) {
        this.f36479f = i11;
        Intrinsics.checkNotNullParameter(map, "map");
        this.f31335e = map;
        this.f31333c = -1;
        this.f31334d = map.f36491i;
        f();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f36479f) {
            case 0:
                b();
                int i11 = this.f31332b;
                f fVar = (f) this.f31335e;
                if (i11 >= fVar.f36489g) {
                    throw new NoSuchElementException();
                }
                this.f31332b = i11 + 1;
                this.f31333c = i11;
                e eVar = new e(fVar, i11);
                f();
                return eVar;
            case 1:
                b();
                int i12 = this.f31332b;
                f fVar2 = (f) this.f31335e;
                if (i12 >= fVar2.f36489g) {
                    throw new NoSuchElementException();
                }
                this.f31332b = i12 + 1;
                this.f31333c = i12;
                Object obj = fVar2.f36484b[i12];
                f();
                return obj;
            default:
                b();
                int i13 = this.f31332b;
                f fVar3 = (f) this.f31335e;
                if (i13 >= fVar3.f36489g) {
                    throw new NoSuchElementException();
                }
                this.f31332b = i13 + 1;
                this.f31333c = i13;
                Object[] objArr = fVar3.f36485c;
                Intrinsics.checkNotNull(objArr);
                Object obj2 = objArr[this.f31333c];
                f();
                return obj2;
        }
    }
}
