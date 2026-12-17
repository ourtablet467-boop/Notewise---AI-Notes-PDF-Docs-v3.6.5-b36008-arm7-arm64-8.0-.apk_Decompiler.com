package rh;

import com.huawei.hms.network.embedded.c4;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final j[] f38213j = new j[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f38215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j[] f38216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f38217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f38218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f38219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f38220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f38221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Map f38222i;

    public j(int i11) {
        this.f38214a = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a(StringBuilder sb2) {
        String str;
        int i11 = 0;
        switch (z.d.e(this.f38214a)) {
            case 0:
                sb2.append("[^\\x00-\\x{10FFFF}]");
                return;
            case 1:
                sb2.append("(?:)");
                return;
            case 2:
                if ((this.f38215b & 1) != 0) {
                    sb2.append("(?i:");
                }
                int[] iArr = this.f38217d;
                int length = iArr.length;
                while (i11 < length) {
                    l.b(iArr[i11], sb2);
                    i11++;
                }
                if ((this.f38215b & 1) != 0) {
                    sb2.append(c4.f11940l);
                }
                break;
            case 3:
                if (this.f38217d.length % 2 != 0) {
                    sb2.append("[invalid char class]");
                    return;
                }
                sb2.append('[');
                int[] iArr2 = this.f38217d;
                if (iArr2.length == 0) {
                    sb2.append("^\\x00-\\x{10FFFF}");
                } else if (iArr2[0] == 0 && iArr2[iArr2.length - 1] == 1114111) {
                    sb2.append('^');
                    int i12 = 1;
                    while (true) {
                        int[] iArr3 = this.f38217d;
                        if (i12 >= iArr3.length - 1) {
                            break;
                        }
                        int i13 = iArr3[i12] + 1;
                        int i14 = iArr3[i12 + 1] - 1;
                        if (i13 == 45) {
                            sb2.append('\\');
                        }
                        l.b(i13, sb2);
                        if (i13 != i14) {
                            sb2.append('-');
                            if (i14 == 45) {
                                sb2.append('\\');
                            }
                            l.b(i14, sb2);
                        }
                        i12 += 2;
                    }
                } else {
                    while (true) {
                        int[] iArr4 = this.f38217d;
                        if (i11 >= iArr4.length) {
                            break;
                        }
                        int i15 = iArr4[i11];
                        int i16 = iArr4[i11 + 1];
                        if (i15 == 45) {
                            sb2.append('\\');
                        }
                        l.b(i15, sb2);
                        if (i15 != i16) {
                            sb2.append('-');
                            if (i16 == 45) {
                                sb2.append('\\');
                            }
                            l.b(i16, sb2);
                        }
                        i11 += 2;
                    }
                }
                sb2.append(']');
                return;
            case 4:
                sb2.append("(?-s:.)");
                return;
            case 5:
                sb2.append("(?s:.)");
                return;
            case 6:
                sb2.append('^');
                return;
            case 7:
                sb2.append('$');
                return;
            case 8:
                sb2.append("\\A");
                return;
            case 9:
                if ((this.f38215b & 256) != 0) {
                    sb2.append("(?-m:$)");
                    return;
                } else {
                    sb2.append("\\z");
                    return;
                }
            case 10:
                sb2.append("\\b");
                return;
            case 11:
                sb2.append("\\B");
                return;
            case 12:
                String str2 = this.f38221h;
                if (str2 == null || str2.isEmpty()) {
                    sb2.append(c4.k);
                } else {
                    sb2.append("(?P<");
                    sb2.append(this.f38221h);
                    sb2.append(">");
                }
                j jVar = this.f38216c[0];
                if (jVar.f38214a != 2) {
                    jVar.a(sb2);
                }
                sb2.append(c4.f11940l);
                return;
            case 13:
            case 14:
            case 15:
            case 16:
                j jVar2 = this.f38216c[0];
                if (z.d.e(jVar2.f38214a) > 12 || (jVar2.f38214a == 3 && jVar2.f38217d.length > 1)) {
                    sb2.append("(?:");
                    jVar2.a(sb2);
                    sb2.append(c4.f11940l);
                } else {
                    jVar2.a(sb2);
                }
                switch (z.d.e(this.f38214a)) {
                    case 13:
                        sb2.append('*');
                        break;
                    case 14:
                        sb2.append('+');
                        break;
                    case 15:
                        sb2.append('?');
                        break;
                    case 16:
                        sb2.append('{');
                        sb2.append(this.f38218e);
                        if (this.f38218e != this.f38219f) {
                            sb2.append(',');
                            int i17 = this.f38219f;
                            if (i17 >= 0) {
                                sb2.append(i17);
                            }
                        }
                        sb2.append('}');
                        break;
                }
                if ((this.f38215b & 32) != 0) {
                    sb2.append('?');
                    return;
                }
                break;
            case 17:
                j[] jVarArr = this.f38216c;
                int length2 = jVarArr.length;
                while (i11 < length2) {
                    j jVar3 = jVarArr[i11];
                    if (jVar3.f38214a == 19) {
                        sb2.append("(?:");
                        jVar3.a(sb2);
                        sb2.append(c4.f11940l);
                    } else {
                        jVar3.a(sb2);
                    }
                    i11++;
                }
                break;
            case 18:
                j[] jVarArr2 = this.f38216c;
                int length3 = jVarArr2.length;
                String str3 = "";
                while (i11 < length3) {
                    j jVar4 = jVarArr2[i11];
                    sb2.append(str3);
                    jVar4.a(sb2);
                    i11++;
                    str3 = "|";
                }
                break;
            default:
                switch (this.f38214a) {
                    case 1:
                        str = "NO_MATCH";
                        break;
                    case 2:
                        str = "EMPTY_MATCH";
                        break;
                    case 3:
                        str = "LITERAL";
                        break;
                    case 4:
                        str = "CHAR_CLASS";
                        break;
                    case 5:
                        str = "ANY_CHAR_NOT_NL";
                        break;
                    case 6:
                        str = "ANY_CHAR";
                        break;
                    case 7:
                        str = "BEGIN_LINE";
                        break;
                    case 8:
                        str = "END_LINE";
                        break;
                    case 9:
                        str = "BEGIN_TEXT";
                        break;
                    case 10:
                        str = "END_TEXT";
                        break;
                    case 11:
                        str = "WORD_BOUNDARY";
                        break;
                    case 12:
                        str = "NO_WORD_BOUNDARY";
                        break;
                    case 13:
                        str = "CAPTURE";
                        break;
                    case 14:
                        str = "STAR";
                        break;
                    case 15:
                        str = "PLUS";
                        break;
                    case 16:
                        str = "QUEST";
                        break;
                    case 17:
                        str = "REPEAT";
                        break;
                    case 18:
                        str = "CONCAT";
                        break;
                    case 19:
                        str = "ALTERNATE";
                        break;
                    case 20:
                        str = "LEFT_PAREN";
                        break;
                    case 21:
                        str = "VERTICAL_BAR";
                        break;
                    default:
                        str = "null";
                        break;
                }
                sb2.append(str);
                return;
        }
    }

    public final int b() {
        int i11 = this.f38214a == 13 ? this.f38220g : 0;
        j[] jVarArr = this.f38216c;
        if (jVarArr != null) {
            for (j jVar : jVarArr) {
                int iB = jVar.b();
                if (i11 < iB) {
                    i11 = iB;
                }
            }
        }
        return i11;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x011e  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            j jVar = (j) obj;
            int i11 = this.f38214a;
            if (i11 == jVar.f38214a) {
                int iE = z.d.e(i11);
                if (iE == 2 || iE == 3) {
                    if (!Arrays.equals(this.f38217d, jVar.f38217d)) {
                    }
                    return true;
                }
                if (iE != 9) {
                    switch (iE) {
                        case 12:
                            if (this.f38220g == jVar.f38220g) {
                                String str = this.f38221h;
                                if (str == null) {
                                    if (jVar.f38221h != null) {
                                    }
                                    break;
                                } else if (!str.equals(jVar.f38221h)) {
                                    break;
                                }
                                if (!this.f38216c[0].equals(jVar.f38216c[0])) {
                                }
                                break;
                            }
                            break;
                        case 13:
                        case 14:
                        case 15:
                            if ((this.f38215b & 32) != (jVar.f38215b & 32) || !this.f38216c[0].equals(jVar.f38216c[0])) {
                            }
                            break;
                        case 16:
                            if ((this.f38215b & 32) != (jVar.f38215b & 32) || this.f38218e != jVar.f38218e || this.f38219f != jVar.f38219f || !this.f38216c[0].equals(jVar.f38216c[0])) {
                            }
                            break;
                        case 17:
                        case 18:
                            if (this.f38216c.length == jVar.f38216c.length) {
                                int i12 = 0;
                                while (true) {
                                    j[] jVarArr = this.f38216c;
                                    if (i12 >= jVarArr.length) {
                                        break;
                                    }
                                    if (jVarArr[i12].equals(jVar.f38216c[i12])) {
                                        i12++;
                                    }
                                    break;
                                }
                            }
                            break;
                        default:
                            break;
                    }
                } else if ((this.f38215b & 256) != (jVar.f38215b & 256)) {
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final int hashCode() {
        int iHashCode;
        int i11;
        int iHashCode2;
        int iHashCode3;
        int iE = z.d.e(this.f38214a);
        int iE2 = z.d.e(this.f38214a);
        if (iE2 == 2 || iE2 == 3) {
            iHashCode = Arrays.hashCode(this.f38217d);
        } else if (iE2 != 9) {
            switch (iE2) {
                case 12:
                    int i12 = this.f38220g * 31;
                    String str = this.f38221h;
                    iHashCode2 = ((str != null ? str.hashCode() : 0) * 31) + i12;
                    iHashCode3 = this.f38216c[0].hashCode();
                    i11 = (iHashCode3 * 31) + iHashCode2;
                    return i11 + iE;
                case 13:
                case 14:
                case 15:
                    return (this.f38216c[0].hashCode() * 31) + ((this.f38215b & 32) * 31) + iE;
                case 16:
                    iHashCode2 = (this.f38219f * 31) + (this.f38218e * 31);
                    iHashCode3 = this.f38216c[0].hashCode();
                    i11 = (iHashCode3 * 31) + iHashCode2;
                    return i11 + iE;
                case 17:
                case 18:
                    iHashCode = Arrays.deepHashCode(this.f38216c);
                    break;
                default:
                    return iE;
            }
        } else {
            iHashCode = this.f38215b & 256;
        }
        i11 = iHashCode * 31;
        return i11 + iE;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        a(sb2);
        return sb2.toString();
    }
}
