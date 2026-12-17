package ic;

import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j extends d6.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f23330a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f23332c = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f23331b = 0;

    public j(TabLayout tabLayout) {
        this.f23330a = new WeakReference(tabLayout);
    }

    @Override // d6.j
    public final void a(int i11) {
        this.f23331b = this.f23332c;
        this.f23332c = i11;
        TabLayout tabLayout = (TabLayout) this.f23330a.get();
        if (tabLayout != null) {
            tabLayout.f9133p0 = this.f23332c;
        }
    }

    @Override // d6.j
    public final void b(int i11, float f10, int i12) {
        TabLayout tabLayout = (TabLayout) this.f23330a.get();
        if (tabLayout != null) {
            int i13 = this.f23332c;
            boolean z5 = true;
            if (i13 == 2 && this.f23331b != 1) {
                z5 = false;
            }
            if (i13 == 2 && this.f23331b == 0) {
                z5 = false;
            }
            tabLayout.h(i11, f10, z5, z5, false);
        }
    }

    @Override // d6.j
    public final void c(int i11) {
        TabLayout tabLayout = (TabLayout) this.f23330a.get();
        if (tabLayout != null && tabLayout.getSelectedTabPosition() != i11 && i11 < tabLayout.getTabCount()) {
            int i12 = this.f23332c;
            tabLayout.g((i11 < 0 || i11 >= tabLayout.getTabCount()) ? null : (f) tabLayout.f9116c.get(i11), i12 == 0 || (i12 == 2 && this.f23331b == 0));
        }
    }
}
