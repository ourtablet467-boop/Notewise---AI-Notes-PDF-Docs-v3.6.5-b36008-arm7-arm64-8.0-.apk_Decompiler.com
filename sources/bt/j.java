package bt;

import android.graphics.RectF;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j implements Predicate {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RectF f3581c;

    public /* synthetic */ j(RectF rectF, int i11) {
        this.f3580b = i11;
        this.f3581c = rectF;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f3580b) {
            case 0:
                dt.f fVar = (dt.f) obj;
                return !fVar.f17040c && RectF.intersects(this.f3581c, fVar.a());
            case 1:
                return RectF.intersects(((dt.f) obj).b(), this.f3581c);
            default:
                return ((wt.b) obj).f().f48068c.intersect(this.f3581c);
        }
    }
}
