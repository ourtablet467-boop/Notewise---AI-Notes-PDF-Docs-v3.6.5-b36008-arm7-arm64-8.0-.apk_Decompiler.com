package oa;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.util.Range;
import android.widget.TextView;
import java.util.function.Consumer;
import oa.c1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class c1 {
    public static void a(Spannable spannable, int i11, int i12, int i13, int i14) {
        spannable.setSpan(new BackgroundColorSpan(i12), i13, i14, 33);
        spannable.setSpan(new ForegroundColorSpan(i11), i13, i14, 33);
    }

    public static void b(TextView textView, String str, uc.f1 f1Var, int i11, final int i12, final int i13) {
        final int i14;
        final SpannableString spannableString;
        final SpannableString spannableString2;
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(str, 0, str.length(), textView.getPaint(), i11).build();
        int lineCount = staticLayoutBuild.getLineCount();
        if (lineCount <= 1 || f1Var == null || f1Var.isEmpty()) {
            if (f1Var == null) {
                textView.setText(str);
                return;
            }
            final SpannableString spannableString3 = new SpannableString(str);
            final int i15 = 1;
            f1Var.forEach(new Consumer() { // from class: up.i
                /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    Range range = (Range) obj;
                    switch (i15) {
                        case 0:
                            c1.a(spannableString3, i12, i13, ((Integer) range.getLower()).intValue(), ((Integer) range.getUpper()).intValue());
                            break;
                        default:
                            c1.a(spannableString3, i12, i13, ((Integer) range.getLower()).intValue(), ((Integer) range.getUpper()).intValue());
                            break;
                    }
                }
            });
            textView.setText(spannableString3);
            return;
        }
        int iMax = (int) Math.max(1.0f, (staticLayoutBuild.getLineWidth(0) / i11) * (str.length() / lineCount));
        Range range = (Range) f1Var.get(0);
        Range range2 = (Range) s.f.o(1, f1Var);
        int iIntValue = ((Integer) range2.getUpper()).intValue() - ((Integer) range.getLower()).intValue();
        if (((Integer) range2.getUpper()).intValue() <= iMax) {
            spannableString2 = new SpannableString(str);
            final int i16 = 0;
            f1Var.forEach(new Consumer() { // from class: up.i
                /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    Range range3 = (Range) obj;
                    switch (i16) {
                        case 0:
                            c1.a(spannableString2, i12, i13, ((Integer) range3.getLower()).intValue(), ((Integer) range3.getUpper()).intValue());
                            break;
                        default:
                            c1.a(spannableString2, i12, i13, ((Integer) range3.getLower()).intValue(), ((Integer) range3.getUpper()).intValue());
                            break;
                    }
                }
            });
        } else {
            if (iIntValue > iMax) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(((Integer) range.getLower()).intValue() == 0 ? "" : "…");
                sb2.append(str.substring(((Integer) range.getLower()).intValue()));
                spannableString = new SpannableString(sb2.toString());
                final int iIntValue2 = ((Integer) range.getLower()).intValue() != 0 ? ((Integer) range.getLower()).intValue() - 1 : 0;
                final int i17 = 0;
                f1Var.forEach(new Consumer() { // from class: up.j
                    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        Range range3 = (Range) obj;
                        switch (i17) {
                            case 0:
                                int iIntValue3 = ((Integer) range3.getLower()).intValue();
                                int i18 = iIntValue2;
                                c1.a(spannableString, i12, i13, iIntValue3 - i18, ((Integer) range3.getUpper()).intValue() - i18);
                                break;
                            default:
                                int iIntValue4 = ((Integer) range3.getLower()).intValue();
                                int i19 = iIntValue2;
                                c1.a(spannableString, i12, i13, iIntValue4 - i19, ((Integer) range3.getUpper()).intValue() - i19);
                                break;
                        }
                    }
                });
            } else {
                int iIntValue3 = ((Integer) range.getLower()).intValue() - (Math.min(((Integer) range.getLower()).intValue(), iMax - iIntValue) / 2);
                if (iIntValue3 == 0) {
                    i14 = iIntValue3;
                    spannableString = new SpannableString(str.substring(iIntValue3));
                } else {
                    i14 = iIntValue3 - 1;
                    spannableString = new SpannableString("…" + str.substring(iIntValue3));
                }
                final int i18 = 1;
                f1Var.forEach(new Consumer() { // from class: up.j
                    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        Range range3 = (Range) obj;
                        switch (i18) {
                            case 0:
                                int iIntValue4 = ((Integer) range3.getLower()).intValue();
                                int i19 = i14;
                                c1.a(spannableString, i12, i13, iIntValue4 - i19, ((Integer) range3.getUpper()).intValue() - i19);
                                break;
                            default:
                                int iIntValue5 = ((Integer) range3.getLower()).intValue();
                                int i110 = i14;
                                c1.a(spannableString, i12, i13, iIntValue5 - i110, ((Integer) range3.getUpper()).intValue() - i110);
                                break;
                        }
                    }
                });
            }
            spannableString2 = spannableString;
        }
        textView.setText(spannableString2);
    }
}
