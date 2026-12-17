package k8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float[] f26031b = {1.0f, 10.0f, 100.0f, 1000.0f, 10000.0f, 100000.0f, 1000000.0f, 1.0E7f, 1.0E8f, 1.0E9f, 1.0E10f, 1.0E11f, 1.0E12f, 1.0E13f, 1.0E14f, 1.0E15f, 1.0E16f, 1.0E17f, 1.0E18f, 1.0E19f, 1.0E20f, 1.0E21f, 1.0E22f, 1.0E23f, 1.0E24f, 1.0E25f, 1.0E26f, 1.0E27f, 1.0E28f, 1.0E29f, 1.0E30f, 1.0E31f, 1.0E32f, 1.0E33f, 1.0E34f, 1.0E35f, 1.0E36f, 1.0E37f, 1.0E38f};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float[] f26032c = {1.0f, 0.1f, 0.01f, 0.001f, 1.0E-4f, 1.0E-5f, 1.0E-6f, 1.0E-7f, 1.0E-8f, 1.0E-9f, 1.0E-10f, 1.0E-11f, 1.0E-12f, 1.0E-13f, 1.0E-14f, 1.0E-15f, 1.0E-16f, 1.0E-17f, 1.0E-18f, 1.0E-19f, 1.0E-20f, 1.0E-21f, 1.0E-22f, 1.0E-23f, 1.0E-24f, 1.0E-25f, 1.0E-26f, 1.0E-27f, 1.0E-28f, 1.0E-29f, 1.0E-30f, 1.0E-31f, 1.0E-32f, 1.0E-33f, 1.0E-34f, 1.0E-35f, 1.0E-36f, 1.0E-37f, 1.0E-38f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26033a;

    /* JADX WARN: Code duplicated, block: B:108:0x009f A[EDGE_INSN: B:108:0x009f->B:42:0x009f BREAK  A[LOOP:0: B:13:0x0041->B:41:0x0098], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0121 A[ADDED_TO_REGION, EDGE_INSN: B:119:0x0121->B:82:0x0121 BREAK  A[LOOP:2: B:73:0x00ff->B:81:0x0115], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:15:0x0054  */
    /* JADX WARN: Code duplicated, block: B:17:0x005a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x005c  */
    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:47:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ac A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:49:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00da  */
    /* JADX WARN: Code duplicated, block: B:65:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:75:0x0103  */
    /* JADX WARN: Code duplicated, block: B:84:0x0125 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:85:0x0126 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0128  */
    /* JADX WARN: Code duplicated, block: B:87:0x012a  */
    public final float a(int i11, int i12, String str) {
        boolean z5;
        int i13;
        int i14;
        int i15;
        boolean z11;
        int i16;
        int i17;
        int i18;
        int i19;
        float f10;
        char cCharAt;
        int i21;
        char cCharAt2;
        boolean z12;
        boolean z13;
        int i22;
        int i23;
        int i24;
        char cCharAt3;
        char cCharAt4;
        this.f26033a = i11;
        if (i11 >= i12) {
            return Float.NaN;
        }
        char cCharAt5 = str.charAt(i11);
        if (cCharAt5 != '+') {
            if (cCharAt5 != '-') {
                z5 = false;
            } else {
                z5 = true;
            }
            int i25 = this.f26033a;
            long j11 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
            z11 = false;
            i16 = 0;
            while (true) {
                i17 = this.f26033a;
                if (i17 >= i12) {
                    break;
                }
                cCharAt4 = str.charAt(i17);
                if (cCharAt4 != '0') {
                    if (i13 == 0) {
                        i15++;
                    } else {
                        i14++;
                    }
                } else if (cCharAt4 < '1' && cCharAt4 <= '9') {
                    int i26 = i13 + i14;
                    while (i14 > 0) {
                        if (j11 > 922337203685477580L) {
                            return Float.NaN;
                        }
                        j11 *= 10;
                        i14--;
                    }
                    if (j11 > 922337203685477580L) {
                        return Float.NaN;
                    }
                    j11 = (j11 * 10) + ((long) (cCharAt4 - '0'));
                    i13 = i26 + 1;
                    if (j11 < 0) {
                        return Float.NaN;
                    }
                } else {
                    if (cCharAt4 != '.' || z11) {
                        break;
                    }
                    i16 = this.f26033a - i25;
                    z11 = true;
                }
                this.f26033a++;
            }
            if (!z11 && this.f26033a == i16 + 1) {
                return Float.NaN;
            }
            if (i13 == 0) {
                if (i15 == 0) {
                    return Float.NaN;
                }
                i13 = 1;
            }
            if (z11) {
                i14 = (i16 - i15) - i13;
            }
            i18 = this.f26033a;
            if (i18 < i12 && ((cCharAt = str.charAt(i18)) == 'E' || cCharAt == 'e')) {
                i21 = this.f26033a + 1;
                this.f26033a = i21;
                if (i21 == i12) {
                    return Float.NaN;
                }
                cCharAt2 = str.charAt(i21);
                if (cCharAt2 != '+') {
                    if (cCharAt2 != '-') {
                        switch (cCharAt2) {
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                z12 = false;
                                z13 = false;
                                break;
                            default:
                                this.f26033a--;
                                z13 = true;
                                z12 = false;
                                break;
                        }
                    } else {
                        z12 = true;
                    }
                    if (!z13) {
                        i22 = this.f26033a;
                        i23 = 0;
                        while (true) {
                            i24 = this.f26033a;
                            if (i24 >= i12 || (cCharAt3 = str.charAt(i24)) < '0' || cCharAt3 > '9') {
                                break;
                            }
                            if (i23 > 922337203685477580L) {
                                return Float.NaN;
                            }
                            i23 = (i23 * 10) + (cCharAt3 - '0');
                            this.f26033a++;
                        }
                        if (this.f26033a == i22) {
                            return Float.NaN;
                        }
                        if (z12) {
                            i14 -= i23;
                        } else {
                            i14 += i23;
                        }
                    }
                } else {
                    z12 = false;
                }
                this.f26033a++;
                z13 = false;
                if (!z13) {
                    i22 = this.f26033a;
                    i23 = 0;
                    while (true) {
                        i24 = this.f26033a;
                        if (i24 >= i12) {
                            break;
                        }
                        break;
                        i23 = (i23 * 10) + (cCharAt3 - '0');
                        this.f26033a++;
                    }
                    if (this.f26033a == i22) {
                        return Float.NaN;
                    }
                    if (z12) {
                        i14 -= i23;
                    } else {
                        i14 += i23;
                    }
                }
            }
            i19 = i13 + i14;
            if (i19 <= 39 || i19 < -44) {
                return Float.NaN;
            }
            float f11 = j11;
            if (j11 != 0) {
                if (i14 > 0) {
                    f10 = f26031b[i14];
                } else if (i14 < 0) {
                    if (i14 < -38) {
                        f11 = (float) (((double) f11) * 1.0E-20d);
                        i14 += 20;
                    }
                    f10 = f26032c[-i14];
                }
                f11 *= f10;
            }
            return z5 ? -f11 : f11;
        }
        z5 = false;
        this.f26033a++;
        int i27 = this.f26033a;
        long j12 = 0;
        i13 = 0;
        i14 = 0;
        i15 = 0;
        z11 = false;
        i16 = 0;
        while (true) {
            i17 = this.f26033a;
            if (i17 >= i12) {
                break;
                break;
            }
            cCharAt4 = str.charAt(i17);
            if (cCharAt4 != '0') {
                if (cCharAt4 < '1') {
                }
                if (cCharAt4 != '.') {
                    break;
                }
                break;
                break;
            }
            if (i13 == 0) {
                i15++;
            } else {
                i14++;
            }
            this.f26033a++;
        }
        if (!z11) {
        }
        if (i13 == 0) {
            if (i15 == 0) {
                return Float.NaN;
            }
            i13 = 1;
        }
        if (z11) {
            i14 = (i16 - i15) - i13;
        }
        i18 = this.f26033a;
        if (i18 < i12) {
            i21 = this.f26033a + 1;
            this.f26033a = i21;
            if (i21 == i12) {
                return Float.NaN;
            }
            cCharAt2 = str.charAt(i21);
            if (cCharAt2 != '+') {
                if (cCharAt2 != '-') {
                    switch (cCharAt2) {
                        case '0':
                        case '1':
                        case '2':
                        case '3':
                        case '4':
                        case '5':
                        case '6':
                        case '7':
                        case '8':
                        case '9':
                            z12 = false;
                            z13 = false;
                            break;
                        default:
                            this.f26033a--;
                            z13 = true;
                            z12 = false;
                            break;
                    }
                } else {
                    z12 = true;
                }
                if (!z13) {
                    i22 = this.f26033a;
                    i23 = 0;
                    while (true) {
                        i24 = this.f26033a;
                        if (i24 >= i12) {
                            break;
                            break;
                        }
                        break;
                        break;
                        i23 = (i23 * 10) + (cCharAt3 - '0');
                        this.f26033a++;
                    }
                    if (this.f26033a == i22) {
                        return Float.NaN;
                    }
                    if (z12) {
                        i14 -= i23;
                    } else {
                        i14 += i23;
                    }
                }
            } else {
                z12 = false;
            }
            this.f26033a++;
            z13 = false;
            if (!z13) {
                i22 = this.f26033a;
                i23 = 0;
                while (true) {
                    i24 = this.f26033a;
                    if (i24 >= i12) {
                        break;
                        break;
                    }
                    break;
                    break;
                    i23 = (i23 * 10) + (cCharAt3 - '0');
                    this.f26033a++;
                }
                if (this.f26033a == i22) {
                    return Float.NaN;
                }
                if (z12) {
                    i14 -= i23;
                } else {
                    i14 += i23;
                }
            }
        }
        i19 = i13 + i14;
        if (i19 <= 39) {
        }
        return Float.NaN;
    }
}
