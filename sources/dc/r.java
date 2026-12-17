package dc;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r extends x {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f16820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Matrix f16821d;

    public r(ArrayList arrayList, Matrix matrix) {
        this.f16820c = arrayList;
        this.f16821d = matrix;
    }

    @Override // dc.x
    public final void a(Matrix matrix, cc.a aVar, int i11, Canvas canvas) {
        ArrayList arrayList = this.f16820c;
        int size = arrayList.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList.get(i12);
            i12++;
            ((x) obj).a(this.f16821d, aVar, i11, canvas);
        }
    }
}
