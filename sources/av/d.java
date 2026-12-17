package av;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.SystemClock;
import cy.a7;
import cy.u7;
import java.util.LinkedList;
import na.wd;
import pu.v;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1665a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f1666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Paint f1667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedList f1668d = new LinkedList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1669e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1670f;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public d(u7 u7Var, float f10, float f11) {
        if (!u7Var.v().equals(a7.POINTER_MODE_LINE)) {
            throw new IllegalArgumentException("Invalid pointer mode, line mode expected");
        }
        this.f1665a = ((Integer) v.f35799a.clamp(Integer.valueOf(u7Var.u()))).intValue();
        this.f1666b = v.d(wd.v(u7Var.q()));
        this.f1667c = v.a(wd.v(u7Var.q()));
        this.f1669e = f10;
        this.f1670f = f11;
    }

    @Override // av.e
    public final void a(Canvas canvas) {
        LinkedList linkedList = this.f1668d;
        if (linkedList.isEmpty()) {
            return;
        }
        v.g(canvas, linkedList, this.f1666b, this.f1667c);
    }

    @Override // av.e
    public final void b(float[] fArr, float[] fArr2, double d11) {
        if (fArr.length != 0) {
            if (fArr2.length == 0) {
                return;
            }
            Path path = new Path();
            path.moveTo(this.f1669e, this.f1670f);
            for (int i11 = 0; i11 < Math.min(fArr.length, fArr2.length); i11++) {
                path.lineTo(fArr[i11], fArr2[i11]);
                this.f1669e = fArr[i11];
                this.f1670f = fArr2[i11];
            }
            this.f1668d.offer(new c(path, d11));
        }
    }

    public final void c() {
        LinkedList<c> linkedList;
        int i11;
        long jUptimeMillis = SystemClock.uptimeMillis();
        while (true) {
            linkedList = this.f1668d;
            boolean zIsEmpty = linkedList.isEmpty();
            i11 = this.f1665a;
            if (zIsEmpty || ((c) linkedList.element()).f1663b + ((double) i11) > jUptimeMillis) {
                break;
            } else {
                linkedList.poll();
            }
        }
        for (c cVar : linkedList) {
            double d11 = i11;
            cVar.f1664c = 1.0f - ((float) (Math.min(d11, Math.max(jUptimeMillis - cVar.f1663b, 0.0d)) / d11));
        }
    }
}
