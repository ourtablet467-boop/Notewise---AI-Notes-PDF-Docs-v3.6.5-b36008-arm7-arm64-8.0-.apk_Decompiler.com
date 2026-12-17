package com.yygg.note.app.jni.pdfiumutility;

import com.tonyodev.fetch2.database.xo.vkdmqDzoxZk;
import k2.a;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class JNIPdfCharacter extends a {
    private final double bottom;
    private final double left;
    private final double right;
    private final double top;
    private final char unicode;

    public JNIPdfCharacter(char c8, double d11, double d12, double d13, double d14) {
        this.unicode = c8;
        this.left = d11;
        this.bottom = d12;
        this.right = d13;
        this.top = d14;
    }

    public double bottom() {
        return this.bottom;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof JNIPdfCharacter) {
            JNIPdfCharacter jNIPdfCharacter = (JNIPdfCharacter) obj;
            if (this.unicode == jNIPdfCharacter.unicode && this.left == jNIPdfCharacter.left && this.bottom == jNIPdfCharacter.bottom && this.right == jNIPdfCharacter.right && this.top == jNIPdfCharacter.top) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        char c8 = this.unicode;
        double d11 = this.left;
        double d12 = this.bottom;
        double d13 = this.right;
        double d14 = this.top;
        return Double.hashCode(d14) + ((Double.hashCode(d13) + ((Double.hashCode(d12) + ((Double.hashCode(d11) + (c8 * 31)) * 31)) * 31)) * 31);
    }

    public double left() {
        return this.left;
    }

    public double right() {
        return this.right;
    }

    public double top() {
        return this.top;
    }

    public char unicode() {
        return this.unicode;
    }

    public final String toString() {
        Object[] objArr = {Character.valueOf(this.unicode), Double.valueOf(this.left), Double.valueOf(this.bottom), Double.valueOf(this.right), Double.valueOf(this.top)};
        String[] strArrSplit = "unicode;left;bottom;right;top".length() == 0 ? new String[0] : "unicode;left;bottom;right;top".split(";");
        StringBuilder sb2 = new StringBuilder("JNIPdfCharacter[");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append(vkdmqDzoxZk.oBFzjHncwWxwP);
            sb2.append(objArr[i11]);
            if (i11 != strArrSplit.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
