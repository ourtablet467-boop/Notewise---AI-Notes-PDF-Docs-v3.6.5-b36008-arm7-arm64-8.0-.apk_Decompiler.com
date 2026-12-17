package fi;

import com.huawei.hms.network.ai.o0;
import com.huawei.hms.network.embedded.q0;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19305b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19306c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19307d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19309f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public char[] f19310g;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public b(X500Principal x500Principal, int i11) {
        switch (i11) {
            case 1:
                String name = x500Principal.getName("RFC2253");
                this.f19304a = name;
                this.f19305b = name.length();
                break;
            default:
                String name2 = x500Principal.getName("RFC2253");
                this.f19304a = name2;
                this.f19305b = name2.length();
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public int a(int i11) {
        int i12;
        int i13;
        int i14 = i11 + 1;
        int i15 = this.f19305b;
        String str = this.f19304a;
        if (i14 >= i15) {
            throw new IllegalStateException("Malformed DN: " + str);
        }
        char[] cArr = this.f19310g;
        char c8 = cArr[i11];
        if (c8 >= '0' && c8 <= '9') {
            i12 = c8 - '0';
        } else if (c8 >= 'a' && c8 <= 'f') {
            i12 = c8 - 'W';
        } else {
            if (c8 < 'A' || c8 > 'F') {
                throw new IllegalStateException("Malformed DN: " + str);
            }
            i12 = c8 - '7';
        }
        char c11 = cArr[i14];
        if (c11 >= '0' && c11 <= '9') {
            i13 = c11 - '0';
        } else if (c11 >= 'a' && c11 <= 'f') {
            i13 = c11 - 'W';
        } else {
            if (c11 < 'A' || c11 > 'F') {
                throw new IllegalStateException("Malformed DN: " + str);
            }
            i13 = c11 - '7';
        }
        return (i12 << 4) + i13;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public char b() {
        int i11;
        int i12;
        int i13 = this.f19306c + 1;
        this.f19306c = i13;
        int i14 = this.f19305b;
        if (i13 == i14) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f19304a);
        }
        char c8 = this.f19310g[i13];
        if (c8 != ' ' && c8 != '%' && c8 != '\\' && c8 != '_' && c8 != '\"' && c8 != '#') {
            switch (c8) {
                case WIRE_AI_ERROR_SESSION_NOT_FOUND_VALUE:
                case '+':
                case o0.f11476g /* 44 */:
                    break;
                default:
                    switch (c8) {
                        case ';':
                        case q0.f13308r /* 60 */:
                        case '=':
                        case '>':
                            break;
                        default:
                            int iA = a(i13);
                            this.f19306c++;
                            if (iA < 128) {
                                return (char) iA;
                            }
                            if (iA >= 192 && iA <= 247) {
                                if (iA <= 223) {
                                    i11 = iA & 31;
                                    i12 = 1;
                                } else if (iA <= 239) {
                                    i11 = iA & 15;
                                    i12 = 2;
                                } else {
                                    i11 = iA & 7;
                                    i12 = 3;
                                }
                                int i15 = 0;
                                while (true) {
                                    if (i15 >= i12) {
                                        return (char) i11;
                                    }
                                    int i16 = this.f19306c;
                                    int i17 = i16 + 1;
                                    this.f19306c = i17;
                                    if (i17 == i14) {
                                        break;
                                    }
                                    if (this.f19310g[i17] == '\\') {
                                        int i18 = i16 + 2;
                                        this.f19306c = i18;
                                        int iA2 = a(i18);
                                        this.f19306c++;
                                        if ((iA2 & 192) == 128) {
                                            i11 = (i11 << 6) + (iA2 & 63);
                                            i15++;
                                        }
                                    }
                                }
                            }
                            return '?';
                    }
                    break;
            }
        }
        return c8;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public String c() {
        int i11;
        int i12;
        int i13;
        char c8;
        int i14;
        char c11;
        char c12;
        while (true) {
            i11 = this.f19306c;
            i12 = this.f19305b;
            if (i11 >= i12 || this.f19310g[i11] != ' ') {
                break;
            }
            this.f19306c = i11 + 1;
        }
        if (i11 == i12) {
            return null;
        }
        this.f19307d = i11;
        this.f19306c = i11 + 1;
        while (true) {
            i13 = this.f19306c;
            if (i13 >= i12 || (c12 = this.f19310g[i13]) == '=' || c12 == ' ') {
                break;
            }
            this.f19306c = i13 + 1;
        }
        String str = this.f19304a;
        if (i13 >= i12) {
            throw new IllegalStateException("Unexpected end of DN: " + str);
        }
        this.f19308e = i13;
        if (this.f19310g[i13] == ' ') {
            while (true) {
                i14 = this.f19306c;
                if (i14 >= i12 || (c11 = this.f19310g[i14]) == '=' || c11 != ' ') {
                    break;
                }
                this.f19306c = i14 + 1;
            }
            if (this.f19310g[i14] != '=' || i14 == i12) {
                throw new IllegalStateException("Unexpected end of DN: " + str);
            }
        }
        this.f19306c++;
        while (true) {
            int i15 = this.f19306c;
            if (i15 >= i12 || this.f19310g[i15] != ' ') {
                break;
            }
            this.f19306c = i15 + 1;
        }
        int i16 = this.f19308e;
        int i17 = this.f19307d;
        if (i16 - i17 > 4) {
            char[] cArr = this.f19310g;
            if (cArr[i17 + 3] == '.' && ((c8 = cArr[i17]) == 'O' || c8 == 'o')) {
                char c13 = cArr[i17 + 1];
                if (c13 == 'I' || c13 == 'i') {
                    char c14 = cArr[i17 + 2];
                    if (c14 == 'D' || c14 == 'd') {
                        this.f19307d = i17 + 4;
                    }
                }
            }
        }
        char[] cArr2 = this.f19310g;
        int i18 = this.f19307d;
        return new String(cArr2, i18, i16 - i18);
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public int d(int i11) {
        int i12;
        int i13;
        int i14 = i11 + 1;
        int i15 = this.f19305b;
        String str = this.f19304a;
        if (i14 >= i15) {
            throw new IllegalStateException("Malformed DN: " + str);
        }
        char[] cArr = this.f19310g;
        char c8 = cArr[i11];
        if (c8 >= '0' && c8 <= '9') {
            i12 = c8 - '0';
        } else if (c8 >= 'a' && c8 <= 'f') {
            i12 = c8 - 'W';
        } else {
            if (c8 < 'A' || c8 > 'F') {
                throw new IllegalStateException("Malformed DN: " + str);
            }
            i12 = c8 - '7';
        }
        char c11 = cArr[i14];
        if (c11 >= '0' && c11 <= '9') {
            i13 = c11 - '0';
        } else if (c11 >= 'a' && c11 <= 'f') {
            i13 = c11 - 'W';
        } else {
            if (c11 < 'A' || c11 > 'F') {
                throw new IllegalStateException("Malformed DN: " + str);
            }
            i13 = c11 - '7';
        }
        return (i12 << 4) + i13;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public char e() {
        int i11;
        int i12;
        int i13 = this.f19306c + 1;
        this.f19306c = i13;
        int i14 = this.f19305b;
        if (i13 == i14) {
            throw new IllegalStateException("Unexpected end of DN: " + this.f19304a);
        }
        char c8 = this.f19310g[i13];
        if (c8 != ' ' && c8 != '%' && c8 != '\\' && c8 != '_' && c8 != '\"' && c8 != '#') {
            switch (c8) {
                case WIRE_AI_ERROR_SESSION_NOT_FOUND_VALUE:
                case '+':
                case o0.f11476g /* 44 */:
                    break;
                default:
                    switch (c8) {
                        case ';':
                        case q0.f13308r /* 60 */:
                        case '=':
                        case '>':
                            break;
                        default:
                            int iD = d(i13);
                            this.f19306c++;
                            if (iD < 128) {
                                return (char) iD;
                            }
                            if (iD >= 192 && iD <= 247) {
                                if (iD <= 223) {
                                    i11 = iD & 31;
                                    i12 = 1;
                                } else if (iD <= 239) {
                                    i11 = iD & 15;
                                    i12 = 2;
                                } else {
                                    i11 = iD & 7;
                                    i12 = 3;
                                }
                                int i15 = 0;
                                while (true) {
                                    if (i15 >= i12) {
                                        return (char) i11;
                                    }
                                    int i16 = this.f19306c;
                                    int i17 = i16 + 1;
                                    this.f19306c = i17;
                                    if (i17 == i14) {
                                        break;
                                    }
                                    if (this.f19310g[i17] == '\\') {
                                        int i18 = i16 + 2;
                                        this.f19306c = i18;
                                        int iD2 = d(i18);
                                        this.f19306c++;
                                        if ((iD2 & 192) == 128) {
                                            i11 = (i11 << 6) + (iD2 & 63);
                                            i15++;
                                        }
                                    }
                                }
                            }
                            return '?';
                    }
                    break;
            }
        }
        return c8;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public String f() {
        int i11;
        int i12;
        int i13;
        char c8;
        int i14;
        char c11;
        char c12;
        while (true) {
            i11 = this.f19306c;
            i12 = this.f19305b;
            if (i11 >= i12 || this.f19310g[i11] != ' ') {
                break;
            }
            this.f19306c = i11 + 1;
        }
        if (i11 == i12) {
            return null;
        }
        this.f19307d = i11;
        this.f19306c = i11 + 1;
        while (true) {
            i13 = this.f19306c;
            if (i13 >= i12 || (c12 = this.f19310g[i13]) == '=' || c12 == ' ') {
                break;
            }
            this.f19306c = i13 + 1;
        }
        String str = this.f19304a;
        if (i13 >= i12) {
            throw new IllegalStateException("Unexpected end of DN: " + str);
        }
        this.f19308e = i13;
        if (this.f19310g[i13] == ' ') {
            while (true) {
                i14 = this.f19306c;
                if (i14 >= i12 || (c11 = this.f19310g[i14]) == '=' || c11 != ' ') {
                    break;
                }
                this.f19306c = i14 + 1;
            }
            if (this.f19310g[i14] != '=' || i14 == i12) {
                throw new IllegalStateException("Unexpected end of DN: " + str);
            }
        }
        this.f19306c++;
        while (true) {
            int i15 = this.f19306c;
            if (i15 >= i12 || this.f19310g[i15] != ' ') {
                break;
            }
            this.f19306c = i15 + 1;
        }
        int i16 = this.f19308e;
        int i17 = this.f19307d;
        if (i16 - i17 > 4) {
            char[] cArr = this.f19310g;
            if (cArr[i17 + 3] == '.' && ((c8 = cArr[i17]) == 'O' || c8 == 'o')) {
                if (cArr[i17 + 1] == 'I' || cArr[i17 + 1] == 'i') {
                    if (cArr[i17 + 2] == 'D' || cArr[i17 + 2] == 'd') {
                        this.f19307d = i17 + 4;
                    }
                }
            }
        }
        char[] cArr2 = this.f19310g;
        int i18 = this.f19307d;
        return new String(cArr2, i18, i16 - i18);
    }
}
