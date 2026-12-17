package na;

import android.content.Context;
import com.yygg.note.app.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class vd {
    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static String a(Context context, cy.ya yaVar, Date date, boolean z5) {
        String str;
        int iOrdinal = yaVar.ordinal();
        if (iOrdinal == 0) {
            str = "yyyy-MM-dd";
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    str = "MM-dd-yyyy";
                } else if (iOrdinal == 4) {
                    str = "dd-MM-yyyy";
                } else if (iOrdinal != 5) {
                    throw new IncompatibleClassChangeError();
                }
            }
            str = "yyyy-MM-dd";
        } else {
            str = "";
        }
        String string = context.getString(z5 ? R.string.scan : R.string.untitled);
        if (str.isEmpty()) {
            return string;
        }
        if (date == null) {
            date = new Date();
        }
        Locale.getDefault();
        return xt.c.d(string, " ", new SimpleDateFormat(str, Locale.getDefault()).format(date));
    }
}
