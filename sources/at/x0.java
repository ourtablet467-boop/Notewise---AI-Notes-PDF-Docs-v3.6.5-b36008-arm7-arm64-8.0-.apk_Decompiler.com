package at;

import android.graphics.Matrix;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1639g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final oz.n f1640h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1641i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1642j;
    public String k;

    public x0(String str, MotionEvent motionEvent, Matrix matrix, Matrix matrix2, float f10, int i11, Integer num) {
        int action;
        oz.n nVarM0;
        int iC = oz.o.c(motionEvent, i11);
        this.k = str;
        this.f1641i = motionEvent.getX(iC);
        this.f1642j = motionEvent.getY(iC);
        this.f1633a = f10;
        if (num != null) {
            action = num.intValue();
        } else if (oz.t.f33741a.contains(Integer.valueOf(motionEvent.getActionMasked()))) {
            switch (motionEvent.getActionMasked()) {
                case 211:
                    action = 0;
                    break;
                case 212:
                    action = 1;
                    break;
                case 213:
                    action = 2;
                    break;
                case 214:
                    action = 3;
                    break;
                default:
                    action = motionEvent.getActionMasked();
                    break;
            }
        } else {
            action = motionEvent.getAction();
        }
        this.f1637e = action;
        this.f1634b = oz.o.d(motionEvent) || action == 3;
        this.f1635c = motionEvent.getToolType(oz.o.c(motionEvent, iC)) == 2;
        this.f1636d = motionEvent.getToolType(oz.o.c(motionEvent, iC)) == 4;
        this.f1638f = motionEvent.getButtonState();
        this.f1639g = motionEvent.getPointerCount();
        int iC2 = oz.o.c(motionEvent, iC);
        float x8 = motionEvent.getX(iC2);
        float y7 = motionEvent.getY(iC2);
        float pressure = motionEvent.getPressure(iC2);
        long eventTime = motionEvent.getEventTime();
        double dA = oz.o.a(motionEvent);
        int historySize = motionEvent.getHistorySize();
        if (historySize <= 0) {
            nVarM0 = oz.n.m0(1);
            float[] fArr = nVarM0.f33696b;
            fArr[0] = x8;
            fArr[1] = y7;
            nVarM0.f33697c[0] = pressure;
            nVarM0.f33698d[0] = eventTime;
            nVarM0.f33699e[0] = dA;
        } else {
            int i12 = historySize - 1;
            float historicalX = motionEvent.getHistoricalX(iC2, i12);
            float historicalY = motionEvent.getHistoricalY(iC2, i12);
            float historicalPressure = motionEvent.getHistoricalPressure(iC2, i12);
            long historicalEventTime = motionEvent.getHistoricalEventTime(i12);
            double dB = oz.o.b(motionEvent, i12);
            if (x8 == historicalX && y7 == historicalY && pressure == historicalPressure) {
                x8 = historicalX;
                y7 = historicalY;
                pressure = historicalPressure;
                eventTime = historicalEventTime;
                dA = dB;
            } else {
                historySize++;
            }
            oz.n nVarM1 = oz.n.m0(historySize);
            double[] dArr = nVarM1.f33699e;
            long[] jArr = nVarM1.f33698d;
            float f11 = x8;
            float[] fArr2 = nVarM1.f33697c;
            float[] fArr3 = nVarM1.f33696b;
            int i13 = 0;
            while (i13 < historySize) {
                float f12 = y7;
                if (i13 == historySize - 1) {
                    int i14 = i13 * 2;
                    fArr3[i14] = f11;
                    fArr3[i14 + 1] = f12;
                    fArr2[i13] = pressure;
                    jArr[i13] = eventTime;
                    dArr[i13] = dA;
                } else {
                    int i15 = i13 * 2;
                    fArr3[i15] = motionEvent.getHistoricalX(iC2, i13);
                    fArr3[i15 + 1] = motionEvent.getHistoricalY(iC2, i13);
                    fArr2[i13] = motionEvent.getHistoricalPressure(iC2, i13);
                    jArr[i13] = motionEvent.getHistoricalEventTime(i13);
                    dArr[i13] = oz.o.b(motionEvent, i13);
                }
                i13++;
                y7 = f12;
            }
            nVarM0 = nVarM1;
        }
        float[] fArr4 = nVarM0.f33696b;
        this.f1640h = nVarM0;
        if (matrix != null) {
            matrix.mapPoints(fArr4);
        }
        if (matrix2 == null || matrix2.isIdentity()) {
            return;
        }
        matrix2.mapPoints(fArr4);
    }

    public final long a() {
        long[] jArr = this.f1640h.f33698d;
        return jArr[jArr.length - 1];
    }

    public final double b() {
        double[] dArr = this.f1640h.f33699e;
        return dArr[dArr.length - 1];
    }

    public final float c() {
        float[] fArr = this.f1640h.f33697c;
        return fArr[fArr.length - 1];
    }

    public final float d() {
        if (f()) {
            return 0.0f;
        }
        float[] fArr = this.f1640h.f33696b;
        return fArr[fArr.length - 2];
    }

    public final float e() {
        if (f()) {
            return 0.0f;
        }
        float[] fArr = this.f1640h.f33696b;
        return fArr[fArr.length - 1];
    }

    public final boolean f() {
        return this.k.equals("PAGE_ID_OUTSIDE");
    }

    public final void g(es.c cVar, es.c cVar2) {
        if (this.k.equals(cVar2.k())) {
            return;
        }
        boolean zEquals = this.k.equals("PAGE_ID_OUTSIDE");
        oz.n nVar = this.f1640h;
        if (zEquals) {
            this.k = cVar2.k();
            cVar2.p().mapPoints(nVar.f33696b);
            return;
        }
        if (cVar != null && cVar.k().equals(this.k)) {
            this.k = cVar2.k();
            cVar.j().mapPoints(nVar.f33696b);
            cVar2.p().mapPoints(nVar.f33696b);
            return;
        }
        int i11 = 0;
        float[] fArr = {this.f1641i, this.f1642j};
        cVar2.p().mapPoints(fArr);
        this.k = cVar2.k();
        float f10 = fArr[0];
        float[] fArr2 = nVar.f33696b;
        float f11 = f10 - fArr2[fArr2.length - 2];
        float f12 = fArr[1] - fArr2[fArr2.length - 1];
        while (true) {
            float[] fArr3 = nVar.f33696b;
            if (i11 >= fArr3.length) {
                return;
            }
            fArr3[i11] = fArr3[i11] + f11;
            int i12 = i11 + 1;
            fArr3[i12] = fArr3[i12] + f12;
            i11 += 2;
        }
    }
}
