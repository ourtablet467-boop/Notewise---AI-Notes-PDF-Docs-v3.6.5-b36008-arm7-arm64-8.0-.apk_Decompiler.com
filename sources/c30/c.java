package c30;

import java.util.StringJoiner;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c {
    public final boolean equals(Object obj) {
        return obj == this || (obj instanceof c);
    }

    public final int hashCode() {
        return ((1000003 * 1000003) ^ 42) * 1525764945;
    }

    public final String toString() {
        StringJoiner stringJoiner = new StringJoiner(", ", "InstrumentSelector{", "}");
        stringJoiner.add("instrumentName=*");
        return stringJoiner.toString();
    }
}
