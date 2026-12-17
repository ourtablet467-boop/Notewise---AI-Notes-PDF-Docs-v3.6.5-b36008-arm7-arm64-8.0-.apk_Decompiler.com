package xu;

import android.graphics.PointF;
import uc.f1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements d50.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d50.c f45686b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Float f45687c;

    public /* synthetic */ e(d50.c cVar, Float f10) {
        this.f45686b = cVar;
        this.f45687c = f10;
    }

    @Override // d50.b
    public final Object invoke(Object obj, Object obj2) {
        return (f1) this.f45686b.invoke(this.f45687c, (PointF) obj, (PointF) obj2);
    }
}
