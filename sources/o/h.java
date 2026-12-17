package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f31166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f31167b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f31168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f31169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LayoutInflater f31170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f31171f;

    public h(k kVar, LayoutInflater layoutInflater, boolean z5, int i11) {
        this.f31169d = z5;
        this.f31170e = layoutInflater;
        this.f31166a = kVar;
        this.f31171f = i11;
        a();
    }

    public final void a() {
        k kVar = this.f31166a;
        m mVar = kVar.f31193w;
        if (mVar != null) {
            kVar.i();
            ArrayList arrayList = kVar.k;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (((m) arrayList.get(i11)) == mVar) {
                    this.f31167b = i11;
                    return;
                }
            }
        }
        this.f31167b = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final m getItem(int i11) {
        ArrayList arrayListL;
        boolean z5 = this.f31169d;
        k kVar = this.f31166a;
        if (z5) {
            kVar.i();
            arrayListL = kVar.k;
        } else {
            arrayListL = kVar.l();
        }
        int i12 = this.f31167b;
        if (i12 >= 0 && i11 >= i12) {
            i11++;
        }
        return (m) arrayListL.get(i11);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListL;
        boolean z5 = this.f31169d;
        k kVar = this.f31166a;
        if (z5) {
            kVar.i();
            arrayListL = kVar.k;
        } else {
            arrayListL = kVar.l();
        }
        return this.f31167b < 0 ? arrayListL.size() : arrayListL.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i11) {
        return i11;
    }

    @Override // android.widget.Adapter
    public final View getView(int i11, View view, ViewGroup viewGroup) {
        boolean z5 = false;
        if (view == null) {
            view = this.f31170e.inflate(this.f31171f, viewGroup, false);
        }
        int i12 = getItem(i11).f31200c;
        int i13 = i11 - 1;
        int i14 = i13 >= 0 ? getItem(i13).f31200c : i12;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f31166a.m() && i12 != i14) {
            z5 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z5);
        x xVar = (x) view;
        if (this.f31168c) {
            listMenuItemView.setForceShowIcon(true);
        }
        xVar.a(getItem(i11));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
