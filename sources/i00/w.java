package i00;

import h00.d5;
import java.util.ArrayList;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class w {
    static {
        Logger.getLogger(w.class.getName());
    }

    public static byte[][] a(ArrayList arrayList) {
        int size = arrayList.size() * 2;
        byte[][] bArr = new byte[size][];
        int size2 = arrayList.size();
        int i11 = 0;
        int i12 = 0;
        while (i12 < size2) {
            Object obj = arrayList.get(i12);
            i12++;
            k00.b bVar = (k00.b) obj;
            int i13 = i11 + 1;
            bArr[i11] = bVar.f25386a.s();
            i11 += 2;
            bArr[i13] = bVar.f25387b.s();
        }
        byte[] bArr2 = d5.f21001b;
        int i14 = 0;
        while (i14 < size) {
            byte[] bArr3 = bArr[i14];
            int i15 = i14 + 1;
            byte[] bArr4 = bArr[i15];
            if (d5.a(bArr3, bArr2)) {
                for (byte b11 : bArr4) {
                    if (b11 == 44) {
                        ArrayList arrayList2 = new ArrayList(size + 10);
                        for (int i16 = 0; i16 < i14; i16++) {
                            arrayList2.add(bArr[i16]);
                        }
                        while (i14 < size) {
                            byte[] bArr5 = bArr[i14];
                            byte[] bArr6 = bArr[i14 + 1];
                            if (d5.a(bArr5, bArr2)) {
                                int i17 = 0;
                                for (int i18 = 0; i18 <= bArr6.length; i18++) {
                                    if (i18 == bArr6.length || bArr6[i18] == 44) {
                                        byte[] bArrA = wc.d.f44180d.a(new String(bArr6, i17, i18 - i17, tc.j.f40214a));
                                        arrayList2.add(bArr5);
                                        arrayList2.add(bArrA);
                                        i17 = i18 + 1;
                                    }
                                }
                            } else {
                                arrayList2.add(bArr5);
                                arrayList2.add(bArr6);
                            }
                            i14 += 2;
                        }
                        return (byte[][]) arrayList2.toArray(new byte[0][]);
                    }
                }
                bArr[i15] = wc.d.f44180d.a(new String(bArr4, tc.j.f40214a));
            }
            i14 += 2;
        }
        return bArr;
    }
}
