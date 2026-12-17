package xb;

import android.view.MenuItem;
import android.view.SubMenu;
import java.util.ArrayList;
import n2.q;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o.k f45154a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f45156c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f45157d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f45158e = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f45155b = new ArrayList();

    public g(o.k kVar) {
        this.f45154a = kVar;
        b();
    }

    public final MenuItem a(int i11) {
        return (MenuItem) this.f45155b.get(i11);
    }

    public final void b() {
        ArrayList arrayList = this.f45155b;
        arrayList.clear();
        this.f45156c = 0;
        this.f45157d = 0;
        this.f45158e = 0;
        int i11 = 0;
        while (true) {
            o.k kVar = this.f45154a;
            if (i11 >= kVar.f31178g.size()) {
                break;
            }
            MenuItem item = kVar.getItem(i11);
            if (item.hasSubMenu()) {
                if (!arrayList.isEmpty() && !(q.f(1, arrayList) instanceof a) && item.isVisible()) {
                    arrayList.add(new a());
                }
                arrayList.add(item);
                SubMenu subMenu = item.getSubMenu();
                for (int i12 = 0; i12 < subMenu.size(); i12++) {
                    MenuItem item2 = subMenu.getItem(i12);
                    if (!item.isVisible()) {
                        item2.setVisible(false);
                    }
                    arrayList.add(item2);
                    this.f45156c++;
                    if (item2.isVisible()) {
                        this.f45157d++;
                    }
                }
                arrayList.add(new a());
            } else {
                arrayList.add(item);
                this.f45156c++;
                if (item.isVisible()) {
                    this.f45157d++;
                    this.f45158e++;
                }
            }
            i11++;
        }
        if (!arrayList.isEmpty() && (q.f(1, arrayList) instanceof a)) {
            arrayList.remove(arrayList.size() - 1);
        }
    }
}
