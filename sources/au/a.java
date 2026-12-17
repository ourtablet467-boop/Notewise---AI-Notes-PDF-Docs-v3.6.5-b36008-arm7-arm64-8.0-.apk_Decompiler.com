package au;

import android.graphics.PointF;
import es.c;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Function {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PointF f1648c;

    public /* synthetic */ a(PointF pointF, int i11) {
        this.f1647b = i11;
        this.f1648c = pointF;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        c cVar = (c) obj;
        switch (this.f1647b) {
            case 0:
                return new b(3, cVar, null, this.f1648c);
            default:
                return new b(2, cVar, this.f1648c, null);
        }
    }
}
