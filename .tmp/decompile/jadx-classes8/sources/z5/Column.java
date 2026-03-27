package z5;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: renamed from: ds.a, reason: from toString */
/* JADX INFO: compiled from: Column.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001a\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\f\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000fR \u0010 \u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001d\u0010\u001b\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0012\u0010\u000f¨\u0006!"}, d2 = {"Lds/a;", "", "", "name", "type", "", "notNull", "", "primaryKeyPosition", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZI)V", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/String;", "getName", "b", "getType", "c", "Z", "()Z", "d", "I", "getPrimaryKeyPosition", "e", "getAffinity$annotations", "()V", "affinity", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Column {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String type;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean notNull;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final int primaryKeyPosition;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final int affinity;

    public Column(String str, String str2, boolean z, int i) {
        Intrinsics.j(str, "name");
        this.name = str;
        this.type = str2;
        this.notNull = z;
        this.primaryKeyPosition = i;
        int i2 = 5;
        if (str2 != null) {
            Locale locale = Locale.US;
            Intrinsics.i(locale, "US");
            String upperCase = str2.toUpperCase(locale);
            Intrinsics.i(upperCase, "toUpperCase(...)");
            if (upperCase != null) {
                if (StringsKt__StringsKt.f0(upperCase, "INT", false, 2, (Object) null)) {
                    i2 = 3;
                } else if (StringsKt__StringsKt.f0(upperCase, "CHAR", false, 2, (Object) null) || StringsKt__StringsKt.f0(upperCase, "CLOB", false, 2, (Object) null) || StringsKt__StringsKt.f0(upperCase, "TEXT", false, 2, (Object) null)) {
                    i2 = 2;
                } else if (!StringsKt__StringsKt.f0(upperCase, "BLOB", false, 2, (Object) null)) {
                    i2 = (StringsKt__StringsKt.f0(upperCase, "REAL", false, 2, (Object) null) || StringsKt__StringsKt.f0(upperCase, "FLOA", false, 2, (Object) null) || StringsKt__StringsKt.f0(upperCase, "DOUB", false, 2, (Object) null)) ? 4 : 1;
                }
            }
        }
        this.affinity = i2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getAffinity() {
        return this.affinity;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getNotNull() {
        return this.notNull;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.e(Column.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.h(other, "null cannot be cast to non-null type com.kakao.talk.database.util.Column");
        Column column = (Column) other;
        return this.primaryKeyPosition == column.primaryKeyPosition && Intrinsics.e(this.name, column.name) && this.notNull == column.notNull && this.affinity == column.affinity;
    }

    public int hashCode() {
        return (((((this.name.hashCode() * 31) + this.affinity) * 31) + (this.notNull ? 1231 : 1237)) * 31) + this.primaryKeyPosition;
    }

    public String toString() {
        return "Column(name='" + this.name + "', type=" + this.type + ", notNull=" + this.notNull + ", primaryKeyPosition=" + this.primaryKeyPosition + ", affinity=" + this.affinity + ")";
    }
}
