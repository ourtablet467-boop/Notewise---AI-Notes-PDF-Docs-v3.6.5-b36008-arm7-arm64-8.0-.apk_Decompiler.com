package m0;

import android.graphics.Path;
import io.ably.lib.util.Log;
import na.wa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char f28195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float[] f28196b;

    public d(char c8, float[] fArr) {
        this.f28195a = c8;
        this.f28196b = fArr;
    }

    public static void a(Path path, float f10, float f11, float f12, float f13, float f14, float f15, float f16, boolean z5, boolean z11) {
        double d11;
        double d12;
        double radians = Math.toRadians(f16);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d13 = f10;
        double d14 = f11;
        double d15 = f14;
        double d16 = ((d14 * dSin) + (d13 * dCos)) / d15;
        double d17 = f15;
        double d18 = ((d14 * dCos) + (((double) (-f10)) * dSin)) / d17;
        double d19 = f13;
        double d21 = ((d19 * dSin) + (((double) f12) * dCos)) / d15;
        double d22 = ((d19 * dCos) + (((double) (-f12)) * dSin)) / d17;
        double d23 = d16 - d21;
        double d24 = d18 - d22;
        double d25 = (d16 + d21) / 2.0d;
        double d26 = (d18 + d22) / 2.0d;
        double d27 = (d24 * d24) + (d23 * d23);
        if (d27 == 0.0d) {
            return;
        }
        double d28 = (1.0d / d27) - 0.25d;
        if (d28 < 0.0d) {
            float fSqrt = (float) (Math.sqrt(d27) / 1.99999d);
            a(path, f10, f11, f12, f13, f14 * fSqrt, fSqrt * f15, f16, z5, z11);
            return;
        }
        double dSqrt = Math.sqrt(d28);
        double d29 = d23 * dSqrt;
        double d31 = dSqrt * d24;
        if (z5 == z11) {
            d11 = d25 - d31;
            d12 = d26 + d29;
        } else {
            d11 = d25 + d31;
            d12 = d26 - d29;
        }
        double dAtan2 = Math.atan2(d18 - d12, d16 - d11);
        double dAtan3 = Math.atan2(d22 - d12, d21 - d11) - dAtan2;
        if (z11 != (dAtan3 >= 0.0d)) {
            dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
        }
        double d32 = d11 * d15;
        double d33 = d12 * d17;
        double d34 = (d32 * dCos) - (d33 * dSin);
        double d35 = (d33 * dCos) + (d32 * dSin);
        int iCeil = (int) Math.ceil(Math.abs((dAtan3 * 4.0d) / 3.141592653589793d));
        double dCos2 = Math.cos(radians);
        double dSin2 = Math.sin(radians);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d36 = -d15;
        double d37 = d36 * dCos2;
        double d38 = d17 * dSin2;
        double d39 = (d37 * dSin3) - (d38 * dCos3);
        double d41 = d36 * dSin2;
        double d42 = d17 * dCos2;
        double d43 = dAtan3 / ((double) iCeil);
        double d44 = (dCos3 * d42) + (dSin3 * d41);
        int i11 = 0;
        double d45 = d13;
        double d46 = d14;
        double d47 = dAtan2;
        while (i11 < iCeil) {
            double d48 = d47 + d43;
            double dSin4 = Math.sin(d48);
            double dCos4 = Math.cos(d48);
            double d49 = d43;
            double d51 = (((d15 * dCos2) * dCos4) + d34) - (d38 * dSin4);
            double d52 = d34;
            double d53 = (d42 * dSin4) + (d15 * dSin2 * dCos4) + d35;
            double d54 = (d37 * dSin4) - (d38 * dCos4);
            double d55 = (dCos4 * d42) + (dSin4 * d41);
            double d56 = d48 - d47;
            double dTan = Math.tan(d56 / 2.0d);
            double dSqrt2 = ((Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d) * Math.sin(d56)) / 3.0d;
            path.rLineTo(0.0f, 0.0f);
            path.cubicTo((float) ((d39 * dSqrt2) + d45), (float) ((d44 * dSqrt2) + d46), (float) (d51 - (dSqrt2 * d54)), (float) (d53 - (dSqrt2 * d55)), (float) d51, (float) d53);
            i11++;
            d46 = d53;
            iCeil = iCeil;
            d41 = d41;
            dCos2 = dCos2;
            d47 = d48;
            d44 = d55;
            d39 = d54;
            d34 = d52;
            d45 = d51;
            d43 = d49;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(d[] dVarArr, Path path) {
        int i11;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        float f19;
        d[] dVarArr2 = dVarArr;
        float[] fArr = new float[6];
        int length = dVarArr2.length;
        int i12 = 0;
        int i13 = 0;
        char c8 = 'm';
        while (i13 < length) {
            d dVar = dVarArr2[i13];
            char c11 = dVar.f28195a;
            float[] fArr2 = dVar.f28196b;
            float f21 = fArr[i12];
            float f22 = fArr[1];
            float f23 = fArr[2];
            float f24 = fArr[3];
            float f25 = fArr[4];
            int i14 = i12;
            float f26 = fArr[5];
            switch (c11) {
                case 'A':
                case 'a':
                    i11 = 7;
                    break;
                case 'C':
                case Log.NONE /* 99 */:
                    i11 = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i11 = 1;
                    break;
                case WIRE_AI_ERROR_NOTE_TOO_MANY_PAGES_VALUE:
                case WIRE_AI_ERROR_NOTE_CONTENT_EMPTY_VALUE:
                case 'q':
                case 's':
                    i11 = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f25, f26);
                    f21 = f25;
                    f23 = f21;
                    f22 = f26;
                    f24 = f22;
                default:
                    i11 = 2;
                    break;
            }
            float f27 = f25;
            float f28 = f26;
            float f29 = f21;
            float f31 = f22;
            int i15 = i14;
            while (i15 < fArr2.length) {
                if (c11 == 'A') {
                    fArr2 = fArr2;
                    i15 = i15;
                    dVar = dVar;
                    float f32 = f31;
                    i13 = i13;
                    int i16 = i15 + 5;
                    int i17 = i15 + 6;
                    a(path, f29, f32, fArr2[i16], fArr2[i17], fArr2[i15], fArr2[i15 + 1], fArr2[i15 + 2], fArr2[i15 + 3] != 0.0f ? 1 : i14, fArr2[i15 + 4] != 0.0f ? 1 : i14);
                    f23 = fArr2[i16];
                    f10 = fArr2[i17];
                    f24 = f10;
                    f11 = f23;
                } else if (c11 == 'C') {
                    fArr2 = fArr2;
                    i15 = i15;
                    i13 = i13;
                    dVar = dVar;
                    int i18 = i15 + 2;
                    int i19 = i15 + 3;
                    int i21 = i15 + 4;
                    int i22 = i15 + 5;
                    path.cubicTo(fArr2[i15], fArr2[i15 + 1], fArr2[i18], fArr2[i19], fArr2[i21], fArr2[i22]);
                    float f33 = fArr2[i21];
                    float f34 = fArr2[i22];
                    f23 = fArr2[i18];
                    f24 = fArr2[i19];
                    f10 = f34;
                    f11 = f33;
                } else if (c11 == 'H') {
                    fArr2 = fArr2;
                    i15 = i15;
                    dVar = dVar;
                    f10 = f31;
                    i13 = i13;
                    path.lineTo(fArr2[i15], f10);
                    f11 = fArr2[i15];
                } else if (c11 == 'Q') {
                    fArr2 = fArr2;
                    i15 = i15;
                    i13 = i13;
                    dVar = dVar;
                    int i23 = i15 + 1;
                    int i24 = i15 + 2;
                    int i25 = i15 + 3;
                    path.quadTo(fArr2[i15], fArr2[i23], fArr2[i24], fArr2[i25]);
                    float f35 = fArr2[i15];
                    float f36 = fArr2[i23];
                    float f37 = fArr2[i24];
                    float f38 = fArr2[i25];
                    f23 = f35;
                    f24 = f36;
                    f11 = f37;
                    f10 = f38;
                } else if (c11 == 'V') {
                    fArr2 = fArr2;
                    i15 = i15;
                    i13 = i13;
                    dVar = dVar;
                    f11 = f29;
                    path.lineTo(f11, fArr2[i15]);
                    f10 = fArr2[i15];
                } else if (c11 != 'a') {
                    if (c11 == 'c') {
                        fArr2 = fArr2;
                        i15 = i15;
                        int i26 = i15 + 2;
                        int i27 = i15 + 3;
                        int i28 = i15 + 4;
                        int i29 = i15 + 5;
                        path.rCubicTo(fArr2[i15], fArr2[i15 + 1], fArr2[i26], fArr2[i27], fArr2[i28], fArr2[i29]);
                        float f39 = fArr2[i26] + f29;
                        float f40 = fArr2[i27] + f31;
                        f29 += fArr2[i28];
                        f31 += fArr2[i29];
                        f23 = f39;
                        f24 = f40;
                    } else if (c11 != 'h') {
                        if (c11 != 'q') {
                            if (c11 != 'v') {
                                if (c11 == 'L') {
                                    fArr2 = fArr2;
                                    i15 = i15;
                                    int i31 = i15 + 1;
                                    path.lineTo(fArr2[i15], fArr2[i31]);
                                    f11 = fArr2[i15];
                                    f10 = fArr2[i31];
                                } else if (c11 == 'M') {
                                    fArr2 = fArr2;
                                    i15 = i15;
                                    f11 = fArr2[i15];
                                    f10 = fArr2[i15 + 1];
                                    if (i15 > 0) {
                                        path.lineTo(f11, f10);
                                    } else {
                                        path.moveTo(f11, f10);
                                        f27 = f11;
                                        f28 = f10;
                                    }
                                } else if (c11 == 'S') {
                                    fArr2 = fArr2;
                                    i15 = i15;
                                    if (c8 == 'c' || c8 == 's' || c8 == 'C' || c8 == 'S') {
                                        f29 = (f29 * 2.0f) - f23;
                                        f31 = (f31 * 2.0f) - f24;
                                    }
                                    float f41 = f29;
                                    float f42 = f31;
                                    int i32 = i15 + 1;
                                    int i33 = i15 + 2;
                                    int i34 = i15 + 3;
                                    path.cubicTo(f41, f42, fArr2[i15], fArr2[i32], fArr2[i33], fArr2[i34]);
                                    f23 = fArr2[i15];
                                    f24 = fArr2[i32];
                                    f11 = fArr2[i33];
                                    f10 = fArr2[i34];
                                } else if (c11 == 'T') {
                                    fArr2 = fArr2;
                                    i15 = i15;
                                    if (c8 == 'q' || c8 == 't' || c8 == 'Q' || c8 == 'T') {
                                        f29 = (f29 * 2.0f) - f23;
                                        f31 = (f31 * 2.0f) - f24;
                                    }
                                    int i35 = i15 + 1;
                                    path.quadTo(f29, f31, fArr2[i15], fArr2[i35]);
                                    f11 = fArr2[i15];
                                    f10 = fArr2[i35];
                                    dVar = dVar;
                                    f23 = f29;
                                    f24 = f31;
                                } else if (c11 == 'l') {
                                    fArr2 = fArr2;
                                    i15 = i15;
                                    int i36 = i15 + 1;
                                    path.rLineTo(fArr2[i15], fArr2[i36]);
                                    f29 += fArr2[i15];
                                    f15 = fArr2[i36];
                                } else if (c11 == 'm') {
                                    fArr2 = fArr2;
                                    i15 = i15;
                                    float f43 = fArr2[i15];
                                    f29 += f43;
                                    float f44 = fArr2[i15 + 1];
                                    f31 += f44;
                                    if (i15 > 0) {
                                        path.rLineTo(f43, f44);
                                    } else {
                                        path.rMoveTo(f43, f44);
                                        dVar = dVar;
                                        f11 = f29;
                                        f27 = f11;
                                        f10 = f31;
                                        f28 = f10;
                                    }
                                } else if (c11 != 's') {
                                    if (c11 != 't') {
                                        f11 = f29;
                                    } else {
                                        if (c8 == 'q' || c8 == 't' || c8 == 'Q' || c8 == 'T') {
                                            f18 = f29 - f23;
                                            f19 = f31 - f24;
                                        } else {
                                            f19 = 0.0f;
                                            f18 = 0.0f;
                                        }
                                        int i37 = i15 + 1;
                                        path.rQuadTo(f18, f19, fArr2[i15], fArr2[i37]);
                                        float f45 = f18 + f29;
                                        float f46 = f19 + f31;
                                        float f47 = f29 + fArr2[i15];
                                        f31 += fArr2[i37];
                                        f24 = f46;
                                        f11 = f47;
                                        f23 = f45;
                                    }
                                    f10 = f31;
                                } else {
                                    if (c8 == 'c' || c8 == 's' || c8 == 'C' || c8 == 'S') {
                                        f16 = f31 - f24;
                                        f17 = f29 - f23;
                                    } else {
                                        f17 = 0.0f;
                                        f16 = 0.0f;
                                    }
                                    int i38 = i15;
                                    int i39 = i38 + 1;
                                    int i41 = i38 + 2;
                                    int i42 = i38 + 3;
                                    fArr2 = fArr2;
                                    i15 = i38;
                                    path.rCubicTo(f17, f16, fArr2[i38], fArr2[i39], fArr2[i41], fArr2[i42]);
                                    f12 = fArr2[i15] + f29;
                                    f13 = fArr2[i39] + f31;
                                    f29 += fArr2[i41];
                                    f14 = fArr2[i42];
                                }
                                dVar = dVar;
                            } else {
                                fArr2 = fArr2;
                                i15 = i15;
                                path.rLineTo(0.0f, fArr2[i15]);
                                f15 = fArr2[i15];
                            }
                            f31 += f15;
                        } else {
                            fArr2 = fArr2;
                            i15 = i15;
                            int i43 = i15 + 1;
                            int i44 = i15 + 2;
                            int i45 = i15 + 3;
                            path.rQuadTo(fArr2[i15], fArr2[i43], fArr2[i44], fArr2[i45]);
                            f12 = fArr2[i15] + f29;
                            f13 = fArr2[i43] + f31;
                            f29 += fArr2[i44];
                            f14 = fArr2[i45];
                        }
                        f31 += f14;
                        f23 = f12;
                        f24 = f13;
                    } else {
                        fArr2 = fArr2;
                        i15 = i15;
                        path.rLineTo(fArr2[i15], 0.0f);
                        f29 += fArr2[i15];
                    }
                    dVar = dVar;
                    f11 = f29;
                    f10 = f31;
                } else {
                    fArr2 = fArr2;
                    i15 = i15;
                    int i46 = i15 + 5;
                    float f48 = fArr2[i46] + f29;
                    int i47 = i15 + 6;
                    float f49 = fArr2[i47] + f31;
                    dVar = dVar;
                    float f51 = f29;
                    float f52 = f31;
                    i13 = i13;
                    a(path, f51, f52, f48, f49, fArr2[i15], fArr2[i15 + 1], fArr2[i15 + 2], fArr2[i15 + 3] != 0.0f ? 1 : i14, fArr2[i15 + 4] != 0.0f ? 1 : i14);
                    f11 = f51 + fArr2[i46];
                    f10 = f52 + fArr2[i47];
                    f23 = f11;
                    f24 = f10;
                }
                i15 += i11;
                path = path;
                dVar = dVar;
                c11 = c11;
                i13 = i13;
                f29 = f11;
                f31 = f10;
                c8 = c11;
                fArr2 = fArr2;
            }
            fArr[i14] = f29;
            fArr[1] = f31;
            fArr[2] = f23;
            fArr[3] = f24;
            fArr[4] = f27;
            fArr[5] = f28;
            c8 = dVar.f28195a;
            i13++;
            dVarArr2 = dVarArr;
            i12 = i14;
        }
    }

    public d(d dVar) {
        this.f28195a = dVar.f28195a;
        float[] fArr = dVar.f28196b;
        this.f28196b = wa.a(fArr.length, fArr);
    }
}
