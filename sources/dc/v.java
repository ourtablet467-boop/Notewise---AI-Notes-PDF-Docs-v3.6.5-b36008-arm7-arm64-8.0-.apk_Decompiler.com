package dc;

import android.graphics.Matrix;
import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class v extends w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f16833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f16834c;

    @Override // dc.w
    public final void a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f16835a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.f16833b, this.f16834c);
        path.transform(matrix);
    }
}
