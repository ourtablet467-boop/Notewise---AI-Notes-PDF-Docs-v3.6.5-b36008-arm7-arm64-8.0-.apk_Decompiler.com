package j;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f24207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f24208c;

    public a(b bVar, d dVar) {
        this.f24208c = bVar;
        this.f24207b = dVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
        b bVar = this.f24208c;
        DialogInterface.OnClickListener onClickListener = bVar.f24221n;
        d dVar = this.f24207b;
        onClickListener.onClick(dVar.f24238b, i11);
        if (!bVar.f24223p) {
            dVar.f24238b.dismiss();
        }
    }
}
