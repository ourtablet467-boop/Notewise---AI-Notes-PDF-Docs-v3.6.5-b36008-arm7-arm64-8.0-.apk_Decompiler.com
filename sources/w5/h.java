package w5;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f43876a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f43877b;

    public h(View view, ArrayList arrayList) {
        this.f43876a = view;
        this.f43877b = arrayList;
    }

    @Override // w5.s
    public final void a() {
    }

    @Override // w5.s
    public final void c(u uVar) {
        uVar.E(this);
        uVar.a(this);
    }

    @Override // w5.s
    public final void d(u uVar) {
        uVar.E(this);
        this.f43876a.setVisibility(8);
        ArrayList arrayList = this.f43877b;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            ((View) arrayList.get(i11)).setVisibility(0);
        }
    }

    @Override // w5.s
    public final void e() {
    }

    @Override // w5.s
    public final void f(u uVar) {
    }
}
