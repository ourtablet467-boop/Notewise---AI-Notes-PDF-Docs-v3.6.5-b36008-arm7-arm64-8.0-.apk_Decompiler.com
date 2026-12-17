package ct;

import android.graphics.Bitmap;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f15673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final RectF f15674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f15675c = false;

    public a(Bitmap bitmap) {
        this.f15673a = bitmap;
        this.f15674b = new RectF(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
    }
}
