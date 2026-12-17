package g5;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.support.api.push.emHT.IXayQIX;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s1 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final List f20179t = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f20180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WeakReference f20181b;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f20189j;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public RecyclerView f20196r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public u0 f20197s;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f20182c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20183d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f20184e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20185f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20186g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public s1 f20187h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s1 f20188i = null;
    public ArrayList k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public List f20190l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f20191m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public k1 f20192n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f20193o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f20194p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f20195q = -1;

    public s1(View view) {
        if (view == null) {
            throw new IllegalArgumentException("itemView may not be null");
        }
        this.f20180a = view;
    }

    public final void a(int i11) {
        this.f20189j = i11 | this.f20189j;
    }

    public final int b() {
        RecyclerView recyclerView = this.f20196r;
        if (recyclerView == null) {
            return -1;
        }
        return recyclerView.K(this);
    }

    public final int c() {
        RecyclerView recyclerView;
        u0 adapter;
        int iK;
        if (this.f20197s == null || (recyclerView = this.f20196r) == null || (adapter = recyclerView.getAdapter()) == null || (iK = this.f20196r.K(this)) == -1 || this.f20197s != adapter) {
            return -1;
        }
        return iK;
    }

    public final int d() {
        int i11 = this.f20186g;
        return i11 == -1 ? this.f20182c : i11;
    }

    public final List e() {
        ArrayList arrayList;
        return ((this.f20189j & 1024) != 0 || (arrayList = this.k) == null || arrayList.size() == 0) ? f20179t : this.f20190l;
    }

    public final boolean f() {
        View view = this.f20180a;
        return (view.getParent() == null || view.getParent() == this.f20196r) ? false : true;
    }

    public final boolean g() {
        return (this.f20189j & 1) != 0;
    }

    public final boolean h() {
        return (this.f20189j & 4) != 0;
    }

    public final boolean i() {
        if ((this.f20189j & 16) != 0) {
            return false;
        }
        WeakHashMap weakHashMap = v0.q0.f41885a;
        return !this.f20180a.hasTransientState();
    }

    public final boolean j() {
        return (this.f20189j & 8) != 0;
    }

    public final boolean k() {
        return this.f20192n != null;
    }

    public final boolean l() {
        return (this.f20189j & 256) != 0;
    }

    public final boolean m() {
        return (this.f20189j & 2) != 0;
    }

    public final void n(int i11, boolean z5) {
        if (this.f20183d == -1) {
            this.f20183d = this.f20182c;
        }
        if (this.f20186g == -1) {
            this.f20186g = this.f20182c;
        }
        if (z5) {
            this.f20186g += i11;
        }
        this.f20182c += i11;
        View view = this.f20180a;
        if (view.getLayoutParams() != null) {
            ((d1) view.getLayoutParams()).f19973d = true;
        }
    }

    public final void o() {
        if (RecyclerView.f1209b1 && l()) {
            throw new IllegalStateException("Attempting to reset temp-detached ViewHolder: " + this + ". ViewHolders should be fully detached before resetting.");
        }
        this.f20189j = 0;
        this.f20182c = -1;
        this.f20183d = -1;
        this.f20184e = -1L;
        this.f20186g = -1;
        this.f20191m = 0;
        this.f20187h = null;
        this.f20188i = null;
        ArrayList arrayList = this.k;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f20189j &= -1025;
        this.f20194p = 0;
        this.f20195q = -1;
        RecyclerView.l(this);
    }

    public final void p(boolean z5) {
        int i11 = this.f20191m;
        int i12 = z5 ? i11 - 1 : i11 + 1;
        this.f20191m = i12;
        if (i12 < 0) {
            this.f20191m = 0;
            if (RecyclerView.f1209b1) {
                throw new RuntimeException("isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
            }
            toString();
        } else if (!z5 && i12 == 1) {
            this.f20189j |= 16;
        } else if (z5 && i12 == 0) {
            this.f20189j &= -17;
        }
        if (RecyclerView.f1210c1) {
            toString();
        }
    }

    public final boolean q() {
        return (this.f20189j & 128) != 0;
    }

    public final boolean r() {
        return (this.f20189j & 32) != 0;
    }

    public final String toString() {
        String simpleName;
        String str;
        if (getClass().isAnonymousClass()) {
            simpleName = "ViewHolder";
        } else {
            simpleName = getClass().getSimpleName();
        }
        StringBuilder sbD = z.d.d(simpleName, "{");
        sbD.append(Integer.toHexString(hashCode()));
        sbD.append(" position=");
        sbD.append(this.f20182c);
        sbD.append(" id=");
        sbD.append(this.f20184e);
        sbD.append(", oldPos=");
        sbD.append(this.f20183d);
        sbD.append(", pLpos:");
        sbD.append(this.f20186g);
        StringBuilder sb2 = new StringBuilder(sbD.toString());
        if (k()) {
            sb2.append(" scrap ");
            if (this.f20193o) {
                str = "[changeScrap]";
            } else {
                str = "[attachedScrap]";
            }
            sb2.append(str);
        }
        if (h()) {
            sb2.append(" invalid");
        }
        if (!g()) {
            sb2.append(" unbound");
        }
        if ((this.f20189j & 2) != 0) {
            sb2.append(" update");
        }
        if (j()) {
            sb2.append(" removed");
        }
        if (q()) {
            sb2.append(" ignored");
        }
        if (l()) {
            sb2.append(" tmpDetached");
        }
        if (!i()) {
            sb2.append(" not recyclable(" + this.f20191m + ")");
        }
        if ((this.f20189j & 512) != 0 || h()) {
            sb2.append(" undefined adapter position");
        }
        if (this.f20180a.getParent() == null) {
            sb2.append(IXayQIX.rxjRsMgYWnlE);
        }
        sb2.append("}");
        return sb2.toString();
    }
}
