package a8;

import android.graphics.Matrix;
import android.graphics.Path;
import f7.i;
import java.util.ArrayList;
import java.util.Comparator;
import v6.t;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f200a;

    public e(int i11) {
        switch (i11) {
            case 1:
                this.f200a = new ArrayList();
                break;
            case 2:
                this.f200a = new ArrayList();
                break;
            case 3:
                this.f200a = new ArrayList(20);
                break;
            case 4:
                this.f200a = new ArrayList();
                break;
            default:
                this.f200a = new ArrayList();
                break;
        }
    }

    public void a(Path path) {
        ArrayList arrayList = this.f200a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            t tVar = (t) arrayList.get(size);
            Matrix matrix = i.f19096a;
            if (tVar != null) {
                if (!tVar.f42288a) {
                    i.a(path, tVar.f42291d.l() / 100.0f, tVar.f42292e.l() / 100.0f, tVar.f42293f.l() / 360.0f);
                }
            }
        }
    }

    public c10.a b() {
        ArrayList arrayList = this.f200a;
        if (arrayList.size() == 2 && arrayList.get(0) != null) {
            return new c10.a(arrayList.toArray());
        }
        Object[] array = arrayList.toArray();
        Comparator comparator = c10.a.f3883e;
        for (int i11 = 0; i11 < array.length; i11 += 2) {
            d10.a aVar = (d10.a) array[i11];
            if (aVar != null && aVar.f16357b.isEmpty()) {
                array[i11] = null;
            }
        }
        return new c10.a(array, c10.a.f3883e);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized ArrayList c(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            if (cls2.isAssignableFrom(cls)) {
                arrayList.add(cls2);
                return arrayList;
            }
            ArrayList arrayList2 = this.f200a;
            int size = arrayList2.size();
            int i11 = 0;
            while (true) {
                while (i11 < size) {
                    Object obj = arrayList2.get(i11);
                    i11++;
                    d dVar = (d) obj;
                    if ((dVar.f197a.isAssignableFrom(cls) && cls2.isAssignableFrom(dVar.f198b)) && !arrayList.contains(dVar.f198b)) {
                        arrayList.add(dVar.f198b);
                    }
                }
                return arrayList;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
