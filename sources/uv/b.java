package uv;

import android.view.View;
import android.widget.FrameLayout;
import g5.s1;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends s1 {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final lo.o f41629u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Consumer f41630v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public xv.d f41631w;

    /* JADX WARN: Illegal instructions before constructor call */
    public b(lo.o oVar, k kVar) {
        FrameLayout frameLayout = (FrameLayout) oVar.f27996b;
        super(frameLayout);
        this.f41629u = oVar;
        this.f41630v = kVar;
        frameLayout.setId(View.generateViewId());
        frameLayout.setClipToOutline(true);
    }
}
