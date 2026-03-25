package ur;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: ur.h, reason: from toString */
/* JADX INFO: compiled from: YmPickerItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0017\u0010\u001bR\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u0014\u0010\u001b¨\u0006\u001d"}, d2 = {"Lur/h;", "", "", "year", "month", "", "yearItem", "selected", "lunar", "leap", "<init>", "(IIZZZZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "e", "b", "c", "Z", "f", "()Z", "d", "ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class YmPickerItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int year;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final int month;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean yearItem;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean selected;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean lunar;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean leap;

    public YmPickerItem(int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        this.year = i;
        this.month = i2;
        this.yearItem = z;
        this.selected = z2;
        this.lunar = z3;
        this.leap = z4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getLeap() {
        return this.leap;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getLunar() {
        return this.lunar;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getMonth() {
        return this.month;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final int getYear() {
        return this.year;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof YmPickerItem)) {
            return false;
        }
        YmPickerItem ymPickerItem = (YmPickerItem) other;
        return this.year == ymPickerItem.year && this.month == ymPickerItem.month && this.yearItem == ymPickerItem.yearItem && this.selected == ymPickerItem.selected && this.lunar == ymPickerItem.lunar && this.leap == ymPickerItem.leap;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getYearItem() {
        return this.yearItem;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.year) * 31) + Integer.hashCode(this.month)) * 31) + Boolean.hashCode(this.yearItem)) * 31) + Boolean.hashCode(this.selected)) * 31) + Boolean.hashCode(this.lunar)) * 31) + Boolean.hashCode(this.leap);
    }

    public String toString() {
        return "YmPickerItem(year=" + this.year + ", month=" + this.month + ", yearItem=" + this.yearItem + ", selected=" + this.selected + ", lunar=" + this.lunar + ", leap=" + this.leap + ")";
    }

    public /* synthetic */ YmPickerItem(int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i3 & 2) != 0 ? -1 : i2, z, z2, (i3 & 16) != 0 ? false : z3, (i3 & 32) != 0 ? false : z4);
    }
}
