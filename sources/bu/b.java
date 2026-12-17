package bu;

import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RectF f3647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path f3648b;

    public b(RectF rectF, RectF rectF2) {
        RectF rectF3 = new RectF(rectF);
        this.f3647a = rectF3;
        if (!rectF3.intersect(rectF2) || rectF3.isEmpty()) {
            rectF3.setEmpty();
        }
        Path path = new Path();
        this.f3648b = path;
        path.addOval(rectF3, Path.Direction.CW);
    }

    @Override // bu.a
    public final Path a() {
        return this.f3648b;
    }

    @Override // bu.a
    public final RectF getBoundingBox() {
        return this.f3647a;
    }

    @Override // bu.a
    public final boolean isEmpty() {
        return this.f3647a.isEmpty();
    }
}
