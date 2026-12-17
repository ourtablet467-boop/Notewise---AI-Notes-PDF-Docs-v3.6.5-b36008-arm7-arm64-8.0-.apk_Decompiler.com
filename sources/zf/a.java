package zf;

import android.os.Parcel;
import android.os.Parcelable;
import c3.lLkm.QMGcFKCmWznq;
import cg.d;
import cg.j;
import com.huawei.hms.network.ai.a0;
import dg.y;
import dg.z;
import java.util.List;
import java.util.concurrent.TimeUnit;
import ka.u;
import s1.c1;
import tf.p;
import tf.s;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new c1(29);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f47960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f47961d;

    public a(String str, u uVar) {
        this.f47961d = false;
        this.f47959b = str;
        this.f47960c = new j();
    }

    public static z[] b(List list) {
        if (list.isEmpty()) {
            return null;
        }
        z[] zVarArr = new z[list.size()];
        z zVarA = ((a) list.get(0)).a();
        boolean z5 = false;
        for (int i11 = 1; i11 < list.size(); i11++) {
            z zVarA2 = ((a) list.get(i11)).a();
            if (z5 || !((a) list.get(i11)).f47961d) {
                zVarArr[i11] = zVarA2;
            } else {
                zVarArr[0] = zVarA2;
                zVarArr[i11] = zVarA;
                z5 = true;
            }
        }
        if (!z5) {
            zVarArr[0] = zVarA;
        }
        return zVarArr;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056  */
    /* JADX WARN: Code duplicated, block: B:23:0x0090  */
    /* JADX WARN: Code duplicated, block: B:25:0x009a  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d0  */
    public static a c(String str) {
        boolean z5;
        s sVar;
        d dVar;
        d dVarB;
        double dDoubleValue;
        a aVar = new a(str.replace(a0.f11194n, ""), new u(6, false));
        tf.a aVarE = tf.a.e();
        if (aVarE.n()) {
            double dRandom = Math.random();
            synchronized (s.class) {
                try {
                    if (s.f40377a == null) {
                        s.f40377a = new s();
                    }
                    sVar = s.f40377a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            d dVarH = aVarE.h(sVar);
            if (dVarH.b()) {
                dDoubleValue = ((Double) dVarH.a()).doubleValue() / 100.0d;
                if (!tf.a.o(dDoubleValue)) {
                    dVar = aVarE.f40357a.getDouble("fpr_vc_session_sampling_rate");
                    if (dVar.b() || !tf.a.o(((Double) dVar.a()).doubleValue())) {
                        dVarB = aVarE.b(sVar);
                        if (!dVarB.b() && tf.a.o(((Double) dVarB.a()).doubleValue())) {
                            dDoubleValue = ((Double) dVarB.a()).doubleValue();
                        } else if (aVarE.f40357a.isLastFetchFailed()) {
                            dDoubleValue = 1.0E-5d;
                        } else {
                            dDoubleValue = 0.01d;
                        }
                    } else {
                        aVarE.f40359c.d("com.google.firebase.perf.SessionSamplingRate", ((Double) dVar.a()).doubleValue());
                        dDoubleValue = ((Double) dVar.a()).doubleValue();
                    }
                }
            } else {
                dVar = aVarE.f40357a.getDouble("fpr_vc_session_sampling_rate");
                if (dVar.b()) {
                    dVarB = aVarE.b(sVar);
                    if (!dVarB.b()) {
                        if (aVarE.f40357a.isLastFetchFailed()) {
                            dDoubleValue = 1.0E-5d;
                        } else {
                            dDoubleValue = 0.01d;
                        }
                    } else if (aVarE.f40357a.isLastFetchFailed()) {
                        dDoubleValue = 1.0E-5d;
                    } else {
                        dDoubleValue = 0.01d;
                    }
                } else {
                    dVarB = aVarE.b(sVar);
                    if (!dVarB.b()) {
                        if (aVarE.f40357a.isLastFetchFailed()) {
                            dDoubleValue = 1.0E-5d;
                        } else {
                            dDoubleValue = 0.01d;
                        }
                    } else if (aVarE.f40357a.isLastFetchFailed()) {
                        dDoubleValue = 1.0E-5d;
                    } else {
                        dDoubleValue = 0.01d;
                    }
                }
            }
            if (dRandom < dDoubleValue) {
                z5 = true;
            } else {
                z5 = false;
            }
        } else {
            z5 = false;
        }
        aVar.f47961d = z5;
        return aVar;
    }

    public final z a() {
        y yVarP = z.p();
        yVarP.l(this.f47959b);
        if (this.f47961d) {
            yVarP.j();
        }
        return (z) yVarP.m19build();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f47959b);
        parcel.writeByte(this.f47961d ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f47960c, 0);
    }

    public final boolean d() {
        p pVar;
        long jLongValue;
        long minutes = TimeUnit.MICROSECONDS.toMinutes(this.f47960c.b());
        tf.a aVarE = tf.a.e();
        aVarE.getClass();
        synchronized (p.class) {
            try {
                if (p.f40374a == null) {
                    p.f40374a = new p();
                }
                pVar = p.f40374a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        d dVarI = aVarE.i(pVar);
        if (!dVarI.b() || ((Long) dVarI.a()).longValue() <= 0) {
            d dVar = aVarE.f40357a.getLong("fpr_session_max_duration_min");
            if (!dVar.b() || ((Long) dVar.a()).longValue() <= 0) {
                d dVarC = aVarE.c(pVar);
                jLongValue = (!dVarC.b() || ((Long) dVarC.a()).longValue() <= 0) ? 240L : ((Long) dVarC.a()).longValue();
            } else {
                aVarE.f40359c.e(QMGcFKCmWznq.waRuLybynlYr, ((Long) dVar.a()).longValue());
                jLongValue = ((Long) dVar.a()).longValue();
            }
        } else {
            jLongValue = ((Long) dVarI.a()).longValue();
        }
        return minutes > jLongValue;
    }

    public a(Parcel parcel) {
        this.f47961d = false;
        this.f47959b = parcel.readString();
        this.f47961d = parcel.readByte() != 0;
        this.f47960c = (j) parcel.readParcelable(j.class.getClassLoader());
    }
}
