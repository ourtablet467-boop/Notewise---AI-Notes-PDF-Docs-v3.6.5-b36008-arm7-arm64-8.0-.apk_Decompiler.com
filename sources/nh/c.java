package nh;

import android.graphics.Point;
import android.graphics.Rect;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import pa.b2;
import pa.ye;
import yg.j;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d6.a f30773a = new d6.a(11);

    public static boolean a(AtomicReference atomicReference, String str) {
        if (atomicReference.get() != null) {
            return ((Boolean) atomicReference.get()).booleanValue();
        }
        boolean z5 = aa.e.a(yg.g.c().b(), str) > 0;
        atomicReference.set(Boolean.valueOf(z5));
        return z5;
    }

    public static Rect b(List list) {
        Iterator it = list.iterator();
        int iMax = Integer.MIN_VALUE;
        int iMin = Integer.MAX_VALUE;
        int iMin2 = Integer.MAX_VALUE;
        int iMax2 = Integer.MIN_VALUE;
        while (it.hasNext()) {
            Point point = (Point) it.next();
            iMin = Math.min(iMin, point.x);
            iMax = Math.max(iMax, point.x);
            iMin2 = Math.min(iMin2, point.y);
            iMax2 = Math.max(iMax2, point.y);
        }
        return new Rect(iMin, iMin2, iMax, iMax2);
    }

    public static ye c(int i11) {
        switch (i11) {
            case 1:
                return ye.LATIN;
            case 2:
                return ye.LATIN_AND_CHINESE;
            case 3:
                return ye.LATIN_AND_DEVANAGARI;
            case 4:
                return ye.LATIN_AND_JAPANESE;
            case 5:
                return ye.LATIN_AND_KOREAN;
            case 6:
                return ye.CREDIT_CARD;
            case 7:
                return ye.DOCUMENT;
            case 8:
                return ye.PIXEL_AI;
            default:
                return ye.TYPE_UNKNOWN;
        }
    }

    public static n9.d[] d(lh.g gVar) {
        if (gVar.g()) {
            return j.f46369a;
        }
        switch (gVar.d()) {
            case 2:
                return new n9.d[]{j.f46371c};
            case 3:
                return new n9.d[]{j.f46373e};
            case 4:
                return new n9.d[]{j.f46374f};
            case 5:
                return new n9.d[]{j.f46375g};
            case 6:
            case 7:
            case 8:
                return new n9.d[]{j.f46372d};
            default:
                return new n9.d[]{j.f46370b};
        }
    }

    public static List e(b2 b2Var) {
        Point[] pointArr = new Point[4];
        double dSin = Math.sin(Math.toRadians(b2Var.f34637f));
        double dCos = Math.cos(Math.toRadians(b2Var.f34637f));
        int i11 = b2Var.f34633b;
        int i12 = b2Var.f34634c;
        pointArr[0] = new Point(i11, i12);
        double d11 = b2Var.f34635d;
        Point point = new Point((int) (((double) i11) + (d11 * dCos)), (int) ((d11 * dSin) + ((double) i12)));
        pointArr[1] = point;
        double d12 = point.x;
        int i13 = b2Var.f34636e;
        pointArr[2] = new Point((int) (d12 - (((double) i13) * dSin)), (int) ((((double) i13) * dCos) + ((double) pointArr[1].y)));
        Point point2 = pointArr[0];
        int i14 = point2.x;
        Point point3 = pointArr[2];
        int i15 = point3.x;
        Point point4 = pointArr[1];
        pointArr[3] = new Point((i15 - point4.x) + i14, (point3.y - point4.y) + point2.y);
        return Arrays.asList(pointArr);
    }
}
