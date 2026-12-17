package s1;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable {
    public static final Parcelable.Creator<b> CREATOR = new n9.r(26);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f38566b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f38567c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int[] f38568d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f38569e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f38570f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f38571g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f38572h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f38573i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CharSequence f38574j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CharSequence f38575l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayList f38576m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ArrayList f38577n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f38578o;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public b(a aVar) {
        int size = aVar.f38546c.size();
        this.f38566b = new int[size * 6];
        if (!aVar.f38552i) {
            throw new IllegalStateException("Not on back stack");
        }
        this.f38567c = new ArrayList(size);
        this.f38568d = new int[size];
        this.f38569e = new int[size];
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            f1 f1Var = (f1) aVar.f38546c.get(i12);
            int i13 = i11 + 1;
            this.f38566b[i11] = f1Var.f38658a;
            ArrayList arrayList = this.f38567c;
            c0 c0Var = f1Var.f38659b;
            arrayList.add(c0Var != null ? c0Var.f38587f : null);
            int[] iArr = this.f38566b;
            iArr[i13] = f1Var.f38660c ? 1 : 0;
            iArr[i11 + 2] = f1Var.f38661d;
            iArr[i11 + 3] = f1Var.f38662e;
            int i14 = i11 + 5;
            iArr[i11 + 4] = f1Var.f38663f;
            i11 += 6;
            iArr[i14] = f1Var.f38664g;
            this.f38568d[i12] = f1Var.f38665h.ordinal();
            this.f38569e[i12] = f1Var.f38666i.ordinal();
        }
        this.f38570f = aVar.f38551h;
        this.f38571g = aVar.k;
        this.f38572h = aVar.f38564v;
        this.f38573i = aVar.f38554l;
        this.f38574j = aVar.f38555m;
        this.k = aVar.f38556n;
        this.f38575l = aVar.f38557o;
        this.f38576m = aVar.f38558p;
        this.f38577n = aVar.f38559q;
        this.f38578o = aVar.f38560r;
    }

    public final void a(a aVar) {
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int[] iArr = this.f38566b;
            boolean z5 = true;
            if (i11 >= iArr.length) {
                aVar.f38551h = this.f38570f;
                aVar.k = this.f38571g;
                aVar.f38552i = true;
                aVar.f38554l = this.f38573i;
                aVar.f38555m = this.f38574j;
                aVar.f38556n = this.k;
                aVar.f38557o = this.f38575l;
                aVar.f38558p = this.f38576m;
                aVar.f38559q = this.f38577n;
                aVar.f38560r = this.f38578o;
                return;
            }
            f1 f1Var = new f1();
            int i13 = i11 + 1;
            f1Var.f38658a = iArr[i11];
            if (w0.K(2)) {
                Objects.toString(aVar);
                int i14 = iArr[i13];
            }
            f1Var.f38665h = androidx.lifecycle.o.values()[this.f38568d[i12]];
            f1Var.f38666i = androidx.lifecycle.o.values()[this.f38569e[i12]];
            int i15 = i11 + 2;
            if (iArr[i13] == 0) {
                z5 = false;
            }
            f1Var.f38660c = z5;
            int i16 = iArr[i15];
            f1Var.f38661d = i16;
            int i17 = iArr[i11 + 3];
            f1Var.f38662e = i17;
            int i18 = i11 + 5;
            int i19 = iArr[i11 + 4];
            f1Var.f38663f = i19;
            i11 += 6;
            int i21 = iArr[i18];
            f1Var.f38664g = i21;
            aVar.f38547d = i16;
            aVar.f38548e = i17;
            aVar.f38549f = i19;
            aVar.f38550g = i21;
            aVar.b(f1Var);
            i12++;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeIntArray(this.f38566b);
        parcel.writeStringList(this.f38567c);
        parcel.writeIntArray(this.f38568d);
        parcel.writeIntArray(this.f38569e);
        parcel.writeInt(this.f38570f);
        parcel.writeString(this.f38571g);
        parcel.writeInt(this.f38572h);
        parcel.writeInt(this.f38573i);
        TextUtils.writeToParcel(this.f38574j, parcel, 0);
        parcel.writeInt(this.k);
        TextUtils.writeToParcel(this.f38575l, parcel, 0);
        parcel.writeStringList(this.f38576m);
        parcel.writeStringList(this.f38577n);
        parcel.writeInt(this.f38578o ? 1 : 0);
    }

    public b(Parcel parcel) {
        this.f38566b = parcel.createIntArray();
        this.f38567c = parcel.createStringArrayList();
        this.f38568d = parcel.createIntArray();
        this.f38569e = parcel.createIntArray();
        this.f38570f = parcel.readInt();
        this.f38571g = parcel.readString();
        this.f38572h = parcel.readInt();
        this.f38573i = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.f38574j = (CharSequence) creator.createFromParcel(parcel);
        this.k = parcel.readInt();
        this.f38575l = (CharSequence) creator.createFromParcel(parcel);
        this.f38576m = parcel.createStringArrayList();
        this.f38577n = parcel.createStringArrayList();
        this.f38578o = parcel.readInt() != 0;
    }
}
