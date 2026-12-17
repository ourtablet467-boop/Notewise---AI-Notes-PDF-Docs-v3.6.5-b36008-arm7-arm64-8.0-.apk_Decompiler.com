package v0;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g0 implements View.OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public s1 f41821a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f41822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f41823c;

    public g0(View view, u uVar) {
        this.f41822b = view;
        this.f41823c = uVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        s1 s1VarG = s1.g(view, windowInsets);
        int i11 = Build.VERSION.SDK_INT;
        u uVar = this.f41823c;
        if (i11 < 30) {
            h0.a(windowInsets, this.f41822b);
            if (s1VarG.equals(this.f41821a)) {
                return uVar.u(view, s1VarG).f();
            }
        }
        this.f41821a = s1VarG;
        s1 s1VarU = uVar.u(view, s1VarG);
        if (i11 >= 30) {
            return s1VarU.f();
        }
        WeakHashMap weakHashMap = q0.f41885a;
        f0.c(view);
        return s1VarU.f();
    }
}
