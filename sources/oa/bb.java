package oa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class bb {
    public static boolean a(te.i iVar, we.d dVar) {
        if (iVar != null) {
            te.h hVar = iVar.f40303a;
            if (iVar.f40305c.equals(dVar.f44198b)) {
                if (z.d.b(dVar.f44199c, 3) == (hVar.equals(te.h.ARRAY_CONTAINS) || hVar.equals(te.h.ARRAY_CONTAINS_ANY))) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean b(te.p pVar, we.d dVar) {
        we.j jVar = pVar.f40317b;
        int i11 = pVar.f40316a;
        we.j jVar2 = dVar.f44198b;
        int i12 = dVar.f44199c;
        if (jVar.equals(jVar2)) {
            if (!z.d.b(i12, 1) || !z.d.b(i11, 1)) {
                if (!z.d.b(i12, 2) || !z.d.b(i11, 2)) {
                }
            }
            return true;
        }
        return false;
    }
}
