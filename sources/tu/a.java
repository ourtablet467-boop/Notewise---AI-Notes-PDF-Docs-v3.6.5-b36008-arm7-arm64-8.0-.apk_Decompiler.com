package tu;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Size f40523f = new Size(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f40524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f40525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f40526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Size f40527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f40528e;

    public a(Bitmap bitmap, RectF rectF, int i11, Size size, int i12) {
        this.f40524a = bitmap;
        this.f40525b = new RectF(rectF);
        this.f40526c = i11;
        this.f40527d = size;
        this.f40528e = i12;
    }

    public static a a(RectF rectF) {
        return new a(null, new RectF(rectF), 3, f40523f, 1);
    }

    public static a b(RectF rectF) {
        return new a(null, new RectF(rectF), 1, f40523f, 1);
    }

    public a(a aVar) {
        this.f40524a = aVar.f40524a;
        this.f40525b = new RectF(aVar.f40525b);
        this.f40526c = aVar.f40526c;
        this.f40527d = aVar.f40527d;
        this.f40528e = aVar.f40528e;
    }
}
