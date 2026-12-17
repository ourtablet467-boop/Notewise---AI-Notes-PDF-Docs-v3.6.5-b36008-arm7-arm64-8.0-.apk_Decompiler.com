package pu;

import android.graphics.PointF;
import uc.d1;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x implements d50.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f35803b;

    public /* synthetic */ x(int i11) {
        this.f35803b = i11;
    }

    @Override // d50.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f35803b) {
            case 0:
                PointF pointF = (PointF) obj2;
                PointF pointF2 = (PointF) obj3;
                if (((Float) obj).floatValue() == 2.0d / Math.sqrt(3.0d)) {
                    float fMin = Math.min(pointF.x, pointF2.x);
                    float fMin2 = Math.min(pointF.y, pointF2.y);
                    float fMax = Math.max(pointF.x, pointF2.x);
                    float fMax2 = Math.max(pointF.y, pointF2.y);
                    float f10 = (pointF.x + pointF2.x) / 2.0f;
                    return f1.r(new fu.i(fMin, fMax2, f10, fMin2, new float[]{fMin, fMax2, f10, fMin2}), new fu.i(fMax, fMax2, f10, fMin2, new float[]{fMax, fMax2, f10, fMin2}), new fu.i(fMax, fMax2, fMin, fMax2, new float[]{fMax, fMax2, fMin, fMax2}));
                }
                float f11 = pointF2.x;
                float f12 = pointF2.y;
                float f13 = pointF.x;
                float f14 = pointF.y;
                fu.i iVar = new fu.i(f11, f12, f13, f14, new float[]{f11, f12, f13, f14});
                int i11 = f1.f41183c;
                return new d1(iVar);
            default:
                PointF pointF3 = (PointF) obj2;
                PointF pointF4 = (PointF) obj3;
                float f15 = pointF4.x;
                float f16 = pointF4.y;
                float f17 = pointF3.x;
                float f18 = pointF3.y;
                fu.i iVar2 = new fu.i(f15, f16, f17, f18, new float[]{f15, f16, f17, f18});
                int i12 = f1.f41183c;
                return new d1(iVar2);
        }
    }
}
