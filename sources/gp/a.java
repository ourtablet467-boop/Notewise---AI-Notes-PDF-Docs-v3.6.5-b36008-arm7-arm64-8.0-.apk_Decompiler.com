package gp;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.l;
import com.bumptech.glide.load.data.c;
import com.bumptech.glide.load.data.d;
import com.google.android.gms.internal.mlkit_vision_digital_ink.qa;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.j0;
import cp.h;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f20691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0 f20692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f20693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ListenableFuture f20694e;

    public a(Context context, j0 j0Var, h hVar) {
        this.f20691b = context;
        this.f20692c = j0Var;
        this.f20693d = hVar;
    }

    @Override // com.bumptech.glide.load.data.d
    public final Class a() {
        return Bitmap.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void b() {
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
        ListenableFuture listenableFuture = this.f20694e;
        if (listenableFuture != null) {
            listenableFuture.cancel(true);
            this.f20694e = null;
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final int d() {
        return 1;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(l lVar, c cVar) {
        ap.a aVar = new ap.a(26, this, this.f20693d.f15609b);
        j0 j0Var = this.f20692c;
        ListenableFuture listenableFutureI = j0Var.i((Callable) aVar);
        this.f20694e = listenableFutureI;
        listenableFutureI.d(new qa(9, listenableFutureI, new fp.a(cVar, 1)), j0Var);
    }
}
