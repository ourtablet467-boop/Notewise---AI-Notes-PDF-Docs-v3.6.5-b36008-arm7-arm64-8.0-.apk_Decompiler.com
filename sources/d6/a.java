package d6;

import android.icu.text.Collator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.Scope;
import g5.o;
import g5.x;
import java.util.Comparator;
import java.util.Map;
import java.util.WeakHashMap;
import na.eg;
import v0.h0;
import v0.q0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Comparator {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ a f16563c = new a(4);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a f16564d = new a(13);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ a f16565e = new a(15);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f16566b;

    public /* synthetic */ a(int i11) {
        this.f16566b = i11;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0191  */
    /* JADX WARN: Code duplicated, block: B:126:0x019f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x014c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x018d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x019e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:? A[LOOP:6: B:58:0x00f9->B:159:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:70:0x0128  */
    /* JADX WARN: Code duplicated, block: B:74:0x0133 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:75:0x0135  */
    /* JADX WARN: Code duplicated, block: B:78:0x0144  */
    /* JADX WARN: Code duplicated, block: B:82:0x014f A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:83:0x0151  */
    /* JADX WARN: Code duplicated, block: B:86:0x0160  */
    /* JADX WARN: Code duplicated, block: B:88:0x016d  */
    public static int a(String str, String str2) {
        int iCharAt;
        Collator collator = Collator.getInstance();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            while (true) {
                if (i11 == str.length() && i12 == str2.length()) {
                    return 0;
                }
                if (i11 != str.length()) {
                    if (i12 != str2.length()) {
                        if (Character.isDigit(str.charAt(i11)) && Character.isDigit(str2.charAt(i12))) {
                            int i13 = 0;
                            while (str.charAt(i11) == '0') {
                                i13++;
                                i11++;
                                if (i11 == str.length()) {
                                    break;
                                }
                            }
                            int i14 = 0;
                            while (str2.charAt(i12) == '0') {
                                i14++;
                                i12++;
                                if (i12 == str2.length()) {
                                    break;
                                }
                            }
                            if (i11 == str.length() || !Character.isDigit(str.charAt(i11))) {
                                if (i12 == str2.length()) {
                                    continue;
                                } else if (!Character.isDigit(str2.charAt(i12))) {
                                }
                            }
                            if (i11 != str.length()) {
                                if (!Character.isDigit(str.charAt(i11))) {
                                    if (i12 != str2.length()) {
                                    }
                                }
                                if (i12 == str2.length()) {
                                    if (!Character.isDigit(str2.charAt(i12))) {
                                        iCharAt = 0;
                                        while (true) {
                                            if (iCharAt == 0) {
                                                iCharAt = str.charAt(i11) - str2.charAt(i12);
                                            }
                                            i11++;
                                            i12++;
                                            if (i11 == str.length()) {
                                                if (i11 != str.length()) {
                                                    if (iCharAt != 0) {
                                                    }
                                                } else if (i12 != str2.length()) {
                                                    if (Character.isDigit(str.charAt(i11))) {
                                                    }
                                                    if (Character.isDigit(str.charAt(i11))) {
                                                        if (!Character.isDigit(str2.charAt(i12))) {
                                                        }
                                                    }
                                                } else if (iCharAt != 0) {
                                                }
                                                return iCharAt;
                                            }
                                            if (i11 != str.length()) {
                                                if (iCharAt != 0) {
                                                }
                                            } else if (i12 != str2.length()) {
                                                if (Character.isDigit(str.charAt(i11))) {
                                                }
                                                if (Character.isDigit(str.charAt(i11))) {
                                                    if (!Character.isDigit(str2.charAt(i12))) {
                                                    }
                                                }
                                            } else if (iCharAt != 0) {
                                            }
                                            return iCharAt;
                                        }
                                    }
                                }
                            } else if (i12 != str2.length() || !Character.isDigit(str2.charAt(i12))) {
                                if (i12 == str2.length()) {
                                    if (!Character.isDigit(str2.charAt(i12))) {
                                        iCharAt = 0;
                                        while (true) {
                                            if (iCharAt == 0) {
                                                iCharAt = str.charAt(i11) - str2.charAt(i12);
                                            }
                                            i11++;
                                            i12++;
                                            if (i11 == str.length() || i12 != str2.length()) {
                                                if (i11 != str.length()) {
                                                    if (i12 != str2.length()) {
                                                        if (Character.isDigit(str.charAt(i11)) && !Character.isDigit(str2.charAt(i12))) {
                                                            if (iCharAt == 0) {
                                                                break;
                                                            }
                                                        } else if (Character.isDigit(str.charAt(i11))) {
                                                            if (!Character.isDigit(str2.charAt(i12))) {
                                                            }
                                                        }
                                                    } else if (iCharAt != 0 || Character.isDigit(str.charAt(i11))) {
                                                    }
                                                } else if (iCharAt != 0 || Character.isDigit(str2.charAt(i12))) {
                                                }
                                            } else if (iCharAt == 0) {
                                                return i13 - i14;
                                            }
                                            return iCharAt;
                                        }
                                    }
                                }
                            }
                        } else {
                            int i15 = i11;
                            do {
                                i15++;
                                if (i15 >= str.length()) {
                                    break;
                                }
                            } while (!Character.isDigit(str.charAt(i15)));
                            int i16 = i12;
                            do {
                                i16++;
                                if (i16 >= str2.length()) {
                                    break;
                                }
                            } while (!Character.isDigit(str2.charAt(i16)));
                            int iCompare = collator.compare(str.substring(i11, i15), str2.substring(i12, i16));
                            if (iCompare != 0) {
                                return iCompare;
                            }
                            i11 = i15;
                            i12 = i16;
                        }
                    }
                    return 1;
                }
                return -1;
            }
        }
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i11 = 1;
        switch (this.f16566b) {
            case 0:
                return ((int[]) obj)[0] - ((int[]) obj2)[0];
            case 1:
                WeakHashMap weakHashMap = q0.f41885a;
                float fG = h0.g((View) obj);
                float fG2 = h0.g((View) obj2);
                if (fG > fG2) {
                    return -1;
                }
                return fG < fG2 ? 1 : 0;
            case 2:
                return ((o) obj).f20126a - ((o) obj2).f20126a;
            case 3:
                x xVar = (x) obj;
                x xVar2 = (x) obj2;
                RecyclerView recyclerView = xVar.f20251d;
                if ((recyclerView == null) == (xVar2.f20251d == null)) {
                    boolean z5 = xVar.f20248a;
                    if (z5 == xVar2.f20248a) {
                        int i12 = xVar2.f20249b - xVar.f20249b;
                        if (i12 != 0) {
                            return i12;
                        }
                        int i13 = xVar.f20250c - xVar2.f20250c;
                        if (i13 != 0) {
                            return i13;
                        }
                        i11 = 0;
                    } else if (z5) {
                    }
                    return i11;
                }
                if (recyclerView == null) {
                    return 1;
                }
                return -1;
            case 4:
                return ((Scope) obj).f4647c.compareTo(((Scope) obj2).f4647c);
            case 5:
                return ((Scope) obj).f4647c.compareTo(((Scope) obj2).f4647c);
            case 6:
                return eg.a((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 7:
                return eg.a((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 8:
                return eg.a(((m5.g) obj).f28473a, ((m5.g) obj2).f28473a);
            case 9:
                return eg.a(((m5.i) obj).f28485a, ((m5.i) obj2).f28485a);
            case 10:
                return eg.a(((m60.j) obj).f28526a, ((m60.j) obj2).f28526a);
            case 11:
                return ((Integer) ((Map.Entry) obj).getValue()).compareTo((Integer) ((Map.Entry) obj2).getValue());
            case 12:
                return a((String) obj, (String) obj2);
            case 13:
                n9.d dVar = (n9.d) obj2;
                n9.d dVar2 = (n9.d) obj;
                return !dVar2.f29942b.equals(dVar.f29942b) ? dVar2.f29942b.compareTo(dVar.f29942b) : Long.compare(dVar2.g(), dVar.g());
            case 14:
                return ((View) obj).getTop() - ((View) obj2).getTop();
            case 15:
                return Long.compare(((Long) obj).longValue(), ((Long) obj2).longValue());
            case 16:
                yr.n nVar = (yr.n) obj;
                yr.n nVar2 = (yr.n) obj2;
                int i14 = nVar.f47031e;
                int i15 = nVar2.f47031e;
                return i14 == i15 ? nVar.f47029c.compareTo(nVar2.f47029c) : Integer.compare(i14, i15);
            default:
                return ((z.e) obj).f47318c - ((z.e) obj2).f47318c;
        }
    }
}
