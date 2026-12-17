package rh;

import java.util.ArrayList;
import n2.q;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f38295a = new int[0];

    public static int a(int i11, int i12) {
        int i13 = i11 < 0 ? 5 : 0;
        if (i11 == 10) {
            i13 |= 1;
        }
        if (i12 < 0) {
            i13 |= 10;
        }
        if (i12 == 10) {
            i13 |= 2;
        }
        return d(i11) != d(i12) ? i13 | 16 : i13 | 32;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:29:0x006a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0070  */
    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX WARN: Code duplicated, block: B:37:0x0082  */
    /* JADX WARN: Code duplicated, block: B:39:0x0092  */
    /* JADX WARN: Code duplicated, block: B:42:0x009e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00af  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00df  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static void b(int i11, StringBuilder sb2) {
        String hexString;
        if (i11 > 255) {
            if (c(k.I, i11) || c(k.J, i11) || c(k.K, i11) || c(k.E, i11) || c(k.F, i11)) {
            }
            if (i11 != 12) {
                sb2.append("\\f");
                return;
            }
            if (i11 != 13) {
                sb2.append("\\r");
                return;
            }
            if (i11 != 34) {
                sb2.append("\\\"");
                return;
            }
            if (i11 != 92) {
                sb2.append("\\\\");
                return;
            }
            switch (i11) {
                case 8:
                    sb2.append("\\b");
                    break;
                case 9:
                    sb2.append("\\t");
                    break;
                case 10:
                    sb2.append("\\n");
                    break;
                default:
                    hexString = Integer.toHexString(i11);
                    if (i11 < 256) {
                        sb2.append("\\x{");
                        sb2.append(hexString);
                        sb2.append('}');
                    } else {
                        sb2.append("\\x");
                        if (hexString.length() == 1) {
                            sb2.append('0');
                        }
                        sb2.append(hexString);
                    }
                    break;
            }
            return;
        }
        if (i11 < 32 || i11 >= 127) {
            if (i11 >= 161 && i11 != 173) {
            }
            if (i11 != 12) {
                sb2.append("\\f");
                return;
            }
            if (i11 != 13) {
                sb2.append("\\r");
                return;
            }
            if (i11 != 34) {
                sb2.append("\\\"");
                return;
            }
            if (i11 != 92) {
                sb2.append("\\\\");
                return;
            }
            switch (i11) {
                case 8:
                    sb2.append("\\b");
                    break;
                case 9:
                    sb2.append("\\t");
                    break;
                case 10:
                    sb2.append("\\n");
                    break;
                default:
                    hexString = Integer.toHexString(i11);
                    if (i11 < 256) {
                        sb2.append("\\x{");
                        sb2.append(hexString);
                        sb2.append('}');
                    } else {
                        sb2.append("\\x");
                        if (hexString.length() == 1) {
                            sb2.append('0');
                        }
                        sb2.append(hexString);
                    }
                    break;
            }
            return;
        }
        if ("\\.+*?()|[]{}^$".indexOf((char) i11) >= 0) {
            sb2.append('\\');
        }
        sb2.appendCodePoint(i11);
    }

    public static boolean c(int[][] iArr, int i11) {
        if (i11 <= 255) {
            for (int[] iArr2 : iArr) {
                if (i11 <= iArr2[1]) {
                    int i12 = iArr2[0];
                    if (i11 >= i12) {
                        if ((i11 - i12) % iArr2[2] != 0) {
                            break;
                        }
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        if (iArr.length > 0 && i11 >= iArr[0][0]) {
            int length = iArr.length;
            int i13 = 0;
            while (i13 < length) {
                int iC = q.c(length, i13, 2, i13);
                int[] iArr3 = iArr[iC];
                int i14 = iArr3[0];
                if (i14 <= i11 && i11 <= iArr3[1]) {
                    if ((i11 - i14) % iArr3[2] != 0) {
                        break;
                    }
                    return true;
                }
                if (i11 < i14) {
                    length = iC;
                } else {
                    i13 = iC + 1;
                }
            }
        }
        return false;
    }

    public static boolean d(int i11) {
        if (65 > i11 || i11 > 90) {
            if (97 > i11 || i11 > 122) {
                if (48 > i11 || i11 > 57) {
                    if (i11 != 95) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static boolean e(int i11) {
        if (48 > i11 || i11 > 57) {
            if (65 > i11 || i11 > 90) {
                if (97 > i11 || i11 > 122) {
                    return false;
                }
            }
        }
        return true;
    }

    public static int f(int i11) {
        char c8;
        char[] cArr = k.f38223a;
        if (i11 < cArr.length && (c8 = cArr[i11]) != 0) {
            return c8;
        }
        int lowerCase = Character.toLowerCase(i11);
        return lowerCase != i11 ? lowerCase : Character.toUpperCase(i11);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static j g(j jVar) {
        ArrayList arrayList;
        if (jVar == null) {
            return null;
        }
        int i11 = 0;
        switch (z.d.e(jVar.f38214a)) {
            case 12:
            case 17:
            case 18:
                j jVar2 = jVar;
                int i12 = 0;
                while (true) {
                    j[] jVarArr = jVar.f38216c;
                    if (i12 >= jVarArr.length) {
                        return jVar2;
                    }
                    j jVar3 = jVarArr[i12];
                    j jVarG = g(jVar3);
                    if (jVar2 == jVar && jVarG != jVar3) {
                        jVar2 = new j();
                        jVar2.f38214a = jVar.f38214a;
                        jVar2.f38215b = jVar.f38215b;
                        jVar2.f38216c = jVar.f38216c;
                        jVar2.f38218e = jVar.f38218e;
                        jVar2.f38219f = jVar.f38219f;
                        jVar2.f38220g = jVar.f38220g;
                        jVar2.f38221h = jVar.f38221h;
                        jVar2.f38222i = jVar.f38222i;
                        jVar2.f38217d = null;
                        j[] jVarArr2 = jVar.f38216c;
                        jVar2.f38216c = g.v(jVarArr2, 0, jVarArr2.length);
                    }
                    if (jVar2 != jVar) {
                        jVar2.f38216c[i12] = jVarG;
                    }
                    i12++;
                }
                break;
            case 13:
            case 14:
            case 15:
                return h(jVar.f38214a, jVar.f38215b, g(jVar.f38216c[0]), jVar);
            case 16:
                if (jVar.f38218e == 0 && jVar.f38219f == 0) {
                    return new j(2);
                }
                j jVarG2 = g(jVar.f38216c[0]);
                int i13 = jVar.f38219f;
                if (i13 == -1) {
                    int i14 = jVar.f38218e;
                    if (i14 == 0) {
                        return h(14, jVar.f38215b, jVarG2, null);
                    }
                    if (i14 == 1) {
                        return h(15, jVar.f38215b, jVarG2, null);
                    }
                    j jVar4 = new j(18);
                    ArrayList arrayList2 = new ArrayList();
                    while (i11 < jVar.f38218e - 1) {
                        arrayList2.add(jVarG2);
                        i11++;
                    }
                    arrayList2.add(h(15, jVar.f38215b, jVarG2, null));
                    jVar4.f38216c = (j[]) arrayList2.toArray(new j[arrayList2.size()]);
                    return jVar4;
                }
                int i15 = jVar.f38218e;
                if (i15 == 1 && i13 == 1) {
                    return jVarG2;
                }
                if (i15 > 0) {
                    arrayList = new ArrayList();
                    while (i11 < jVar.f38218e) {
                        arrayList.add(jVarG2);
                        i11++;
                    }
                } else {
                    arrayList = null;
                }
                if (jVar.f38219f > jVar.f38218e) {
                    j jVarH = h(16, jVar.f38215b, jVarG2, null);
                    for (int i16 = jVar.f38218e + 1; i16 < jVar.f38219f; i16++) {
                        j jVar5 = new j(18);
                        jVar5.f38216c = new j[]{jVarG2, jVarH};
                        jVarH = h(16, jVar.f38215b, jVar5, null);
                    }
                    if (arrayList == null) {
                        return jVarH;
                    }
                    arrayList.add(jVarH);
                }
                if (arrayList == null) {
                    return new j(1);
                }
                j jVar6 = new j(18);
                jVar6.f38216c = (j[]) arrayList.toArray(new j[arrayList.size()]);
                return jVar6;
            default:
                return jVar;
        }
    }

    public static j h(int i11, int i12, j jVar, j jVar2) {
        int i13 = jVar.f38214a;
        if (i13 == 2 || (i11 == i13 && (i12 & 32) == (jVar.f38215b & 32))) {
            return jVar;
        }
        if (jVar2 != null && jVar2.f38214a == i11 && (jVar2.f38215b & 32) == (i12 & 32) && jVar == jVar2.f38216c[0]) {
            return jVar2;
        }
        j jVar3 = new j(i11);
        jVar3.f38215b = i12;
        jVar3.f38216c = new j[]{jVar};
        return jVar3;
    }

    public static int i(int i11) {
        if (48 <= i11 && i11 <= 57) {
            return i11 - 48;
        }
        if (97 <= i11 && i11 <= 102) {
            return i11 - 87;
        }
        if (65 > i11 || i11 > 70) {
            return -1;
        }
        return i11 - 55;
    }
}
