package pw;

import com.yygg.note.app.note.zoom.DocumentZoomView;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DocumentZoomView f35879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o f35880c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f35881d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f35882e;

    public /* synthetic */ g(DocumentZoomView documentZoomView, o oVar, float f10, float f11) {
        this.f35879b = documentZoomView;
        this.f35880c = oVar;
        this.f35881d = f10;
        this.f35882e = f11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11 = DocumentZoomView.f15336v;
        this.f35879b.a(this.f35880c, this.f35881d, this.f35882e);
    }
}
