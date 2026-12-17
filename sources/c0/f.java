package c0;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class f implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f3852d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3854f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3855g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public o f3849a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f3850b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3851c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3853e = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3856h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f3857i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3858j = false;
    public final ArrayList k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f3859l = new ArrayList();

    public f(o oVar) {
        this.f3852d = oVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009e  */
    @Override // c0.d
    public final void a(d dVar) {
        o oVar;
        ArrayList arrayList = this.f3859l;
        int size = arrayList.size();
        int i11 = 0;
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList.get(i12);
            i12++;
            if (!((f) obj).f3858j) {
                return;
            }
        }
        this.f3851c = true;
        o oVar2 = this.f3849a;
        if (oVar2 != null) {
            oVar2.a(this);
        }
        if (this.f3850b) {
            this.f3852d.a(this);
            return;
        }
        int size2 = arrayList.size();
        f fVar = null;
        int i13 = 0;
        while (i13 < size2) {
            Object obj2 = arrayList.get(i13);
            i13++;
            f fVar2 = (f) obj2;
            if (!(fVar2 instanceof g)) {
                i11++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i11 == 1 && fVar.f3858j) {
            g gVar = this.f3857i;
            if (gVar != null) {
                if (gVar.f3858j) {
                    this.f3854f = this.f3856h * gVar.f3855g;
                }
            }
            d(fVar.f3855g + this.f3854f);
            oVar = this.f3849a;
            if (oVar != null) {
                oVar.a(this);
            }
        } else {
            oVar = this.f3849a;
            if (oVar != null) {
                oVar.a(this);
            }
        }
    }

    public final void b(o oVar) {
        this.k.add(oVar);
        if (this.f3858j) {
            oVar.a(oVar);
        }
    }

    public final void c() {
        this.f3859l.clear();
        this.k.clear();
        this.f3858j = false;
        this.f3855g = 0;
        this.f3851c = false;
        this.f3850b = false;
    }

    public void d(int i11) {
        if (this.f3858j) {
            return;
        }
        this.f3858j = true;
        this.f3855g = i11;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i12 = 0;
        while (i12 < size) {
            Object obj = arrayList.get(i12);
            i12++;
            d dVar = (d) obj;
            dVar.a(dVar);
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f3852d.f3872b.f1981h0);
        sb2.append(":");
        switch (this.f3853e) {
            case 1:
                str = GrsBaseInfo.CountryCodeSource.UNKNOWN;
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case 5:
                str = "RIGHT";
                break;
            case 6:
                str = "TOP";
                break;
            case 7:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb2.append(str);
        sb2.append("(");
        sb2.append(this.f3858j ? Integer.valueOf(this.f3855g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f3859l.size());
        sb2.append(":d=");
        sb2.append(this.k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
