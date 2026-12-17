package na;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class qf {
    public static int a(int i11, CharSequence charSequence) {
        char cCharAt;
        if (i11 >= charSequence.length()) {
            return -1;
        }
        if (charSequence.charAt(i11) == '<') {
            loop0: while (true) {
                while (true) {
                    i11++;
                    if (i11 >= charSequence.length() || (cCharAt = charSequence.charAt(i11)) == '\n' || cCharAt == '<') {
                        break loop0;
                    }
                    if (cCharAt == '>') {
                        return i11 + 1;
                    }
                    if (cCharAt == '\\') {
                        int i12 = i11 + 1;
                        if (rf.a(i12, charSequence)) {
                            i11 = i12;
                        }
                    }
                }
            }
            return -1;
        }
        int i13 = 0;
        int i14 = i11;
        while (i14 < charSequence.length()) {
            char cCharAt2 = charSequence.charAt(i14);
            if (cCharAt2 == 0 || cCharAt2 == ' ') {
                if (i14 != i11) {
                    return i14;
                }
                return -1;
            }
            if (cCharAt2 == '\\') {
                int i15 = i14 + 1;
                if (rf.a(i15, charSequence)) {
                    i14 = i15;
                }
            } else {
                if (cCharAt2 != '(') {
                    if (cCharAt2 != ')') {
                        if (Character.isISOControl(cCharAt2)) {
                            if (i14 != i11) {
                            }
                            return -1;
                        }
                    } else if (i13 != 0) {
                        i13--;
                        i14++;
                    }
                    return i14;
                }
                i13++;
                if (i13 > 32) {
                    return -1;
                }
            }
            i14++;
        }
        return charSequence.length();
    }

    public static int b(int i11, CharSequence charSequence) {
        while (i11 < charSequence.length()) {
            switch (charSequence.charAt(i11)) {
                case '[':
                    return -1;
                case '\\':
                    int i12 = i11 + 1;
                    if (rf.a(i12, charSequence)) {
                        i11 = i12;
                    }
                    break;
                case ']':
                    return i11;
            }
            i11++;
        }
        return charSequence.length();
    }

    public static int c(int i11, CharSequence charSequence) {
        if (i11 >= charSequence.length()) {
            return -1;
        }
        char cCharAt = charSequence.charAt(i11);
        char c8 = '\"';
        if (cCharAt != '\"') {
            c8 = '\'';
            if (cCharAt != '\'') {
                if (cCharAt != '(') {
                    return -1;
                }
                c8 = ')';
            }
        }
        int iD = d(charSequence, i11 + 1, c8);
        if (iD != -1 && iD < charSequence.length() && charSequence.charAt(iD) == c8) {
            return iD + 1;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0021  */
    /* JADX WARN: Code duplicated, block: B:14:0x0026  */
    /* JADX WARN: Code duplicated, block: B:25:0x0024 A[SYNTHETIC] */
    public static int d(CharSequence charSequence, int i11, char c8) {
        while (i11 < charSequence.length()) {
            char cCharAt = charSequence.charAt(i11);
            if (cCharAt == '\\') {
                int i12 = i11 + 1;
                if (rf.a(i12, charSequence)) {
                    i11 = i12;
                } else {
                    if (cCharAt == c8) {
                        return i11;
                    }
                    if (c8 != ')' && cCharAt == '(') {
                        return -1;
                    }
                }
            } else {
                if (cCharAt == c8) {
                    return i11;
                }
                if (c8 != ')') {
                }
            }
            i11++;
        }
        return charSequence.length();
    }
}
