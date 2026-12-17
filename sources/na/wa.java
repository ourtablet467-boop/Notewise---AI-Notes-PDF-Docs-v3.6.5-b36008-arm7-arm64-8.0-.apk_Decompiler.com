package na;

import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class wa {
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static float[] a(int i11, float[] fArr) {
        if (i11 < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i11, length);
        float[] fArr2 = new float[i11];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0032  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b4 A[Catch: NumberFormatException -> 0x00c2, TryCatch #0 {NumberFormatException -> 0x00c2, blocks: (B:22:0x005e, B:25:0x0073, B:27:0x0079, B:31:0x0087, B:44:0x00ad, B:46:0x00b4, B:52:0x00ca, B:53:0x00cd), top: B:68:0x005e }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ca A[Catch: NumberFormatException -> 0x00c2, TryCatch #0 {NumberFormatException -> 0x00c2, blocks: (B:22:0x005e, B:25:0x0073, B:27:0x0079, B:31:0x0087, B:44:0x00ad, B:46:0x00b4, B:52:0x00ca, B:53:0x00cd), top: B:68:0x005e }] */
    public static m0.d[] b(String str) {
        int i11;
        float[] fArrA;
        ArrayList arrayList = new ArrayList();
        int i12 = 0;
        int i13 = 0;
        int i14 = 1;
        while (i14 < str.length()) {
            while (i14 < str.length()) {
                char cCharAt = str.charAt(i14);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') <= 0) {
                        if (cCharAt != 'e' && cCharAt != 'E') {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i14++;
            }
            String strTrim = str.substring(i13, i14).trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(i12) == 'z' || strTrim.charAt(i12) == 'Z') {
                    fArrA = new float[i12];
                } else {
                    try {
                        float[] fArr = new float[strTrim.length()];
                        int length = strTrim.length();
                        int i15 = i12;
                        int i16 = 1;
                        while (i16 < length) {
                            int i17 = i12;
                            int i18 = i17;
                            int i19 = i18;
                            int i21 = i19;
                            for (int i22 = i16; i22 < strTrim.length(); i22++) {
                                char cCharAt2 = strTrim.charAt(i22);
                                if (cCharAt2 == ' ') {
                                    i17 = 0;
                                    i19 = 1;
                                } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                    switch (cCharAt2) {
                                        case com.huawei.hms.network.ai.o0.f11476g /* 44 */:
                                            i17 = 0;
                                            i19 = 1;
                                            break;
                                        case '-':
                                            if (i22 == i16 || i17 != 0) {
                                                i17 = 0;
                                            } else {
                                                i17 = 0;
                                                i19 = 1;
                                                i21 = 1;
                                            }
                                            break;
                                        case '.':
                                            if (i18 == 0) {
                                                i17 = 0;
                                                i18 = 1;
                                            } else {
                                                i17 = 0;
                                                i19 = 1;
                                                i21 = 1;
                                            }
                                            break;
                                        default:
                                            i17 = 0;
                                            break;
                                    }
                                } else {
                                    i17 = 1;
                                }
                                if (i19 != 0) {
                                    if (i16 < i22) {
                                        fArr[i15] = Float.parseFloat(strTrim.substring(i16, i22));
                                        i15++;
                                    }
                                    if (i21 != 0) {
                                        i16 = i22;
                                    } else {
                                        i16 = i22 + 1;
                                    }
                                    i12 = 0;
                                }
                            }
                            if (i16 < i22) {
                                fArr[i15] = Float.parseFloat(strTrim.substring(i16, i22));
                                i15++;
                            }
                            if (i21 != 0) {
                                i16 = i22;
                            } else {
                                i16 = i22 + 1;
                            }
                            i12 = 0;
                        }
                        fArrA = a(i15, fArr);
                        i12 = 0;
                    } catch (NumberFormatException e10) {
                        throw new RuntimeException(df.f.l("error in parsing \"", strTrim, "\""), e10);
                    }
                }
                arrayList.add(new m0.d(strTrim.charAt(i12), fArrA));
            }
            i13 = i14;
            i14++;
            i12 = 0;
        }
        if (i14 - i13 != 1 || i13 >= str.length()) {
            i11 = 0;
        } else {
            i11 = 0;
            arrayList.add(new m0.d(str.charAt(i13), new float[0]));
        }
        return (m0.d[]) arrayList.toArray(new m0.d[i11]);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static Path c(String str) {
        Path path = new Path();
        try {
            m0.d.b(b(str), path);
            return path;
        } catch (RuntimeException e10) {
            throw new RuntimeException("Error in parsing ".concat(str), e10);
        }
    }

    public static m0.d[] d(m0.d[] dVarArr) {
        m0.d[] dVarArr2 = new m0.d[dVarArr.length];
        for (int i11 = 0; i11 < dVarArr.length; i11++) {
            dVarArr2[i11] = new m0.d(dVarArr[i11]);
        }
        return dVarArr2;
    }
}
