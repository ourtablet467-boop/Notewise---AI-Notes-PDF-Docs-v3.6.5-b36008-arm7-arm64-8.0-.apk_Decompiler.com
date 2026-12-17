package p;

import android.content.Context;
import android.view.View;
import android.view.Window;
import com.huawei.hms.network.embedded.p9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class x2 implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o.a f34009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y2 f34010c;

    public x2(y2 y2Var) {
        this.f34010c = y2Var;
        Context context = y2Var.f34012a.getContext();
        CharSequence charSequence = y2Var.f34019h;
        o.a aVar = new o.a();
        aVar.f31102f = p9.b.k;
        aVar.f31104h = p9.b.k;
        aVar.f31108m = null;
        aVar.f31109n = null;
        aVar.f31110o = false;
        aVar.f31111p = false;
        aVar.f31112q = 16;
        aVar.f31106j = context;
        aVar.f31098b = charSequence;
        this.f34009b = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        y2 y2Var = this.f34010c;
        Window.Callback callback = y2Var.k;
        if (callback != null && y2Var.f34022l) {
            callback.onMenuItemSelected(0, this.f34009b);
        }
    }
}
