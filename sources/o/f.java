package o;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.yygg.note.app.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31158a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f31159b;

    public f(g gVar) {
        this.f31159b = gVar;
        a();
    }

    public final void a() {
        k kVar = this.f31159b.f31162d;
        m mVar = kVar.f31193w;
        if (mVar != null) {
            kVar.i();
            ArrayList arrayList = kVar.k;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (((m) arrayList.get(i11)) == mVar) {
                    this.f31158a = i11;
                    return;
                }
            }
        }
        this.f31158a = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final m getItem(int i11) {
        g gVar = this.f31159b;
        k kVar = gVar.f31162d;
        kVar.i();
        ArrayList arrayList = kVar.k;
        gVar.getClass();
        int i12 = this.f31158a;
        if (i12 >= 0 && i11 >= i12) {
            i11++;
        }
        return (m) arrayList.get(i11);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        g gVar = this.f31159b;
        k kVar = gVar.f31162d;
        kVar.i();
        int size = kVar.k.size();
        gVar.getClass();
        return this.f31158a < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i11) {
        return i11;
    }

    @Override // android.widget.Adapter
    public final View getView(int i11, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f31159b.f31161c.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((x) view).a(getItem(i11));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
