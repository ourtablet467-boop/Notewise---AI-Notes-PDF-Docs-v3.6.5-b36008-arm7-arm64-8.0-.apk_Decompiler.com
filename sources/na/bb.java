package na;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class bb {
    public static m4.f a(m4.f fVar, String[] strArr, Map map) {
        int i11 = 0;
        if (fVar == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return (m4.f) map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                m4.f fVar2 = new m4.f();
                int length = strArr.length;
                while (i11 < length) {
                    fVar2.a((m4.f) map.get(strArr[i11]));
                    i11++;
                }
                return fVar2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                fVar.a((m4.f) map.get(strArr[0]));
                return fVar;
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i11 < length2) {
                    fVar.a((m4.f) map.get(strArr[i11]));
                    i11++;
                }
            }
        }
        return fVar;
    }
}
