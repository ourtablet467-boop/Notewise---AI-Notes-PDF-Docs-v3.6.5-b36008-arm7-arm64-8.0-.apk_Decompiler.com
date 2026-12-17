package a7;

import android.graphics.PointF;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PointF f163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f164c;

    public k(PointF pointF, boolean z5, List list) {
        this.f163b = pointF;
        this.f164c = z5;
        this.f162a = new ArrayList(list);
    }

    public final void a(float f10, float f11) {
        if (this.f163b == null) {
            this.f163b = new PointF();
        }
        this.f163b.set(f10, f11);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ShapeData{numCurves=");
        sb2.append(this.f162a.size());
        sb2.append("closed=");
        return a2.b.l(sb2, this.f164c, '}');
    }

    public k() {
        this.f162a = new ArrayList();
    }
}
