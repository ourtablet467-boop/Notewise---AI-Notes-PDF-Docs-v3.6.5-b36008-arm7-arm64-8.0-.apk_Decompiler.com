package y5;

import android.os.Parcel;
import android.util.SparseIntArray;
import w.e;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseIntArray f45943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Parcel f45944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f45945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f45946g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f45947h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f45948i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f45949j;
    public int k;

    public b(Parcel parcel) {
        this(parcel, parcel.dataPosition(), parcel.dataSize(), "", new e(0), new e(0), new e(0));
    }

    @Override // y5.a
    public final b a() {
        Parcel parcel = this.f45944e;
        int iDataPosition = parcel.dataPosition();
        int i11 = this.f45949j;
        if (i11 == this.f45945f) {
            i11 = this.f45946g;
        }
        return new b(parcel, iDataPosition, i11, a2.b.k(new StringBuilder(), this.f45947h, "  "), this.f45940a, this.f45941b, this.f45942c);
    }

    @Override // y5.a
    public final boolean e(int i11) {
        while (this.f45949j < this.f45946g) {
            int i12 = this.k;
            if (i12 != i11) {
                if (String.valueOf(i12).compareTo(String.valueOf(i11)) <= 0) {
                    int i13 = this.f45949j;
                    Parcel parcel = this.f45944e;
                    parcel.setDataPosition(i13);
                    int i14 = parcel.readInt();
                    this.k = parcel.readInt();
                    this.f45949j += i14;
                }
            }
        }
        return this.k == i11;
    }

    @Override // y5.a
    public final void i(int i11) {
        int i12 = this.f45948i;
        SparseIntArray sparseIntArray = this.f45943d;
        Parcel parcel = this.f45944e;
        if (i12 >= 0) {
            int i13 = sparseIntArray.get(i12);
            int iDataPosition = parcel.dataPosition();
            parcel.setDataPosition(i13);
            parcel.writeInt(iDataPosition - i13);
            parcel.setDataPosition(iDataPosition);
        }
        this.f45948i = i11;
        sparseIntArray.put(i11, parcel.dataPosition());
        parcel.writeInt(0);
        parcel.writeInt(i11);
    }

    public b(Parcel parcel, int i11, int i12, String str, e eVar, e eVar2, e eVar3) {
        super(eVar, eVar2, eVar3);
        this.f45943d = new SparseIntArray();
        this.f45948i = -1;
        this.k = -1;
        this.f45944e = parcel;
        this.f45945f = i11;
        this.f45946g = i12;
        this.f45949j = i11;
        this.f45947h = str;
    }
}
