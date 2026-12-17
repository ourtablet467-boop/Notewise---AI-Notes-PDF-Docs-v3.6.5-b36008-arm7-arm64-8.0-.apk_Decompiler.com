package es;

import android.graphics.PointF;
import android.util.Pair;
import ao.k;
import bo.y;
import co.r;
import cy.g3;
import cy.h3;
import cy.i0;
import cy.k5;
import cy.m0;
import cy.o0;
import cy.w3;
import fu.j;
import fu.n;
import fu.o;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import jz.w;
import jz.x;
import oz.m;
import uc.h2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements Function {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f18265b;

    public /* synthetic */ g(int i11) {
        this.f18265b = i11;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0036  */
    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:19:0x005c A[LOOP:0: B:15:0x004a->B:19:0x005c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:98:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0065 A[SYNTHETIC] */
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        byte[] bArrU;
        k5 k5VarQ;
        y yVarZ;
        String imageId;
        int length;
        int iCharCount;
        int iCodePointAt;
        switch (this.f18265b) {
            case 0:
                return (c) ((Pair) obj).first;
            case 1:
                return new n((m) obj).D();
            case 2:
                return ((dt.e) obj).f17050b;
            case 3:
                return ((eu.g) obj).f18304b;
            case 4:
                return (eu.g) obj;
            case 5:
                PointF pointF = ((eu.g) obj).f18307e;
                return o.n0(pointF.x, pointF.y);
            case 6:
                return ((eu.g) obj).f18307e;
            case 7:
                return Long.valueOf(((ir.f) obj).getDurationMs());
            case 8:
                return ((ir.f) obj).getId();
            case 9:
                ir.e eVar = (ir.e) ((ir.f) obj).m27toBuilder();
                eVar.q(ir.g.PLAYBACK_STATE_IDLE);
                eVar.n(false);
                return (ir.f) eVar.m19build();
            case 10:
                return ((i0) obj).getId();
            case 11:
                return ((dx.c) obj).z();
            case 12:
                w3 w3Var = ((fz.b) obj).f19537c;
                w3Var.getClass();
                return Integer.valueOf(w3Var.getPageNumber());
            case 13:
                return (Integer) ((Map.Entry) obj).getKey();
            case 14:
                return new fz.b(null, (w3) obj);
            case 15:
                return ((h3) obj).o();
            case 16:
                g3 g3VarQ = h3.q();
                g3VarQ.j(((m0) obj).s());
                return (h3) g3VarQ.m19build();
            case 17:
                return new LinkedList();
            case 18:
                return (j) ((List) obj).get(0);
            case 19:
                return ((Map.Entry) obj).getValue().toString();
            case 20:
                return ((Integer) obj).toString();
            case 21:
                return ((jq.j) obj).getId();
            case 22:
                w wVarN = x.n();
                wVarN.j((o0) obj);
                return (x) wVarN.m19build();
            case 23:
                return new hz.a((w3) obj, false);
            case 24:
                return new ho.j((r) obj, 0);
            case 25:
                k kVar = (k) ((re.m) obj).d(k.class);
                if (kVar == null) {
                    return null;
                }
                re.d pdfPageInfo = kVar.getPdfPageInfo();
                if (pdfPageInfo != null && (bArrU = pdfPageInfo.f38091b.u()) != null) {
                    try {
                        k5VarQ = k5.q(bArrU);
                        break;
                    } catch (Throwable unused) {
                        k5VarQ = null;
                    }
                    if (k5VarQ == null) {
                        return null;
                    }
                    return k5VarQ.o();
                }
                k5VarQ = null;
                if (k5VarQ == null) {
                    return null;
                }
                return k5VarQ.o();
            case 26:
                h2 h2Var = (h2) obj;
                h2Var.getClass();
                return h2Var.stream();
            case 27:
                return new ho.d((io.a) obj, 0);
            case 28:
                re.d blockData = ((ao.o) obj).getBlockData();
                if (blockData != null) {
                    try {
                        yVarZ = y.Z(blockData.f38091b.u());
                    } catch (Throwable unused2) {
                        yVarZ = null;
                    }
                    if (yVarZ == null) {
                        return null;
                    }
                    imageId = yVarZ.D().getImageId();
                    length = imageId.length();
                    iCharCount = 0;
                    while (true) {
                        if (iCharCount < length) {
                            return null;
                        }
                        iCodePointAt = imageId.codePointAt(iCharCount);
                        if (!Character.isWhitespace(iCodePointAt)) {
                            return imageId;
                        }
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                    break;
                }
                yVarZ = null;
                if (yVarZ == null) {
                    return null;
                }
                imageId = yVarZ.D().getImageId();
                length = imageId.length();
                iCharCount = 0;
                while (true) {
                    if (iCharCount < length) {
                        return null;
                    }
                    iCodePointAt = imageId.codePointAt(iCharCount);
                    if (!Character.isWhitespace(iCodePointAt)) {
                        return imageId;
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
                break;
            default:
                return new ho.e((re.m) obj, 2);
        }
    }
}
