package bs;

import android.graphics.Bitmap;
import android.graphics.Paint;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final fs.c f3385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dv.a f3387c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f3388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f3389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f3390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bitmap f3391g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f3392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f3393i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f3394j;

    public d(fs.c cVar, int i11, dv.a aVar, b bVar, ArrayList arrayList) {
        Paint paint = pu.d.f35687a;
        boolean z5 = true;
        this.f3388d = a2.b.c(true, true);
        this.f3394j = new Object();
        this.f3385a = cVar;
        this.f3386b = i11;
        this.f3387c = aVar;
        Bitmap bitmap = null;
        this.f3389e = bVar != null ? bVar.f3374d : null;
        this.f3391g = bVar != null ? bVar.f3372b : bitmap;
        this.f3392h = bVar != null ? bVar.f3373c : 1.0f;
        if (bVar == null) {
            z5 = false;
        }
        this.f3390f = z5;
        this.f3393i = arrayList;
    }
}
