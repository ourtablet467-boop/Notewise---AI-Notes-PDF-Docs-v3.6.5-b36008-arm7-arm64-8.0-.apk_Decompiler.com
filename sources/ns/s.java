package ns;

import java.util.ArrayList;
import java.util.HashMap;
import uc.f1;
import uc.w3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f30977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f30978b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f30979c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f30980d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f30981e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f1 f30982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f30983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f30984h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ t f30985i;

    public s(t tVar, String str) {
        this.f30985i = tVar;
        int i11 = f1.f41183c;
        this.f30982f = w3.f41348e;
        this.f30983g = 0;
        this.f30984h = false;
        this.f30977a = str;
    }

    public final void a() {
        if (this.f30984h) {
            return;
        }
        t tVar = this.f30985i;
        if (this.f30977a.equals(tVar.J().v())) {
            tVar.f30989b.execute(new q(this, 0));
        }
    }
}
