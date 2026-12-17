package f7;

import a7.k;
import android.graphics.Path;
import android.graphics.PointF;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final PointF f19070a = new PointF();

    public static PointF a(PointF pointF, PointF pointF2) {
        return new PointF(pointF.x + pointF2.x, pointF.y + pointF2.y);
    }

    public static float b(float f10, float f11, float f12) {
        return Math.max(f11, Math.min(f12, f10));
    }

    public static int c(int i11) {
        return Math.max(0, Math.min(255, i11));
    }

    public static int d(float f10, float f11) {
        int i11 = (int) f10;
        int i12 = (int) f11;
        int i13 = i11 / i12;
        int i14 = i11 % i12;
        if (!((i11 ^ i12) >= 0) && i14 != 0) {
            i13--;
        }
        return i11 - (i12 * i13);
    }

    public static void e(k kVar, Path path) {
        Path path2;
        path.reset();
        PointF pointF = kVar.f163b;
        ArrayList arrayList = kVar.f162a;
        path.moveTo(pointF.x, pointF.y);
        float f10 = pointF.x;
        float f11 = pointF.y;
        PointF pointF2 = f19070a;
        pointF2.set(f10, f11);
        int i11 = 0;
        while (i11 < arrayList.size()) {
            y6.a aVar = (y6.a) arrayList.get(i11);
            PointF pointF3 = aVar.f45970a;
            PointF pointF4 = aVar.f45971b;
            PointF pointF5 = aVar.f45972c;
            if (pointF3.equals(pointF2) && pointF4.equals(pointF5)) {
                path.lineTo(pointF5.x, pointF5.y);
                path2 = path;
            } else {
                path2 = path;
                path2.cubicTo(pointF3.x, pointF3.y, pointF4.x, pointF4.y, pointF5.x, pointF5.y);
            }
            pointF2.set(pointF5.x, pointF5.y);
            i11++;
            path = path2;
        }
        Path path3 = path;
        if (kVar.f164c) {
            path3.close();
        }
    }

    public static float f(float f10, float f11, float f12) {
        return k2.a.S(f11, f10, f12, f10);
    }

    public static void g(y6.e eVar, int i11, ArrayList arrayList, y6.e eVar2, v6.k kVar) {
        if (eVar.a(i11, kVar.getName())) {
            String name = kVar.getName();
            y6.e eVar3 = new y6.e(eVar2);
            eVar3.f45995a.add(name);
            y6.e eVar4 = new y6.e(eVar3);
            eVar4.f45996b = kVar;
            arrayList.add(eVar4);
        }
    }
}
