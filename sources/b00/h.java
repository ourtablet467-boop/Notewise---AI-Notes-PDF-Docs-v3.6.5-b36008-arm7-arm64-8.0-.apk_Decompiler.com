package b00;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import s1.c0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LayoutInflater f2060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LayoutInflater f2061b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, c0 c0Var) {
        super(context);
        context.getClass();
        n5.a aVar = new n5.a(this, 1);
        this.f2060a = null;
        c0Var.getClass();
        c0Var.f38601p0.a(aVar);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f2061b == null) {
            if (this.f2060a == null) {
                this.f2060a = (LayoutInflater) getBaseContext().getSystemService("layout_inflater");
            }
            this.f2061b = this.f2060a.cloneInContext(this);
        }
        return this.f2061b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(LayoutInflater layoutInflater, c0 c0Var) {
        layoutInflater.getClass();
        Context context = layoutInflater.getContext();
        context.getClass();
        super(context);
        n5.a aVar = new n5.a(this, 1);
        this.f2060a = layoutInflater;
        c0Var.getClass();
        c0Var.f38601p0.a(aVar);
    }
}
