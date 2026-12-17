package eu;

import android.graphics.PointF;
import java.util.function.BiConsumer;
import uc.c1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c1 f18392b;

    public /* synthetic */ q(c1 c1Var, int i11) {
        this.f18391a = i11;
        this.f18392b = c1Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f18391a) {
            case 0:
                String str = (String) obj;
                g gVar = (g) obj2;
                f fVar = gVar.f18305c;
                double d11 = gVar.f18306d;
                PointF pointF = gVar.f18307e;
                this.f18392b.d(new g(str, fVar, d11, new PointF(pointF.x, pointF.y)));
                break;
            default:
                String str2 = (String) obj;
                g gVar2 = (g) obj2;
                f fVar2 = gVar2.f18305c;
                double d12 = gVar2.f18306d;
                PointF pointF2 = gVar2.f18307e;
                this.f18392b.d(new g(str2, fVar2, d12, new PointF(pointF2.x, pointF2.y)));
                break;
        }
    }
}
