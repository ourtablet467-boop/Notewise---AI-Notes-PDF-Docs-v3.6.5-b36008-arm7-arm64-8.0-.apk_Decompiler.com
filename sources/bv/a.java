package bv;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.Range;
import cy.g9;
import cy.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import pu.b0;
import uc.c1;
import uc.e5;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f3654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f3655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f3656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Path f3657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f3658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final dv.a f3660g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final g9 f3661h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f1 f3662i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final f1 f3663j;
    public final f1 k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f1 f3664l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public f1 f3665m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public f1 f3666n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float[] f3667o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float[] f3668p = null;

    public a(u uVar, Path path, RectF rectF, Path path2, RectF rectF2, boolean z5, dv.a aVar, g9 g9Var, f1 f1Var, f1 f1Var2, f1 f1Var3, f1 f1Var4) {
        this.f3654a = uVar;
        this.f3655b = path;
        this.f3656c = rectF;
        this.f3657d = path2;
        this.f3658e = rectF2;
        this.f3659f = z5;
        this.f3660g = aVar;
        this.f3661h = g9Var;
        this.f3662i = f1Var;
        this.f3663j = f1Var2;
        this.k = f1Var3;
        this.f3664l = f1Var4;
    }

    public static float[] a(List list, Matrix matrix) {
        gu.g dVar;
        char c8;
        char c11;
        float[] fArr;
        gu.g cVar;
        matrix = matrix;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        char c12 = '\t';
        float[] fArr2 = new float[9];
        matrix.getValues(fArr2);
        int i11 = 0;
        char c13 = 3;
        float fHypot = (float) Math.hypot(fArr2[0], fArr2[3]);
        char c14 = 2;
        float[] fArr3 = new float[2];
        Iterator it = list.iterator();
        int length = 0;
        while (it.hasNext()) {
            gu.g gVar = (gu.g) it.next();
            if (gVar instanceof gu.d) {
                gu.d dVar2 = (gu.d) gVar;
                fArr3[i11] = dVar2.f20775b;
                fArr3[1] = dVar2.f20776c;
                matrix.mapPoints(fArr3);
                dVar = new gu.d(fArr3[i11], fArr3[1], dVar2.f20777d * fHypot);
            } else {
                if (gVar instanceof gu.c) {
                    gu.c cVar2 = (gu.c) gVar;
                    fArr3[i11] = cVar2.f20762b;
                    fArr3[1] = cVar2.f20763c;
                    matrix.mapPoints(fArr3);
                    float f10 = fArr3[i11];
                    float f11 = fArr3[1];
                    float f12 = cVar2.f20764d * fHypot;
                    fArr3[i11] = cVar2.f20765e;
                    fArr3[1] = cVar2.f20766f;
                    matrix.mapPoints(fArr3);
                    cVar = new gu.c(f10, f11, f12, fArr3[i11], fArr3[1], cVar2.f20767g * fHypot, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f);
                } else if (gVar instanceof gu.f) {
                    gu.f fVar = (gu.f) gVar;
                    fArr3[i11] = fVar.f20793b;
                    fArr3[1] = fVar.f20794c;
                    matrix.mapPoints(fArr3);
                    dVar = new gu.f(fArr3[i11], fArr3[1], fVar.f20795d * fHypot, fVar.f20796e * fHypot);
                } else if (gVar instanceof gu.e) {
                    gu.e eVar = (gu.e) gVar;
                    fArr3[i11] = eVar.f20778b;
                    fArr3[1] = eVar.f20779c;
                    matrix.mapPoints(fArr3);
                    float f13 = fArr3[i11];
                    float f14 = fArr3[1];
                    fArr3[i11] = eVar.f20780d;
                    fArr3[1] = eVar.f20781e;
                    matrix.mapPoints(fArr3);
                    float f15 = fArr3[i11];
                    float f16 = fArr3[1];
                    fArr3[i11] = eVar.f20786j;
                    fArr3[1] = eVar.k;
                    matrix.mapPoints(fArr3);
                    float f17 = fArr3[i11];
                    float f18 = fArr3[1];
                    fArr3[i11] = eVar.f20787l;
                    fArr3[1] = eVar.f20788m;
                    matrix.mapPoints(fArr3);
                    float f19 = fArr3[i11];
                    float f21 = fArr3[1];
                    fArr3[i11] = eVar.f20789n;
                    fArr3[1] = eVar.f20790o;
                    matrix.mapPoints(fArr3);
                    float f22 = fArr3[i11];
                    float f23 = fArr3[1];
                    fArr3[i11] = eVar.f20791p;
                    fArr3[1] = eVar.f20792q;
                    matrix.mapPoints(fArr3);
                    cVar = new gu.e(f13, f14, f15, f16, eVar.f20782f * fHypot, eVar.f20783g * fHypot, eVar.f20784h * fHypot, eVar.f20785i * fHypot, f17, f18, f19, f21, f22, f23, fArr3[i11], fArr3[1]);
                }
                dVar = cVar;
            }
            float fMin = Math.min(1.0f, Math.max(0.5f, ((dVar.F() + dVar.A()) / 2.0f) * 0.25f));
            Range range = b0.f35672a;
            char c15 = c12;
            if (dVar instanceof gu.d) {
                gu.d dVar3 = (gu.d) dVar;
                float f24 = dVar3.f20775b;
                c8 = c14;
                float f25 = dVar3.f20777d;
                float f26 = (f24 - f25) - fMin;
                float f27 = dVar3.f20776c;
                float f28 = (f27 - f25) - fMin;
                float f29 = f24 + f25 + fMin;
                float f31 = f27 + f25 + fMin;
                fArr = new float[60];
                fArr[i11] = f26;
                fArr[1] = f31;
                fArr[c8] = f24;
                fArr[c13] = f27;
                fArr[4] = f25;
                fArr[5] = f24;
                fArr[6] = f27;
                fArr[7] = f25;
                fArr[8] = 0.0f;
                fArr[c15] = 0.0f;
                fArr[10] = f29;
                fArr[11] = f31;
                fArr[12] = f24;
                fArr[13] = f27;
                fArr[14] = f25;
                fArr[15] = f24;
                fArr[16] = f27;
                fArr[17] = f25;
                fArr[18] = 0.0f;
                fArr[19] = 0.0f;
                fArr[20] = f26;
                fArr[21] = f28;
                fArr[22] = f24;
                fArr[23] = f27;
                fArr[24] = f25;
                fArr[25] = f24;
                fArr[26] = f27;
                fArr[27] = f25;
                fArr[28] = 0.0f;
                fArr[29] = 0.0f;
                fArr[30] = f29;
                fArr[31] = f31;
                fArr[32] = f24;
                fArr[33] = f27;
                fArr[34] = f25;
                fArr[35] = f24;
                fArr[36] = f27;
                fArr[37] = f25;
                fArr[38] = 0.0f;
                fArr[39] = 0.0f;
                fArr[40] = f29;
                fArr[41] = f28;
                fArr[42] = f24;
                fArr[43] = f27;
                fArr[44] = f25;
                fArr[45] = f24;
                fArr[46] = f27;
                fArr[47] = f25;
                fArr[48] = 0.0f;
                fArr[49] = 0.0f;
                fArr[50] = f26;
                fArr[51] = f28;
                fArr[52] = f24;
                fArr[53] = f27;
                fArr[54] = f25;
                fArr[55] = f24;
                fArr[56] = f27;
                fArr[57] = f25;
                fArr[58] = 0.0f;
                fArr[59] = 0.0f;
                c11 = c13;
            } else {
                c8 = c14;
                if (dVar instanceof gu.c) {
                    gu.c cVar3 = (gu.c) dVar;
                    float f32 = cVar3.f20765e;
                    float f33 = cVar3.f20762b;
                    float f34 = f32 - f33;
                    c11 = c13;
                    float f35 = cVar3.f20766f;
                    float f36 = cVar3.f20763c;
                    float f37 = f35 - f36;
                    int i12 = i11;
                    float fSqrt = (float) Math.sqrt((f37 * f37) + (f34 * f34));
                    float f38 = cVar3.f20764d;
                    float f39 = cVar3.f20767g;
                    if (fSqrt < 1.0E-6f) {
                        float fMax = Math.max(f38, f39);
                        float f40 = (f33 - fMax) - fMin;
                        float f41 = (f36 - fMax) - fMin;
                        float f42 = f33 + fMax + fMin;
                        float f43 = f36 + fMax + fMin;
                        fArr = new float[60];
                        fArr[i12] = f40;
                        fArr[1] = f43;
                        fArr[c8] = f33;
                        fArr[c11] = f36;
                        fArr[4] = fMax;
                        fArr[5] = f33;
                        fArr[6] = f36;
                        fArr[7] = fMax;
                        fArr[8] = fMin;
                        fArr[c15] = 0.0f;
                        fArr[10] = f42;
                        fArr[11] = f43;
                        fArr[12] = f33;
                        fArr[13] = f36;
                        fArr[14] = fMax;
                        fArr[15] = f33;
                        fArr[16] = f36;
                        fArr[17] = fMax;
                        fArr[18] = fMin;
                        fArr[19] = 0.0f;
                        fArr[20] = f40;
                        fArr[21] = f41;
                        fArr[22] = f33;
                        fArr[23] = f36;
                        fArr[24] = fMax;
                        fArr[25] = f33;
                        fArr[26] = f36;
                        fArr[27] = fMax;
                        fArr[28] = fMin;
                        fArr[29] = 0.0f;
                        fArr[30] = f42;
                        fArr[31] = f43;
                        fArr[32] = f33;
                        fArr[33] = f36;
                        fArr[34] = fMax;
                        fArr[35] = f33;
                        fArr[36] = f36;
                        fArr[37] = fMax;
                        fArr[38] = fMin;
                        fArr[39] = 0.0f;
                        fArr[40] = f42;
                        fArr[41] = f41;
                        fArr[42] = f33;
                        fArr[43] = f36;
                        fArr[44] = fMax;
                        fArr[45] = f33;
                        fArr[46] = f36;
                        fArr[47] = fMax;
                        fArr[48] = fMin;
                        fArr[49] = 0.0f;
                        fArr[50] = f40;
                        fArr[51] = f41;
                        fArr[52] = f33;
                        fArr[53] = f36;
                        fArr[54] = fMax;
                        fArr[55] = f33;
                        fArr[56] = f36;
                        fArr[57] = fMax;
                        fArr[58] = fMin;
                        fArr[59] = 0.0f;
                    } else {
                        float f44 = (-f37) / fSqrt;
                        float fMax2 = Math.max(f38, f39) + fMin;
                        float f45 = f37 / fSqrt;
                        float f46 = f44 * fMax2;
                        float f47 = (f34 / fSqrt) * fMax2;
                        float f48 = (f33 + f46) - f47;
                        float f49 = f45 * fMax2;
                        float f51 = (f36 + f47) - f49;
                        float f52 = f32 + f46 + f47;
                        float f53 = f35 + f47 + f49;
                        float f54 = (f32 - f46) + f47;
                        float f55 = (f35 - f47) + f49;
                        float f56 = (f33 - f46) - f47;
                        float f57 = (f36 - f47) - f49;
                        fArr = new float[60];
                        fArr[i12] = f48;
                        fArr[1] = f51;
                        fArr[c8] = f33;
                        fArr[c11] = f36;
                        fArr[4] = f38;
                        fArr[5] = f32;
                        fArr[6] = f35;
                        fArr[7] = f39;
                        fArr[8] = fMin;
                        fArr[c15] = 0.0f;
                        fArr[10] = f52;
                        fArr[11] = f53;
                        fArr[12] = f33;
                        fArr[13] = f36;
                        fArr[14] = f38;
                        fArr[15] = f32;
                        fArr[16] = f35;
                        fArr[17] = f39;
                        fArr[18] = fMin;
                        fArr[19] = 0.0f;
                        fArr[20] = f56;
                        fArr[21] = f57;
                        fArr[22] = f33;
                        fArr[23] = f36;
                        fArr[24] = f38;
                        fArr[25] = f32;
                        fArr[26] = f35;
                        fArr[27] = f39;
                        fArr[28] = fMin;
                        fArr[29] = 0.0f;
                        fArr[30] = f52;
                        fArr[31] = f53;
                        fArr[32] = f33;
                        fArr[33] = f36;
                        fArr[34] = f38;
                        fArr[35] = f32;
                        fArr[36] = f35;
                        fArr[37] = f39;
                        fArr[38] = fMin;
                        fArr[39] = 0.0f;
                        fArr[40] = f54;
                        fArr[41] = f55;
                        fArr[42] = f33;
                        fArr[43] = f36;
                        fArr[44] = f38;
                        fArr[45] = f32;
                        fArr[46] = f35;
                        fArr[47] = f39;
                        fArr[48] = fMin;
                        fArr[49] = 0.0f;
                        fArr[50] = f56;
                        fArr[51] = f57;
                        fArr[52] = f33;
                        fArr[53] = f36;
                        fArr[54] = f38;
                        fArr[55] = f32;
                        fArr[56] = f35;
                        fArr[57] = f39;
                        fArr[58] = fMin;
                        fArr[59] = 0.0f;
                    }
                } else {
                    int i13 = i11;
                    c11 = c13;
                    if (dVar instanceof gu.f) {
                        gu.f fVar2 = (gu.f) dVar;
                        float f58 = fVar2.f20796e;
                        float f59 = fVar2.f20795d;
                        float f61 = f58 == 0.0f ? 3.0f : f59 / f58;
                        float f62 = fVar2.f20793b;
                        float f63 = (f62 - f59) - fMin;
                        float f64 = fVar2.f20794c;
                        float f65 = (f64 - f58) - fMin;
                        float f66 = f62 + f59 + fMin;
                        float f67 = f58 + f64 + fMin;
                        fArr = new float[108];
                        fArr[i13] = f63;
                        fArr[1] = f67;
                        fArr[c8] = f62;
                        fArr[c11] = f64;
                        fArr[4] = f59;
                        fArr[5] = f62;
                        fArr[6] = f64;
                        fArr[7] = f59;
                        fArr[8] = fMin;
                        fArr[c15] = f61;
                        fArr[10] = f62;
                        fArr[11] = f64;
                        fArr[12] = f62;
                        fArr[13] = f64;
                        fArr[14] = f62;
                        fArr[15] = f64;
                        fArr[16] = f62;
                        fArr[17] = f64;
                        fArr[18] = f66;
                        fArr[19] = f67;
                        fArr[20] = f62;
                        fArr[21] = f64;
                        fArr[22] = f59;
                        fArr[23] = f62;
                        fArr[24] = f64;
                        fArr[25] = f59;
                        fArr[26] = fMin;
                        fArr[27] = f61;
                        fArr[28] = f62;
                        fArr[29] = f64;
                        fArr[30] = f62;
                        fArr[31] = f64;
                        fArr[32] = f62;
                        fArr[33] = f64;
                        fArr[34] = f62;
                        fArr[35] = f64;
                        fArr[36] = f63;
                        fArr[37] = f65;
                        fArr[38] = f62;
                        fArr[39] = f64;
                        fArr[40] = f59;
                        fArr[41] = f62;
                        fArr[42] = f64;
                        fArr[43] = f59;
                        fArr[44] = fMin;
                        fArr[45] = f61;
                        fArr[46] = f62;
                        fArr[47] = f64;
                        fArr[48] = f62;
                        fArr[49] = f64;
                        fArr[50] = f62;
                        fArr[51] = f64;
                        fArr[52] = f62;
                        fArr[53] = f64;
                        fArr[54] = f66;
                        fArr[55] = f67;
                        fArr[56] = f62;
                        fArr[57] = f64;
                        fArr[58] = f59;
                        fArr[59] = f62;
                        fArr[60] = f64;
                        fArr[61] = f59;
                        fArr[62] = fMin;
                        fArr[63] = f61;
                        fArr[64] = f62;
                        fArr[65] = f64;
                        fArr[66] = f62;
                        fArr[67] = f64;
                        fArr[68] = f62;
                        fArr[69] = f64;
                        fArr[70] = f62;
                        fArr[71] = f64;
                        fArr[72] = f66;
                        fArr[73] = f65;
                        fArr[74] = f62;
                        fArr[75] = f64;
                        fArr[76] = f59;
                        fArr[77] = f62;
                        fArr[78] = f64;
                        fArr[79] = f59;
                        fArr[80] = fMin;
                        fArr[81] = f61;
                        fArr[82] = f62;
                        fArr[83] = f64;
                        fArr[84] = f62;
                        fArr[85] = f64;
                        fArr[86] = f62;
                        fArr[87] = f64;
                        fArr[88] = f62;
                        fArr[89] = f64;
                        fArr[90] = f63;
                        fArr[91] = f65;
                        fArr[92] = f62;
                        fArr[93] = f64;
                        fArr[94] = f59;
                        fArr[95] = f62;
                        fArr[96] = f64;
                        fArr[97] = f59;
                        fArr[98] = fMin;
                        fArr[99] = f61;
                        fArr[100] = f62;
                        fArr[101] = f64;
                        fArr[102] = f62;
                        fArr[103] = f64;
                        fArr[104] = f62;
                        fArr[105] = f64;
                        fArr[106] = f62;
                        fArr[107] = f64;
                    } else if (dVar instanceof gu.e) {
                        gu.e eVar2 = (gu.e) dVar;
                        float f68 = eVar2.f20784h;
                        float f69 = eVar2.f20782f;
                        float fMax3 = Math.max(f69, f68);
                        float f71 = eVar2.f20785i;
                        float f72 = eVar2.f20783g;
                        float fMax4 = Math.max(f72, f71);
                        float f73 = eVar2.f20778b;
                        float f74 = eVar2.f20780d;
                        float fMin2 = Math.min(f73 - fMax3, f74 - fMax3) - fMin;
                        float f75 = eVar2.f20779c;
                        float f76 = eVar2.f20781e;
                        float fMin3 = Math.min(f75 - fMax4, f76 - fMax4) - fMin;
                        float fMax5 = Math.max(f73 + fMax3, f74 + fMax3) + fMin;
                        float fMax6 = Math.max(f75 + fMax4, f76 + fMax4) + fMin;
                        float f77 = f72 == 0.0f ? 3.0f : f69 / f72;
                        float[] fArr4 = new float[108];
                        fArr4[i13] = fMin2;
                        fArr4[1] = fMax6;
                        float f78 = eVar2.f20778b;
                        fArr4[c8] = f78;
                        float f79 = eVar2.f20779c;
                        fArr4[c11] = f79;
                        float f80 = eVar2.f20782f;
                        fArr4[4] = f80;
                        float f81 = eVar2.f20780d;
                        fArr4[5] = f81;
                        float f82 = eVar2.f20781e;
                        fArr4[6] = f82;
                        float f83 = eVar2.f20784h;
                        fArr4[7] = f83;
                        fArr4[8] = fMin;
                        fArr4[c15] = f77;
                        float f84 = eVar2.f20786j;
                        fArr4[10] = f84;
                        float f85 = eVar2.k;
                        fArr4[11] = f85;
                        float f86 = eVar2.f20787l;
                        fArr4[12] = f86;
                        float f87 = eVar2.f20788m;
                        fArr4[13] = f87;
                        float f88 = eVar2.f20789n;
                        fArr4[14] = f88;
                        float f89 = eVar2.f20790o;
                        fArr4[15] = f89;
                        float f90 = eVar2.f20791p;
                        fArr4[16] = f90;
                        float f91 = eVar2.f20792q;
                        fArr4[17] = f91;
                        fArr4[18] = fMax5;
                        fArr4[19] = fMax6;
                        fArr4[20] = f78;
                        fArr4[21] = f79;
                        fArr4[22] = f80;
                        fArr4[23] = f81;
                        fArr4[24] = f82;
                        fArr4[25] = f83;
                        fArr4[26] = fMin;
                        fArr4[27] = f77;
                        fArr4[28] = f84;
                        fArr4[29] = f85;
                        fArr4[30] = f86;
                        fArr4[31] = f87;
                        fArr4[32] = f88;
                        fArr4[33] = f89;
                        fArr4[34] = f90;
                        fArr4[35] = f91;
                        fArr4[36] = fMin2;
                        fArr4[37] = fMin3;
                        fArr4[38] = f78;
                        fArr4[39] = f79;
                        fArr4[40] = f80;
                        fArr4[41] = f81;
                        fArr4[42] = f82;
                        fArr4[43] = f83;
                        fArr4[44] = fMin;
                        fArr4[45] = f77;
                        fArr4[46] = f84;
                        fArr4[47] = f85;
                        fArr4[48] = f86;
                        fArr4[49] = f87;
                        fArr4[50] = f88;
                        fArr4[51] = f89;
                        fArr4[52] = f90;
                        fArr4[53] = f91;
                        fArr4[54] = fMax5;
                        fArr4[55] = fMax6;
                        fArr4[56] = f78;
                        fArr4[57] = f79;
                        fArr4[58] = f80;
                        fArr4[59] = f81;
                        fArr4[60] = f82;
                        fArr4[61] = f83;
                        fArr4[62] = fMin;
                        fArr4[63] = f77;
                        fArr4[64] = f84;
                        fArr4[65] = f85;
                        fArr4[66] = f86;
                        fArr4[67] = f87;
                        fArr4[68] = f88;
                        fArr4[69] = f89;
                        fArr4[70] = f90;
                        fArr4[71] = f91;
                        fArr4[72] = fMax5;
                        fArr4[73] = fMin3;
                        fArr4[74] = f78;
                        fArr4[75] = f79;
                        fArr4[76] = f80;
                        fArr4[77] = f81;
                        fArr4[78] = f82;
                        fArr4[79] = f83;
                        fArr4[80] = fMin;
                        fArr4[81] = f77;
                        fArr4[82] = f84;
                        fArr4[83] = f85;
                        fArr4[84] = f86;
                        fArr4[85] = f87;
                        fArr4[86] = f88;
                        fArr4[87] = f89;
                        fArr4[88] = f90;
                        fArr4[89] = f91;
                        fArr4[90] = fMin2;
                        fArr4[91] = fMin3;
                        fArr4[92] = f78;
                        fArr4[93] = f79;
                        fArr4[94] = f80;
                        fArr4[95] = f81;
                        fArr4[96] = f82;
                        fArr4[97] = f83;
                        fArr4[98] = fMin;
                        fArr4[99] = f77;
                        fArr4[100] = f84;
                        fArr4[101] = f85;
                        fArr4[102] = f86;
                        fArr4[103] = f87;
                        fArr4[104] = f88;
                        fArr4[105] = f89;
                        fArr4[106] = f90;
                        fArr4[107] = f91;
                        fArr = fArr4;
                    } else {
                        fArr = new float[i13];
                    }
                }
            }
            arrayList.add(fArr);
            length += fArr.length;
            c12 = c15;
            c14 = c8;
            c13 = c11;
            i11 = 0;
        }
        float[] fArr5 = new float[length];
        int size = arrayList.size();
        int length2 = 0;
        int i14 = 0;
        while (i14 < size) {
            Object obj = arrayList.get(i14);
            i14++;
            float[] fArr6 = (float[]) obj;
            System.arraycopy(fArr6, 0, fArr5, length2, fArr6.length);
            length2 += fArr6.length;
        }
        return fArr5;
    }

    public static f1 c(f1 f1Var, Matrix matrix) {
        if (f1Var == null || f1Var.isEmpty()) {
            return null;
        }
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        float fHypot = (float) Math.hypot(fArr[0], fArr[3]);
        float degrees = (float) Math.toDegrees(Math.atan2(fArr[1], fArr[0]));
        c1 c1VarK = f1.k();
        e5 e5VarG = f1Var.iterator();
        while (e5VarG.hasNext()) {
            gu.a aVar = (gu.a) e5VarG.next();
            float[] fArr2 = {aVar.f20757b, aVar.f20758c};
            matrix.mapPoints(fArr2);
            c1VarK.d(new gu.a(fArr2[0], fArr2[1], aVar.f20759d * fHypot, aVar.f20760e - degrees, aVar.f20761f));
        }
        return c1VarK.g();
    }

    public final void b(Matrix matrix) {
        this.f3655b.transform(matrix);
        matrix.mapRect(this.f3656c);
        if (this.f3659f) {
            this.f3665m = c(this.k, matrix);
            this.f3666n = c(this.f3664l, matrix);
        } else {
            this.f3667o = a(this.f3662i, matrix);
            this.f3668p = a(this.f3663j, matrix);
        }
        Path path = this.f3657d;
        if (path != null) {
            path.transform(matrix);
        }
        RectF rectF = this.f3658e;
        if (rectF != null) {
            matrix.mapRect(rectF);
        }
    }
}
