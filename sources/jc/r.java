package jc;

import android.view.View;
import android.widget.AdapterView;
import p.j0;
import p.m0;
import p.z1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f25069c;

    public /* synthetic */ r(Object obj, int i11) {
        this.f25068b = i11;
        this.f25069c = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
        Object item;
        switch (this.f25068b) {
            case 0:
                t tVar = (t) this.f25069c;
                z1 z1Var = tVar.f25073f;
                if (i11 < 0) {
                    item = !z1Var.A.isShowing() ? null : z1Var.f34032d.getSelectedItem();
                } else {
                    item = tVar.getAdapter().getItem(i11);
                }
                tVar.setText(tVar.convertSelectionToString(item), false);
                AdapterView.OnItemClickListener onItemClickListener = tVar.getOnItemClickListener();
                if (onItemClickListener != null) {
                    if (view == null || i11 < 0) {
                        view = !z1Var.A.isShowing() ? null : z1Var.f34032d.getSelectedView();
                        i11 = !z1Var.A.isShowing() ? -1 : z1Var.f34032d.getSelectedItemPosition();
                        j11 = !z1Var.A.isShowing() ? Long.MIN_VALUE : z1Var.f34032d.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(z1Var.f34032d, view, i11, j11);
                }
                z1Var.dismiss();
                break;
            default:
                j0 j0Var = (j0) this.f25069c;
                m0 m0Var = j0Var.H;
                m0Var.setSelection(i11);
                if (m0Var.getOnItemClickListener() != null) {
                    m0Var.performItemClick(view, i11, j0Var.E.getItemId(i11));
                }
                j0Var.dismiss();
                break;
        }
    }
}
