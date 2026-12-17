package na;

import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    /* JADX WARN: Code duplicated, block: B:29:0x006a  */
    public static ArrayList a(n2.r rVar) {
        char c8;
        ArrayList arrayList;
        boolean z5;
        int i11;
        Object eVar;
        n2.r rVar2 = rVar;
        ArrayList arrayList2 = null;
        arrayList2 = null;
        arrayList2 = null;
        if (rVar2.z() == 0) {
            char c11 = 7;
            rVar2.N(7);
            int iM = rVar2.m();
            boolean z11 = true;
            if (iM == 1684433976) {
                n2.r rVar3 = new n2.r();
                Inflater inflater = new Inflater(true);
                try {
                    if (!n2.d0.E(rVar2, rVar3, inflater)) {
                        inflater.end();
                        return null;
                    }
                    inflater.end();
                    rVar2 = rVar3;
                } catch (Throwable th2) {
                    inflater.end();
                    throw th2;
                }
            } else if (iM == 1918990112) {
            }
            ArrayList arrayList3 = new ArrayList();
            int i12 = rVar2.f29711b;
            int i13 = rVar2.f29712c;
            while (i12 < i13) {
                int iM2 = rVar2.m() + i12;
                if (iM2 > i12 && iM2 <= i13) {
                    if (rVar2.m() == 1835365224) {
                        int iM3 = rVar2.m();
                        if (iM3 > 10000) {
                            c8 = c11;
                            ArrayList arrayList4 = arrayList2;
                            arrayList = arrayList4;
                            z5 = z11;
                            i11 = i13;
                            eVar = arrayList4;
                        } else {
                            float[] fArr = new float[iM3];
                            for (int i14 = 0; i14 < iM3; i14++) {
                                fArr[i14] = Float.intBitsToFloat(rVar2.m());
                            }
                            int iM4 = rVar2.m();
                            if (iM4 > 32000) {
                                c8 = c11;
                                ArrayList arrayList5 = arrayList2;
                                arrayList = arrayList5;
                                z5 = z11;
                                i11 = i13;
                                eVar = arrayList5;
                            } else {
                                double dLog = Math.log(2.0d);
                                c8 = c11;
                                ArrayList arrayList6 = arrayList2;
                                int iCeil = (int) Math.ceil(Math.log(((double) iM3) * 2.0d) / dLog);
                                z5 = z11;
                                byte[] bArr = rVar2.f29710a;
                                h4.f fVar = new h4.f(bArr.length, bArr);
                                fVar.n(rVar2.f29711b * 8);
                                float[] fArr2 = new float[iM4 * 5];
                                int i15 = 5;
                                int[] iArr = new int[5];
                                ArrayList arrayList7 = arrayList6;
                                int i16 = 0;
                                int i17 = 0;
                                while (true) {
                                    if (i16 < iM4) {
                                        int i18 = 0;
                                        while (true) {
                                            if (i18 < i15) {
                                                int i19 = iArr[i18];
                                                int iG = fVar.g(iCeil);
                                                int i21 = ((iG >> 1) ^ (-(iG & 1))) + i19;
                                                if (i21 < iM3 && i21 >= 0) {
                                                    fArr2[i17] = fArr[i21];
                                                    iArr[i18] = i21;
                                                    i18++;
                                                    i17++;
                                                    i15 = 5;
                                                }
                                            } else {
                                                i16++;
                                                i15 = 5;
                                            }
                                        }
                                    } else {
                                        fVar.n((fVar.e() + 7) & (-8));
                                        int i22 = 32;
                                        int iG2 = fVar.g(32);
                                        bf.i[] iVarArr = new bf.i[iG2];
                                        int i23 = 0;
                                        while (true) {
                                            if (i23 < iG2) {
                                                int iG3 = fVar.g(8);
                                                int iG4 = fVar.g(8);
                                                int iG5 = fVar.g(i22);
                                                if (iG5 <= 128000) {
                                                    int i24 = iG2;
                                                    float[] fArr3 = fArr2;
                                                    int iCeil2 = (int) Math.ceil(Math.log(((double) iM4) * 2.0d) / dLog);
                                                    float[] fArr4 = new float[iG5 * 3];
                                                    float[] fArr5 = new float[iG5 * 2];
                                                    i11 = i13;
                                                    int i25 = 0;
                                                    int i26 = 0;
                                                    while (true) {
                                                        if (i25 < iG5) {
                                                            int iG6 = fVar.g(iCeil2);
                                                            h4.f fVar2 = fVar;
                                                            int i27 = ((iG6 >> 1) ^ (-(iG6 & 1))) + i26;
                                                            if (i27 >= 0 && i27 < iM4) {
                                                                int i28 = i25 * 3;
                                                                int i29 = i27 * 5;
                                                                fArr4[i28] = fArr3[i29];
                                                                fArr4[i28 + 1] = fArr3[i29 + 1];
                                                                fArr4[i28 + 2] = fArr3[i29 + 2];
                                                                int i31 = i25 * 2;
                                                                fArr5[i31] = fArr3[i29 + 3];
                                                                fArr5[i31 + 1] = fArr3[i29 + 4];
                                                                i25++;
                                                                i26 = i27;
                                                                fVar = fVar2;
                                                            }
                                                        } else {
                                                            iVarArr[i23] = new bf.i(iG3, iG4, fArr4, fArr5);
                                                            i23++;
                                                            iG2 = i24;
                                                            fArr2 = fArr3;
                                                            i13 = i11;
                                                            fVar = fVar;
                                                            i22 = 32;
                                                        }
                                                    }
                                                }
                                                eVar = arrayList7;
                                                arrayList = arrayList7;
                                            } else {
                                                i11 = i13;
                                                eVar = new i3.e(iVarArr);
                                                arrayList = arrayList7;
                                            }
                                        }
                                    }
                                    i11 = i13;
                                    eVar = arrayList7;
                                    arrayList = arrayList7;
                                }
                            }
                        }
                        if (eVar == null) {
                            return arrayList;
                        }
                        arrayList3.add(eVar);
                    } else {
                        c8 = c11;
                        arrayList = arrayList2;
                        z5 = z11;
                        i11 = i13;
                    }
                    rVar2.M(iM2);
                    i12 = iM2;
                    c11 = c8;
                    z11 = z5;
                    arrayList2 = arrayList;
                    i13 = i11;
                }
            }
            return arrayList3;
        }
        return arrayList2;
    }
}
