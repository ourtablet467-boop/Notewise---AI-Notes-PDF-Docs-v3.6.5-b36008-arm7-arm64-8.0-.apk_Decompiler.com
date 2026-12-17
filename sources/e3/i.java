package e3;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import b3.m1;
import com.huawei.hms.mlsdk.productvisionsearch.cloud.MLRemoteProductVisionSearchAnalyzerSetting;
import java.util.Map;
import java.util.Objects;
import k2.x0;
import k2.y0;
import n2.d0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i extends y0 {
    public static final i G = new i(new h());
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final boolean D;
    public final SparseArray E;
    public final SparseBooleanArray F;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f17647x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final boolean f17648y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f17649z;

    static {
        k2.a.b0(1000, 1001, 1002, 1003, MLRemoteProductVisionSearchAnalyzerSetting.REGION_DR_EUROPE);
        k2.a.b0(1005, 1006, 1007, 1008, 1009);
        k2.a.b0(1010, 1011, 1012, 1013, 1014);
        d0.F(1015);
        d0.F(1016);
        d0.F(1017);
        d0.F(1018);
    }

    public i(h hVar) {
        super(hVar);
        this.f17647x = hVar.f17644x;
        this.f17648y = hVar.f17645y;
        this.f17649z = hVar.f17646z;
        this.A = hVar.A;
        this.B = hVar.B;
        this.C = hVar.C;
        this.D = hVar.D;
        this.E = hVar.E;
        this.F = hVar.F;
    }

    @Override // k2.y0
    public final x0 a() {
        return new h(this);
    }

    @Override // k2.y0
    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && i.class == obj.getClass()) {
                i iVar = (i) obj;
                if (!super.equals(iVar) || this.f17647x != iVar.f17647x || this.f17648y != iVar.f17648y || this.f17649z != iVar.f17649z || this.A != iVar.A || this.B != iVar.B || this.C != iVar.C || this.D != iVar.D) {
                    break;
                }
                SparseBooleanArray sparseBooleanArray = iVar.F;
                SparseBooleanArray sparseBooleanArray2 = this.F;
                int size = sparseBooleanArray2.size();
                if (sparseBooleanArray.size() == size) {
                    int i11 = 0;
                    while (true) {
                        if (i11 >= size) {
                            SparseArray sparseArray = iVar.E;
                            SparseArray sparseArray2 = this.E;
                            int size2 = sparseArray2.size();
                            if (sparseArray.size() == size2) {
                                for (int i12 = 0; i12 < size2; i12++) {
                                    int iIndexOfKey = sparseArray.indexOfKey(sparseArray2.keyAt(i12));
                                    if (iIndexOfKey >= 0) {
                                        Map map = (Map) sparseArray2.valueAt(i12);
                                        Map map2 = (Map) sparseArray.valueAt(iIndexOfKey);
                                        if (map2.size() != map.size()) {
                                            break;
                                        }
                                        for (Map.Entry entry : map.entrySet()) {
                                            m1 m1Var = (m1) entry.getKey();
                                            if (map2.containsKey(m1Var)) {
                                                if (!Objects.equals(entry.getValue(), map2.get(m1Var))) {
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    break;
                                    break;
                                }
                            }
                            break;
                        }
                        if (sparseBooleanArray.indexOfKey(sparseBooleanArray2.keyAt(i11)) < 0) {
                            break;
                        }
                        i11++;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // k2.y0
    public final int hashCode() {
        return (((((((((((((((super.hashCode() + 31) * 31) + (this.f17647x ? 1 : 0)) * 961) + (this.f17648y ? 1 : 0)) * 961) + (this.f17649z ? 1 : 0)) * 28629151) + (this.A ? 1 : 0)) * 31) + (this.B ? 1 : 0)) * 31) + (this.C ? 1 : 0)) * 961) + (this.D ? 1 : 0)) * 31;
    }
}
