package oa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class nc {
    public static y.k a(y.i iVar) {
        y.h hVar = new y.h();
        hVar.f45773c = new y.m();
        y.k kVar = new y.k(hVar);
        hVar.f45772b = kVar;
        hVar.f45771a = iVar.getClass();
        try {
            Object objE = iVar.e(hVar);
            if (objE == null) {
                return kVar;
            }
            hVar.f45771a = objE;
            return kVar;
        } catch (Exception e10) {
            kVar.f45777c.k(e10);
            return kVar;
        }
    }
}
