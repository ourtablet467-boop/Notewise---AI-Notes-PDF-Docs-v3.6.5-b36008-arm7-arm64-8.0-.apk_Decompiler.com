package ma;

import com.google.android.gms.internal.mlkit_vision_digital_ink_common.zzcq;
import java.sql.Date;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g2 extends g0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i1 f28745c = new i1(4);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i1 f28746d = new i1(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SimpleDateFormat f28748b;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public g2(int i11) {
        this.f28747a = i11;
        switch (i11) {
            case 1:
                this.f28748b = new SimpleDateFormat("hh:mm:ss a");
                break;
            default:
                this.f28748b = new SimpleDateFormat("MMM d, yyyy");
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 5 */
    @Override // ma.g0
    public final Object a(k2 k2Var) {
        Date date;
        Time time;
        switch (this.f28747a) {
            case 0:
                if (k2Var.b1() == 9) {
                    k2Var.X0();
                    return null;
                }
                String strS0 = k2Var.S0();
                synchronized (this) {
                    SimpleDateFormat simpleDateFormat = this.f28748b;
                    TimeZone timeZone = simpleDateFormat.getTimeZone();
                    try {
                        try {
                            date = new Date(simpleDateFormat.parse(strS0).getTime());
                            this.f28748b.setTimeZone(timeZone);
                        } catch (ParseException e10) {
                            throw new zzcq("Failed parsing '" + strS0 + "' as SQL Date; at path " + k2Var.g1(true), e10);
                        }
                    } catch (Throwable th2) {
                        this.f28748b.setTimeZone(timeZone);
                        throw th2;
                    }
                }
                return date;
            default:
                if (k2Var.b1() == 9) {
                    k2Var.X0();
                    return null;
                }
                String strS1 = k2Var.S0();
                synchronized (this) {
                    SimpleDateFormat simpleDateFormat2 = this.f28748b;
                    TimeZone timeZone2 = simpleDateFormat2.getTimeZone();
                    try {
                        try {
                            time = new Time(simpleDateFormat2.parse(strS1).getTime());
                            this.f28748b.setTimeZone(timeZone2);
                        } catch (ParseException e11) {
                            throw new zzcq("Failed parsing '" + strS1 + "' as SQL Time; at path " + k2Var.g1(true), e11);
                        }
                    } catch (Throwable th3) {
                        this.f28748b.setTimeZone(timeZone2);
                        throw th3;
                    }
                }
                return time;
        }
    }
}
