package j10;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public interface g {
    static g a(l10.a aVar) {
        Object obj;
        int i11 = 0;
        while (true) {
            Object[] objArr = aVar.f26904a;
            if (i11 >= objArr.length) {
                obj = null;
                break;
            }
            if (objArr[i11] == i.f24460a) {
                obj = objArr[i11 + 1];
                break;
            }
            i11 += 2;
        }
        g gVar = (g) obj;
        return gVar == null ? f.f24458b : gVar;
    }
}
