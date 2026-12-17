package ma;

import com.google.android.gms.internal.mlkit_vision_digital_ink_common.zzik;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k2 implements Closeable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InputStreamReader f28780b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f28788j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f28789l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f28790m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String[] f28792o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int[] f28793p;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28781c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final char[] f28782d = new char[1024];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28783e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28784f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f28785g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f28786h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f28787i = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f28791n = 1;

    static {
        l1.f28799d = new l1(10);
    }

    public k2(InputStreamReader inputStreamReader) {
        int[] iArr = new int[32];
        this.f28790m = iArr;
        iArr[0] = 6;
        this.f28792o = new String[32];
        this.f28793p = new int[32];
        this.f28780b = inputStreamReader;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void A() throws zzik {
        do {
            int i11 = 0;
            while (true) {
                int i12 = this.f28783e + i11;
                if (i12 < this.f28784f) {
                    char c8 = this.f28782d[i12];
                    if (c8 != '\t' && c8 != '\n' && c8 != '\f' && c8 != '\r' && c8 != ' ') {
                        if (c8 != '#') {
                            if (c8 != ',') {
                                if (c8 != '/' && c8 != '=') {
                                    if (c8 != '{' && c8 != '}' && c8 != ':') {
                                        if (c8 != ';') {
                                            switch (c8) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    t();
                                                    break;
                                                default:
                                                    i11++;
                                                    break;
                                            }
                                            return;
                                        }
                                    }
                                    this.f28783e += i11;
                                    return;
                                }
                            }
                        }
                        t();
                    }
                    this.f28783e += i11;
                    return;
                }
                this.f28783e = i12;
            }
        } while (B(1));
    }

    public final boolean B(int i11) throws IOException {
        int i12;
        int i13 = this.f28786h;
        int i14 = this.f28783e;
        this.f28786h = i13 - i14;
        int i15 = this.f28784f;
        char[] cArr = this.f28782d;
        if (i15 != i14) {
            int i16 = i15 - i14;
            this.f28784f = i16;
            System.arraycopy(cArr, i14, cArr, 0, i16);
        } else {
            this.f28784f = 0;
        }
        this.f28783e = 0;
        do {
            int i17 = this.f28784f;
            int i18 = this.f28780b.read(cArr, i17, 1024 - i17);
            if (i18 == -1) {
                return false;
            }
            i12 = this.f28784f + i18;
            this.f28784f = i12;
            if (this.f28785g == 0 && this.f28786h == 0 && i12 > 0 && cArr[0] == 65279) {
                this.f28783e++;
                this.f28786h = 1;
                i11++;
            }
        } while (i12 < i11);
        return true;
    }

    public final String C0() {
        int i11 = this.f28785g + 1;
        int i12 = this.f28783e - this.f28786h;
        String strG1 = g1(false);
        StringBuilder sbM = a2.b.m(i11, " at line ", " column ");
        sbM.append(i12 + 1);
        sbM.append(" path ");
        sbM.append(strG1);
        return sbM.toString();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Switch 'out' block B:34:0x005c for B:29:0x004f already processed. Defaulting to fallback option. */
    public final boolean D(char c8) throws zzik {
        if (c8 != '\t' && c8 != '\n' && c8 != '\f' && c8 != '\r' && c8 != ' ') {
            if (c8 == '#') {
                t();
            } else if (c8 != ',') {
                if (c8 == '/' || c8 == '=') {
                    t();
                } else if (c8 != '{' && c8 != '}' && c8 != ':') {
                    if (c8 != ';') {
                        switch (c8) {
                            case '[':
                            case ']':
                                break;
                            case '\\':
                                break;
                            default:
                                return true;
                        }
                    }
                    t();
                }
            }
        }
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final double I() throws IOException {
        int iV0 = this.f28787i;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 15) {
            this.f28787i = 0;
            int[] iArr = this.f28793p;
            int i11 = this.f28791n - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f28788j;
        }
        if (iV0 == 16) {
            int i12 = this.f28783e;
            int i13 = this.k;
            this.f28789l = new String(this.f28782d, i12, i13);
            this.f28783e = i12 + i13;
        } else if (iV0 == 8 || iV0 == 9) {
            this.f28789l = b(iV0 == 8 ? '\'' : '\"');
        } else if (iV0 == 10) {
            this.f28789l = s();
        } else if (iV0 != 11) {
            throw f1("a double");
        }
        this.f28787i = 11;
        double d11 = Double.parseDouble(this.f28789l);
        if (this.f28781c != 1 && (Double.isNaN(d11) || Double.isInfinite(d11))) {
            e1("JSON forbids NaN and infinities: " + d11);
            throw null;
        }
        this.f28789l = null;
        this.f28787i = 0;
        int[] iArr2 = this.f28793p;
        int i14 = this.f28791n - 1;
        iArr2[i14] = iArr2[i14] + 1;
        return d11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String K0() {
        String strB;
        int iV0 = this.f28787i;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 14) {
            strB = s();
        } else if (iV0 == 12) {
            strB = b('\'');
        } else {
            if (iV0 != 13) {
                throw f1("a name");
            }
            strB = b('\"');
        }
        this.f28787i = 0;
        this.f28792o[this.f28791n - 1] = strB;
        return strB;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String S0() {
        String str;
        int iV0 = this.f28787i;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 10) {
            str = s();
        } else if (iV0 == 8) {
            str = b('\'');
        } else if (iV0 == 9) {
            str = b('\"');
        } else if (iV0 == 11) {
            str = this.f28789l;
            this.f28789l = null;
        } else if (iV0 == 15) {
            str = Long.toString(this.f28788j);
        } else {
            if (iV0 != 16) {
                throw f1("a string");
            }
            str = new String(this.f28782d, this.f28783e, this.k);
            this.f28783e += this.k;
        }
        this.f28787i = 0;
        int[] iArr = this.f28793p;
        int i11 = this.f28791n - 1;
        iArr[i11] = iArr[i11] + 1;
        return str;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void T0() {
        int iV0 = this.f28787i;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 != 3) {
            throw f1("BEGIN_ARRAY");
        }
        u(1);
        this.f28793p[this.f28791n - 1] = 0;
        this.f28787i = 0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void U0() {
        int iV0 = this.f28787i;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 != 1) {
            throw f1("BEGIN_OBJECT");
        }
        u(3);
        this.f28787i = 0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void V0() {
        int iV0 = this.f28787i;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 != 4) {
            throw f1("END_ARRAY");
        }
        int i11 = this.f28791n;
        this.f28791n = i11 - 1;
        int[] iArr = this.f28793p;
        int i12 = i11 - 2;
        iArr[i12] = iArr[i12] + 1;
        this.f28787i = 0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void W0() {
        int iV0 = this.f28787i;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 != 2) {
            throw f1("END_OBJECT");
        }
        int i11 = this.f28791n;
        int i12 = i11 - 1;
        this.f28791n = i12;
        this.f28792o[i12] = null;
        int[] iArr = this.f28793p;
        int i13 = i11 - 2;
        iArr[i13] = iArr[i13] + 1;
        this.f28787i = 0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void X0() {
        int iV0 = this.f28787i;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 != 7) {
            throw f1("null");
        }
        this.f28787i = 0;
        int[] iArr = this.f28793p;
        int i11 = this.f28791n - 1;
        iArr[i11] = iArr[i11] + 1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:35:0x00c2  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void Y0() {
        int i11 = 0;
        do {
            int iV0 = this.f28787i;
            if (iV0 == 0) {
                iV0 = v0();
            }
            switch (iV0) {
                case 1:
                    u(3);
                    i11++;
                    this.f28787i = 0;
                    break;
                case 2:
                    if (i11 == 0) {
                        this.f28792o[this.f28791n - 1] = null;
                        i11 = 0;
                    }
                    this.f28791n--;
                    i11--;
                    this.f28787i = 0;
                    break;
                case 3:
                    u(1);
                    i11++;
                    this.f28787i = 0;
                    break;
                case 4:
                    this.f28791n--;
                    i11--;
                    this.f28787i = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                    this.f28787i = 0;
                    break;
                case 8:
                    w('\'');
                    this.f28787i = 0;
                    break;
                case 9:
                    w('\"');
                    this.f28787i = 0;
                    break;
                case 10:
                    A();
                    this.f28787i = 0;
                    break;
                case 12:
                    w('\'');
                    if (i11 == 0) {
                        this.f28792o[this.f28791n - 1] = "<skipped>";
                        i11 = 0;
                    }
                    this.f28787i = 0;
                    break;
                case 13:
                    w('\"');
                    if (i11 == 0) {
                        this.f28792o[this.f28791n - 1] = "<skipped>";
                        i11 = 0;
                    }
                    this.f28787i = 0;
                    break;
                case 14:
                    A();
                    if (i11 == 0) {
                        this.f28792o[this.f28791n - 1] = "<skipped>";
                        i11 = 0;
                    }
                    this.f28787i = 0;
                    break;
                case 16:
                    this.f28783e += this.k;
                    this.f28787i = 0;
                    break;
                case 17:
                    break;
                default:
                    this.f28787i = 0;
                    break;
            }
            return;
        } while (i11 > 0);
        int[] iArr = this.f28793p;
        int i12 = this.f28791n - 1;
        iArr[i12] = iArr[i12] + 1;
    }

    public final boolean Z0() throws IOException {
        int iV0 = this.f28787i;
        if (iV0 == 0) {
            iV0 = v0();
        }
        return (iV0 == 2 || iV0 == 4 || iV0 == 17) ? false : true;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final boolean a1() throws IOException {
        int iV0 = this.f28787i;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 5) {
            this.f28787i = 0;
            int[] iArr = this.f28793p;
            int i11 = this.f28791n - 1;
            iArr[i11] = iArr[i11] + 1;
            return true;
        }
        if (iV0 != 6) {
            throw f1("a boolean");
        }
        this.f28787i = 0;
        int[] iArr2 = this.f28793p;
        int i12 = this.f28791n - 1;
        iArr2[i12] = iArr2[i12] + 1;
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final String b(char c8) throws zzik {
        char[] cArr;
        StringBuilder sb2 = null;
        do {
            int i11 = this.f28783e;
            int i12 = this.f28784f;
            int i13 = i11;
            while (true) {
                cArr = this.f28782d;
                if (i11 < i12) {
                    int i14 = i11 + 1;
                    char c11 = cArr[i11];
                    if (this.f28781c == 3 && c11 < ' ') {
                        e1("Unescaped control characters (\\u0000-\\u001F) are not allowed in strict mode");
                        throw null;
                    }
                    if (c11 == c8) {
                        int i15 = (i14 - i13) - 1;
                        this.f28783e = i14;
                        if (sb2 == null) {
                            return new String(cArr, i13, i15);
                        }
                        sb2.append(cArr, i13, i15);
                        return sb2.toString();
                    }
                    if (c11 == '\\') {
                        int i16 = i14 - i13;
                        int i17 = i16 - 1;
                        this.f28783e = i14;
                        if (sb2 == null) {
                            sb2 = new StringBuilder(Math.max(i16 + i16, 16));
                        }
                        sb2.append(cArr, i13, i17);
                        sb2.append(c1());
                        i13 = this.f28783e;
                        i12 = this.f28784f;
                        i11 = i13;
                    } else {
                        if (c11 == '\n') {
                            this.f28785g++;
                            this.f28786h = i14;
                        }
                        i11 = i14;
                    }
                }
            }
            int i18 = i11 - i13;
            if (sb2 == null) {
                sb2 = new StringBuilder(Math.max(i18 + i18, 16));
            }
            sb2.append(cArr, i13, i18);
            this.f28783e = i11;
        } while (B(1));
        e1("Unterminated string");
        throw null;
    }

    public final int b1() {
        int iV0 = this.f28787i;
        if (iV0 == 0) {
            iV0 = v0();
        }
        switch (iV0) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
                return 5;
            case 15:
            case 16:
                return 7;
            default:
                return 10;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 6, instructions: 6 */
    public final char c1() throws zzik {
        int i11;
        if (this.f28783e == this.f28784f && !B(1)) {
            e1("Unterminated escape sequence");
            throw null;
        }
        int i12 = this.f28783e;
        int i13 = i12 + 1;
        this.f28783e = i13;
        char[] cArr = this.f28782d;
        char c8 = cArr[i12];
        if (c8 != '\n') {
            if (c8 != '\"') {
                if (c8 != '\'') {
                    if (c8 != '/' && c8 != '\\') {
                        if (c8 == 'b') {
                            return '\b';
                        }
                        if (c8 == 'f') {
                            return '\f';
                        }
                        if (c8 == 'n') {
                            return '\n';
                        }
                        if (c8 == 'r') {
                            return '\r';
                        }
                        if (c8 == 't') {
                            return '\t';
                        }
                        if (c8 != 'u') {
                            e1("Invalid escape sequence");
                            throw null;
                        }
                        if (i12 + 5 > this.f28784f && !B(4)) {
                            e1("Unterminated escape sequence");
                            throw null;
                        }
                        int i14 = this.f28783e;
                        int i15 = i14 + 4;
                        int i16 = 0;
                        while (i14 < i15) {
                            int i17 = i16 << 4;
                            char c11 = cArr[i14];
                            if (c11 >= '0' && c11 <= '9') {
                                i11 = c11 - '0';
                            } else if (c11 >= 'a' && c11 <= 'f') {
                                i11 = c11 - 'W';
                            } else {
                                if (c11 < 'A' || c11 > 'F') {
                                    e1("Malformed Unicode escape \\u".concat(new String(cArr, this.f28783e, 4)));
                                    throw null;
                                }
                                i11 = c11 - '7';
                            }
                            i16 = i11 + i17;
                            i14++;
                        }
                        this.f28783e += 4;
                        return (char) i16;
                    }
                }
            }
            return c8;
        }
        if (this.f28781c == 3) {
            e1("Cannot escape a newline character in strict mode");
            throw null;
        }
        this.f28785g++;
        this.f28786h = i13;
        if (this.f28781c != 3) {
            return c8;
        }
        e1("Invalid escaped character \"'\" in strict mode");
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f28787i = 0;
        this.f28790m[0] = 8;
        this.f28791n = 1;
        this.f28780b.close();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final int d1(boolean z5) throws IOException {
        int i11 = this.f28783e;
        int i12 = this.f28784f;
        while (true) {
            if (i11 == i12) {
                this.f28783e = i11;
                if (!B(1)) {
                    if (z5) {
                        throw new EOFException("End of input".concat(C0()));
                    }
                    return -1;
                }
                i11 = this.f28783e;
                i12 = this.f28784f;
            }
            int i13 = i11 + 1;
            char[] cArr = this.f28782d;
            char c8 = cArr[i11];
            if (c8 == '\n') {
                this.f28785g++;
                this.f28786h = i13;
            } else if (c8 != ' ' && c8 != '\r') {
                if (c8 != '\t') {
                    if (c8 == '/') {
                        this.f28783e = i13;
                        if (i13 == i12) {
                            this.f28783e = i11;
                            boolean zB = B(2);
                            this.f28783e++;
                            if (zB) {
                            }
                            return 47;
                        }
                        t();
                        int i14 = this.f28783e;
                        char c11 = cArr[i14];
                        if (c11 == '*') {
                            this.f28783e = i14 + 1;
                            while (true) {
                                if (this.f28783e + 2 > this.f28784f && !B(2)) {
                                    e1("Unterminated comment");
                                    throw null;
                                }
                                int i15 = this.f28783e;
                                if (cArr[i15] != '\n') {
                                    int i16 = 0;
                                    while (true) {
                                        if (i16 >= 2) {
                                            i11 = this.f28783e + 2;
                                            i12 = this.f28784f;
                                            break;
                                        }
                                        if (cArr[this.f28783e + i16] != "*/".charAt(i16)) {
                                            break;
                                        }
                                        i16++;
                                    }
                                } else {
                                    this.f28785g++;
                                    this.f28786h = i15 + 1;
                                }
                                this.f28783e++;
                            }
                        } else {
                            if (c11 != '/') {
                                return 47;
                            }
                            this.f28783e = i14 + 1;
                            z();
                            i11 = this.f28783e;
                            i12 = this.f28784f;
                        }
                    } else {
                        if (c8 != '#') {
                            this.f28783e = i13;
                            return c8;
                        }
                        this.f28783e = i13;
                        t();
                        z();
                        i11 = this.f28783e;
                        i12 = this.f28784f;
                    }
                }
            }
            i11 = i13;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void e1(String str) throws zzik {
        throw new zzik(xt.c.d(str, C0(), "\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#malformed-json"));
    }

    public final IllegalStateException f1(String str) {
        int iB1 = b1();
        StringBuilder sbY = k2.a.Y("Expected ", str, " but was ", t0.c(b1()), C0());
        sbY.append("\nSee ");
        sbY.append("https://github.com/google/gson/blob/main/Troubleshooting.md#".concat(iB1 == 9 ? "adapter-not-null-safe" : "unexpected-json-structure"));
        return new IllegalStateException(sbY.toString());
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final String g1(boolean z5) {
        StringBuilder sb2 = new StringBuilder("$");
        int i11 = 0;
        while (true) {
            int i12 = this.f28791n;
            if (i11 >= i12) {
                return sb2.toString();
            }
            int i13 = this.f28790m[i11];
            switch (i13) {
                case 1:
                case 2:
                    int i14 = this.f28793p[i11];
                    if (z5 && i14 > 0 && i11 == i12 - 1) {
                        i14--;
                    }
                    sb2.append('[');
                    sb2.append(i14);
                    sb2.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb2.append('.');
                    String str = this.f28792o[i11];
                    if (str != null) {
                        sb2.append(str);
                    }
                    i11++;
                    break;
                case 6:
                case 7:
                case 8:
                    continue;
                    i11++;
                    break;
                default:
                    throw new AssertionError(n2.q.g(i13, "Unknown scope value: "));
            }
            i11++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c6  */
    /* JADX WARN: Failed to find 'out' block for switch in B:33:0x0066. Please report as an issue. */
    public final String s() throws zzik {
        String string;
        int i11 = 0;
        StringBuilder sb2 = null;
        while (true) {
            int i12 = 0;
            while (true) {
                int i13 = this.f28783e + i12;
                int i14 = this.f28784f;
                char[] cArr = this.f28782d;
                if (i13 >= i14) {
                    if (i12 >= 1024) {
                        if (sb2 == null) {
                            sb2 = new StringBuilder(Math.max(i12, 16));
                        }
                        sb2.append(cArr, this.f28783e, i12);
                        this.f28783e += i12;
                        if (!B(1)) {
                        }
                    } else if (B(i12 + 1)) {
                    }
                    if (sb2 == null) {
                        string = new String(cArr, this.f28783e, i11);
                    } else {
                        sb2.append(cArr, this.f28783e, i11);
                        string = sb2.toString();
                    }
                    this.f28783e += i11;
                    return string;
                }
                char c8 = cArr[i13];
                if (c8 != '\t' && c8 != '\n' && c8 != '\f' && c8 != '\r' && c8 != ' ') {
                    if (c8 != '#') {
                        if (c8 != ',') {
                            if (c8 != '/' && c8 != '=') {
                                if (c8 != '{' && c8 != '}' && c8 != ':') {
                                    if (c8 != ';') {
                                        switch (c8) {
                                            case '[':
                                            case ']':
                                                break;
                                            case '\\':
                                                t();
                                                break;
                                            default:
                                                i12++;
                                                break;
                                        }
                                        if (sb2 == null) {
                                            string = new String(cArr, this.f28783e, i11);
                                        } else {
                                            sb2.append(cArr, this.f28783e, i11);
                                            string = sb2.toString();
                                        }
                                        this.f28783e += i11;
                                        return string;
                                    }
                                }
                            }
                        }
                    }
                    t();
                }
                i11 = i12;
                if (sb2 == null) {
                    string = new String(cArr, this.f28783e, i11);
                } else {
                    sb2.append(cArr, this.f28783e, i11);
                    string = sb2.toString();
                }
                this.f28783e += i11;
                return string;
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void t() throws zzik {
        if (this.f28781c == 1) {
            return;
        }
        e1("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        throw null;
    }

    public final String toString() {
        return k2.class.getSimpleName().concat(C0());
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void u(int i11) throws zzik {
        int i12 = this.f28791n;
        if (i12 - 1 >= 1280) {
            throw new zzik(df.f.k("Nesting limit 1280 reached", C0()));
        }
        int[] iArr = this.f28790m;
        if (i12 == iArr.length) {
            int i13 = i12 + i12;
            this.f28790m = Arrays.copyOf(iArr, i13);
            this.f28793p = Arrays.copyOf(this.f28793p, i13);
            this.f28792o = (String[]) Arrays.copyOf(this.f28792o, i13);
        }
        int[] iArr2 = this.f28790m;
        int i14 = this.f28791n;
        this.f28791n = i14 + 1;
        iArr2[i14] = i11;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:116:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:119:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:123:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f4 A[PHI: r3 r4
      0x01f4: PHI (r3v25 int) = (r3v24 int), (r3v27 int) binds: [B:115:0x01d4, B:123:0x01ee] A[DONT_GENERATE, DONT_INLINE]
      0x01f4: PHI (r4v6 int) = (r4v5 int), (r4v7 int) binds: [B:115:0x01d4, B:123:0x01ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:126:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:128:0x0204  */
    /* JADX WARN: Code duplicated, block: B:167:0x0283  */
    /* JADX WARN: Code duplicated, block: B:168:0x0285  */
    /* JADX WARN: Code duplicated, block: B:170:0x028b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:171:0x028d  */
    /* JADX WARN: Code duplicated, block: B:173:0x0295  */
    /* JADX WARN: Code duplicated, block: B:176:0x029a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:178:0x029d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:183:0x02b0 A[DONT_INVERT, PHI: r2 r8
      0x02b0: PHI (r2v64 int) = (r2v51 int), (r2v66 int) binds: [B:166:0x0281, B:172:0x0290] A[DONT_GENERATE, DONT_INLINE]
      0x02b0: PHI (r8v37 int) = (r8v36 int), (r8v39 int) binds: [B:166:0x0281, B:172:0x0290] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:184:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:197:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:199:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:202:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:207:0x02f3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:208:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:210:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:212:0x0308  */
    /* JADX WARN: Code duplicated, block: B:214:0x030e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:219:0x031a  */
    /* JADX WARN: Code duplicated, block: B:228:0x033a  */
    /* JADX WARN: Code duplicated, block: B:230:0x0344  */
    /* JADX WARN: Code duplicated, block: B:246:0x037c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:247:0x037e  */
    /* JADX WARN: Code duplicated, block: B:249:0x0382  */
    /* JADX WARN: Code duplicated, block: B:251:0x0396  */
    /* JADX WARN: Code duplicated, block: B:252:0x039b  */
    /* JADX WARN: Code duplicated, block: B:254:0x039f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:256:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:258:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:260:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:269:0x01dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:0x01dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0116 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x0118  */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x029a, code lost:
    
        if (r5 == 0) goto L180;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int v0() throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 951
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ma.k2.v0():int");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void w(char c8) throws zzik {
        do {
            int i11 = this.f28783e;
            int i12 = this.f28784f;
            while (i11 < i12) {
                int i13 = i11 + 1;
                char c11 = this.f28782d[i11];
                if (c11 == c8) {
                    this.f28783e = i13;
                    return;
                }
                if (c11 == '\\') {
                    this.f28783e = i13;
                    c1();
                    i11 = this.f28783e;
                    i12 = this.f28784f;
                } else {
                    if (c11 == '\n') {
                        this.f28785g++;
                        this.f28786h = i13;
                    }
                    i11 = i13;
                }
            }
            this.f28783e = i11;
        } while (B(1));
        e1("Unterminated string");
        throw null;
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public final int w0() {
        int iV0 = this.f28787i;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 15) {
            long j11 = this.f28788j;
            int i11 = (int) j11;
            if (j11 != i11) {
                throw new NumberFormatException(a2.b.h(j11, "Expected an int but was ", C0()));
            }
            this.f28787i = 0;
            int[] iArr = this.f28793p;
            int i12 = this.f28791n - 1;
            iArr[i12] = iArr[i12] + 1;
            return i11;
        }
        if (iV0 == 16) {
            int i13 = this.f28783e;
            int i14 = this.k;
            this.f28789l = new String(this.f28782d, i13, i14);
            this.f28783e = i13 + i14;
        } else {
            if (iV0 != 8 && iV0 != 9 && iV0 != 10) {
                throw f1("an int");
            }
            if (iV0 == 10) {
                this.f28789l = s();
            } else {
                this.f28789l = b(iV0 == 8 ? '\'' : '\"');
            }
            try {
                int i15 = Integer.parseInt(this.f28789l);
                this.f28787i = 0;
                int[] iArr2 = this.f28793p;
                int i16 = this.f28791n - 1;
                iArr2[i16] = iArr2[i16] + 1;
                return i15;
            } catch (NumberFormatException unused) {
            }
        }
        this.f28787i = 11;
        double d11 = Double.parseDouble(this.f28789l);
        int i17 = (int) d11;
        if (i17 != d11) {
            throw new NumberFormatException(df.f.l("Expected an int but was ", this.f28789l, C0()));
        }
        this.f28789l = null;
        this.f28787i = 0;
        int[] iArr3 = this.f28793p;
        int i18 = this.f28791n - 1;
        iArr3[i18] = iArr3[i18] + 1;
        return i17;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final long x0() throws IOException {
        int iV0 = this.f28787i;
        if (iV0 == 0) {
            iV0 = v0();
        }
        if (iV0 == 15) {
            this.f28787i = 0;
            int[] iArr = this.f28793p;
            int i11 = this.f28791n - 1;
            iArr[i11] = iArr[i11] + 1;
            return this.f28788j;
        }
        if (iV0 == 16) {
            int i12 = this.f28783e;
            int i13 = this.k;
            this.f28789l = new String(this.f28782d, i12, i13);
            this.f28783e = i12 + i13;
        } else {
            if (iV0 != 8 && iV0 != 9 && iV0 != 10) {
                throw f1("a long");
            }
            if (iV0 == 10) {
                this.f28789l = s();
            } else {
                this.f28789l = b(iV0 == 8 ? '\'' : '\"');
            }
            try {
                long j11 = Long.parseLong(this.f28789l);
                this.f28787i = 0;
                int[] iArr2 = this.f28793p;
                int i14 = this.f28791n - 1;
                iArr2[i14] = iArr2[i14] + 1;
                return j11;
            } catch (NumberFormatException unused) {
            }
        }
        this.f28787i = 11;
        double d11 = Double.parseDouble(this.f28789l);
        long j12 = (long) d11;
        if (j12 != d11) {
            throw new NumberFormatException(df.f.l("Expected a long but was ", this.f28789l, C0()));
        }
        this.f28789l = null;
        this.f28787i = 0;
        int[] iArr3 = this.f28793p;
        int i15 = this.f28791n - 1;
        iArr3[i15] = iArr3[i15] + 1;
        return j12;
    }

    public final void z() {
        char c8;
        do {
            if (this.f28783e >= this.f28784f && !B(1)) {
                break;
            }
            int i11 = this.f28783e;
            int i12 = i11 + 1;
            this.f28783e = i12;
            c8 = this.f28782d[i11];
            if (c8 == '\n') {
                this.f28785g++;
                this.f28786h = i12;
                return;
            }
        } while (c8 != '\r');
    }
}
