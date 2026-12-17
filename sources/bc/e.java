package bc;

import android.view.View;
import com.google.android.material.search.SearchView;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2618b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SearchView f2619c;

    public /* synthetic */ e(SearchView searchView, int i11) {
        this.f2618b = i11;
        this.f2619c = searchView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i11 = this.f2618b;
        SearchView searchView = this.f2619c;
        switch (i11) {
            case 0:
                searchView.f9072l.setText("");
                searchView.j();
                break;
            case 1:
                int i12 = SearchView.F;
                searchView.l();
                break;
            default:
                int i13 = SearchView.F;
                searchView.g();
                break;
        }
    }
}
