package z60;

import java.util.HashMap;
import java.util.StringTokenizer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class n1 extends d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f47617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f47618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f47619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f47620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f47621i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f47622j;
    public final float k;

    /* JADX WARN: Code duplicated, block: B:86:0x014e  */
    public n1(d dVar, double d11, String str) {
        this.f47619g = -1;
        this.f47476b = dVar.f47476b;
        this.f47617e = dVar;
        this.f47618f = d11;
        HashMap map = new HashMap();
        int i11 = 2;
        if (str != null && str.length() != 0) {
            StringTokenizer stringTokenizer = new StringTokenizer(str, ",");
            while (stringTokenizer.hasMoreTokens()) {
                String[] strArrSplit = stringTokenizer.nextToken().trim().split("=");
                if (strArrSplit != null) {
                    if (strArrSplit.length == 2) {
                        map.put(strArrSplit[0].trim(), strArrSplit[1].trim());
                    } else if (strArrSplit.length == 1) {
                        map.put(strArrSplit[0].trim(), null);
                    }
                }
            }
        }
        if (!map.containsKey("origin")) {
            if (map.containsKey("x")) {
                float[] fArrI = y1.i((String) map.get("x"));
                this.f47620h = (int) fArrI[0];
                this.f47622j = fArrI[1];
            } else {
                this.f47620h = 3;
                this.f47622j = 0.0f;
            }
            if (!map.containsKey("y")) {
                this.f47621i = 3;
                this.k = 0.0f;
                return;
            } else {
                float[] fArrI2 = y1.i((String) map.get("y"));
                this.f47621i = (int) fArrI2[0];
                this.k = fArrI2[1];
                return;
            }
        }
        String strConcat = (String) map.get("origin");
        if (strConcat == null || strConcat.length() == 0) {
            i11 = 6;
        } else {
            strConcat = strConcat.length() == 1 ? strConcat.concat("c") : strConcat;
            if (strConcat.equals("bl") || strConcat.equals("lb")) {
                i11 = 0;
            } else if (strConcat.equals("bc") || strConcat.equals("cb")) {
                i11 = 1;
            } else if (!strConcat.equals("br") && !strConcat.equals("rb")) {
                if (strConcat.equals("cl") || strConcat.equals("lc")) {
                    i11 = 9;
                } else if (strConcat.equals("cc")) {
                    i11 = 10;
                } else if (strConcat.equals("cr") || strConcat.equals("cr")) {
                    i11 = 11;
                } else if (strConcat.equals("tl") || strConcat.equals("lt")) {
                    i11 = 3;
                } else if (strConcat.equals("tc") || strConcat.equals("ct")) {
                    i11 = 4;
                } else if (strConcat.equals("tr") || strConcat.equals("rt")) {
                    i11 = 5;
                } else if (strConcat.equals("Bl") || strConcat.equals("lB")) {
                    i11 = 6;
                } else if (strConcat.equals("Bc") || strConcat.equals("cB")) {
                    i11 = 8;
                } else if (strConcat.equals("Br") || strConcat.equals("rB")) {
                    i11 = 7;
                } else {
                    i11 = 6;
                }
            }
        }
        this.f47619g = i11;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // z60.d
    public final h d(a2 a2Var) {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        d dVar = this.f47617e;
        int i11 = this.f47619g;
        if (i11 == -1) {
            return new o1(dVar.d(a2Var), this.f47618f, y1.h(this.f47620h, a2Var) * this.f47622j, y1.h(this.f47621i, a2Var) * this.k);
        }
        h hVarD = dVar.d(a2Var);
        float f15 = hVarD.f47548f;
        float f16 = 0.0f;
        switch (i11) {
            case 0:
                f10 = -f15;
                f13 = f10;
                f12 = f16;
                break;
            case 1:
                f16 = hVarD.f47546d / 2.0f;
                f10 = -f15;
                f13 = f10;
                f12 = f16;
                break;
            case 2:
                f16 = hVarD.f47546d;
                f10 = -f15;
                f13 = f10;
                f12 = f16;
                break;
            case 3:
                f10 = hVarD.f47547e;
                f13 = f10;
                f12 = f16;
                break;
            case 4:
                f16 = hVarD.f47546d / 2.0f;
                f10 = hVarD.f47547e;
                f13 = f10;
                f12 = f16;
                break;
            case 5:
                f16 = hVarD.f47546d;
                f10 = hVarD.f47547e;
                f13 = f10;
                f12 = f16;
                break;
            case 6:
            default:
                f12 = 0.0f;
                f13 = 0.0f;
                break;
            case 7:
                f11 = hVarD.f47546d;
                f12 = f11;
                f13 = 0.0f;
                break;
            case 8:
                f11 = hVarD.f47546d / 2.0f;
                f12 = f11;
                f13 = 0.0f;
                break;
            case 9:
                f12 = 0.0f;
                f13 = (hVarD.f47547e - f15) / 2.0f;
                break;
            case 10:
                f16 = hVarD.f47546d / 2.0f;
                f14 = hVarD.f47547e;
                f10 = (f14 - f15) / 2.0f;
                f13 = f10;
                f12 = f16;
                break;
            case 11:
                f16 = hVarD.f47546d;
                f14 = hVarD.f47547e;
                f10 = (f14 - f15) / 2.0f;
                f13 = f10;
                f12 = f16;
                break;
        }
        return new o1(hVarD, this.f47618f, f12, f13);
    }
}
